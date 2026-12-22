package org.ifolks.demo.persistence.interfaces.reference.time.base;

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

import org.ifolks.demo.api.model.reference.time.filters.CalendarFilter;
import org.ifolks.demo.api.model.reference.time.sortings.CalendarSorting;
import org.ifolks.demo.model.reference.time.Calendar;
import org.ifolks.demo.persistence.interfaces.reference.time.specifications.CalendarSpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface CalendarBaseRepository extends JpaRepository<Calendar, Integer>, JpaSpecificationExecutor<Calendar> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM Calendar e WHERE e.id = :id")
	Optional<Calendar> findByIdForUpdate(@Param("id") Integer id);

	@Query("SELECT e FROM Calendar e")
	List<Calendar> loadAll();

	default Long count(CalendarFilter filter) {
		return count(CalendarSpecification.filterBy(filter));
	}

	default List<Calendar> scroll(CalendarFilter filter, CalendarSorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, CalendarSpecification.getSort(sorting));
		return findAll(CalendarSpecification.filterBy(filter), pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Calendar e WHERE e.code = :code")
	boolean exists(@Param("code") String code);

	@Query("SELECT e FROM Calendar e WHERE e.code = :code")
	Optional<Calendar> find(@Param("code") String code);

}
