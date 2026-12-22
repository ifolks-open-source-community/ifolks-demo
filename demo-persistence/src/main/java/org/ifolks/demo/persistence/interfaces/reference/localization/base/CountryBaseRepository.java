package org.ifolks.demo.persistence.interfaces.reference.localization.base;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.LockModeType;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.ifolks.demo.api.model.reference.localization.filters.CountryFilter;
import org.ifolks.demo.api.model.reference.localization.sortings.CountrySorting;
import org.ifolks.demo.model.reference.localization.Country;
import org.ifolks.demo.persistence.interfaces.reference.localization.specifications.CountrySpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface CountryBaseRepository extends JpaRepository<Country, Short>, JpaSpecificationExecutor<Country> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM Country e WHERE e.id = :id")
	Optional<Country> findByIdForUpdate(@Param("id") Short id);

	@Query("SELECT e FROM Country e")
	List<Country> loadAll();

	default Long count(CountryFilter filter) {
		return count(CountrySpecification.filterBy(filter));
	}

	default List<Country> scroll(CountryFilter filter, CountrySorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, CountrySpecification.getSort(sorting));
		return findAll(CountrySpecification.filterBy(filter), pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Country e WHERE e.code = :code")
	boolean exists(@Param("code") String code);

	@Query("SELECT e FROM Country e WHERE e.code = :code")
	Optional<Country> find(@Param("code") String code);

}
