package org.ifolks.demo.persistence.interfaces.reference.localization.base;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.LockModeType;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.ifolks.demo.api.model.reference.localization.filters.CityFilter;
import org.ifolks.demo.api.model.reference.localization.sortings.CitySorting;
import org.ifolks.demo.model.reference.localization.City;
import org.ifolks.demo.persistence.interfaces.reference.localization.specifications.CitySpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface CityBaseRepository extends JpaRepository<City, Long>, JpaSpecificationExecutor<City> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM City e WHERE e.id = :id")
	Optional<City> findByIdForUpdate(@Param("id") Long id);

	@Query("SELECT e FROM City e LEFT JOIN FETCH e.region region LEFT JOIN FETCH region.country regionCountry")
	List<City> loadAll();

	@Query("SELECT e FROM City e LEFT JOIN FETCH e.region region LEFT JOIN FETCH region.country regionCountry WHERE region.id = :regionId")
	List<City> loadListFromRegion(@Param("regionId") Integer regionId);

	default Long count(CityFilter filter) {
		return count(CitySpecification.filterBy(filter));
	}

	@Query("SELECT COUNT(e) FROM City e WHERE e.region.id = :regionId")
	Long countFromRegion(@Param("regionId") Integer regionId);

	default Long countFromRegion(Integer regionId, CityFilter filter) {
		Specification<City> spec = Specification.where(CitySpecification.filterByRegionSpec(regionId))
			.and(CitySpecification.filterBy(filter));
		return count(spec);
	}

	default List<City> scroll(CityFilter filter, CitySorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, CitySpecification.getSort(sorting));
		return findAll(CitySpecification.filterBy(filter), pageable).getContent();
	}

	default List<City> scrollFromRegion(Integer regionId, CityFilter filter, CitySorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, CitySpecification.getSort(sorting));
		Specification<City> spec = Specification.where(CitySpecification.filterByRegionSpec(regionId))
			.and(CitySpecification.filterBy(filter));
		return findAll(spec, pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM City e LEFT JOIN e.region region LEFT JOIN region.country regionCountry WHERE regionCountry.code = :regionCountryCode AND region.code = :regionCode AND e.code = :code")
	boolean exists(@Param("regionCountryCode") String regionCountryCode, @Param("regionCode") String regionCode, @Param("code") String code);

	@Query("SELECT e FROM City e LEFT JOIN FETCH e.region region LEFT JOIN FETCH region.country regionCountry WHERE regionCountry.code = :regionCountryCode AND region.code = :regionCode AND e.code = :code")
	Optional<City> find(@Param("regionCountryCode") String regionCountryCode, @Param("regionCode") String regionCode, @Param("code") String code);

}
