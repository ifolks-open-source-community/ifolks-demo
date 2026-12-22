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

import org.ifolks.demo.api.model.reference.localization.filters.RegionFilter;
import org.ifolks.demo.api.model.reference.localization.sortings.RegionSorting;
import org.ifolks.demo.model.reference.localization.Region;
import org.ifolks.demo.persistence.interfaces.reference.localization.specifications.RegionSpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface RegionBaseRepository extends JpaRepository<Region, Integer>, JpaSpecificationExecutor<Region> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM Region e WHERE e.id = :id")
	Optional<Region> findByIdForUpdate(@Param("id") Integer id);

	@Query("SELECT e FROM Region e LEFT JOIN FETCH e.country country")
	List<Region> loadAll();

	@Query("SELECT e FROM Region e LEFT JOIN FETCH e.country country WHERE country.id = :countryId")
	List<Region> loadListFromCountry(@Param("countryId") Short countryId);

	default Long count(RegionFilter filter) {
		return count(RegionSpecification.filterBy(filter));
	}

	@Query("SELECT COUNT(e) FROM Region e WHERE e.country.id = :countryId")
	Long countFromCountry(@Param("countryId") Short countryId);

	default Long countFromCountry(Short countryId, RegionFilter filter) {
		Specification<Region> spec = Specification.where(RegionSpecification.filterByCountrySpec(countryId))
			.and(RegionSpecification.filterBy(filter));
		return count(spec);
	}

	default List<Region> scroll(RegionFilter filter, RegionSorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, RegionSpecification.getSort(sorting));
		return findAll(RegionSpecification.filterBy(filter), pageable).getContent();
	}

	default List<Region> scrollFromCountry(Short countryId, RegionFilter filter, RegionSorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, RegionSpecification.getSort(sorting));
		Specification<Region> spec = Specification.where(RegionSpecification.filterByCountrySpec(countryId))
			.and(RegionSpecification.filterBy(filter));
		return findAll(spec, pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Region e LEFT JOIN e.country country WHERE country.code = :countryCode AND e.code = :code")
	boolean exists(@Param("countryCode") String countryCode, @Param("code") String code);

	@Query("SELECT e FROM Region e LEFT JOIN FETCH e.country country WHERE country.code = :countryCode AND e.code = :code")
	Optional<Region> find(@Param("countryCode") String countryCode, @Param("code") String code);

}
