import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { I18nService } from './I18nService';
import { i18nConfig } from './i18n.config';

describe('I18nService', () => {
  let service: I18nService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    localStorage.clear();
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting(), I18nService],
    });
    service = TestBed.inject(I18nService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
    localStorage.clear();
  });

  it('should initialize with default en_US locale from i18nConfig', async () => {
    localStorage.setItem('locale', 'en_US');
    const initPromise = service.init(i18nConfig);

    const modelReq = httpMock.expectOne('assets/i18n/model.json');
    const mainReq = httpMock.expectOne('assets/i18n/main.json');
    modelReq.flush({ countryList: 'Countries' });
    mainReq.flush({ save: 'Save' });

    await initPromise;

    expect(service.getLocale()).toBe('en_US');
    expect(service.getLang()).toBe('en');
    expect(service.getCurrentLocaleLabel()).toBe('English (US)');
    expect(service.translate('countryList')).toBe('Countries');
    expect(service.translate('save')).toBe('Save');
  });

  it('should load French overlay when locale is fr_FR', async () => {
    localStorage.setItem('locale', 'fr_FR');
    const initPromise = service.init(i18nConfig);

    const modelReq = httpMock.expectOne('assets/i18n/model.json');
    const mainReq = httpMock.expectOne('assets/i18n/main.json');
    const modelFrReq = httpMock.expectOne('assets/i18n/model_fr_FR.json');
    const mainFrReq = httpMock.expectOne('assets/i18n/main_fr_FR.json');

    modelReq.flush({ countryList: 'Countries', countryCode: 'ISO Code' });
    mainReq.flush({ save: 'Save' });
    modelFrReq.flush({ countryList: 'Pays' });
    mainFrReq.flush({ save: 'Enregistrer' });

    await initPromise;

    expect(service.getLocale()).toBe('fr_FR');
    expect(service.getLang()).toBe('fr');
    expect(service.getCurrentLocaleLabel()).toBe('Français (France)');
    expect(service.translate('countryList')).toBe('Pays');
    expect(service.translate('countryCode')).toBe('ISO Code');
    expect(service.translate('save')).toBe('Enregistrer');
  });

  it('should resolve regional variant fr-CA to fr_FR via Tier 2 language-prefix fallback', async () => {
    localStorage.setItem('locale', 'fr-CA');
    const initPromise = service.init(i18nConfig);

    const modelReq = httpMock.expectOne('assets/i18n/model.json');
    const mainReq = httpMock.expectOne('assets/i18n/main.json');
    const modelFrReq = httpMock.expectOne('assets/i18n/model_fr_FR.json');
    const mainFrReq = httpMock.expectOne('assets/i18n/main_fr_FR.json');

    modelReq.flush({ countryList: 'Countries' });
    mainReq.flush({ save: 'Save' });
    modelFrReq.flush({ countryList: 'Pays' });
    mainFrReq.flush({ save: 'Enregistrer' });

    await initPromise;

    expect(service.getLocale()).toBe('fr_FR');
    expect(service.getCurrentLocaleLabel()).toBe('Français (France)');
    expect(service.translate('countryList')).toBe('Pays');
  });

  it('should migrate legacy lang key and resolve bare language tag fr to fr_FR', async () => {
    localStorage.setItem('lang', 'fr');
    const initPromise = service.init(i18nConfig);

    const modelReq = httpMock.expectOne('assets/i18n/model.json');
    const mainReq = httpMock.expectOne('assets/i18n/main.json');
    const modelFrReq = httpMock.expectOne('assets/i18n/model_fr_FR.json');
    const mainFrReq = httpMock.expectOne('assets/i18n/main_fr_FR.json');

    modelReq.flush({ countryList: 'Countries' });
    mainReq.flush({ save: 'Save' });
    modelFrReq.flush({ countryList: 'Pays' });
    mainFrReq.flush({ save: 'Enregistrer' });

    await initPromise;

    expect(localStorage.getItem('lang')).toBeNull();
    expect(localStorage.getItem('locale')).toBe('fr');
    expect(service.getLocale()).toBe('fr_FR');
    expect(service.translate('save')).toBe('Enregistrer');
  });

  it('should fall back to defaultLocale en_US for unsupported language es-ES', async () => {
    localStorage.setItem('locale', 'es-ES');
    const initPromise = service.init(i18nConfig);

    const modelReq = httpMock.expectOne('assets/i18n/model.json');
    const mainReq = httpMock.expectOne('assets/i18n/main.json');
    modelReq.flush({ countryList: 'Countries' });
    mainReq.flush({ save: 'Save' });

    await initPromise;

    expect(service.getLocale()).toBe('en_US');
    expect(service.translate('countryList')).toBe('Countries');
  });
});
