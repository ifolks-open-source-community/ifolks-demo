package org.ifolks.demo.persistence.interfaces.reference.time.base;

import java.time.LocalDate;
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

import org.ifolks.demo.api.model.reference.time.filters.CalendarDayOffFilter;
import org.ifolks.demo.api.model.reference.time.sortings.CalendarDayOffSorting;
import org.ifolks.demo.model.reference.time.CalendarDayOff;
import org.ifolks.demo.persistence.interfaces.reference.time.specifications.CalendarDayOffSpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface CalendarDayOffBaseRepository extends JpaRepository<CalendarDayOff, Integer>, JpaSpecificationExecutor<CalendarDayOff> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM CalendarDayOff e WHERE e.id = :id")
	Optional<CalendarDayOff> findByIdForUpdate(@Param("id") Integer id);

	@Query("SELECT e FROM CalendarDayOff e")
	List<CalendarDayOff> loadAll();

	@Query("SELECT e FROM CalendarDayOff e LEFT JOIN FETCH e.calendar calendar WHERE calendar.id = :calendarId")
	List<CalendarDayOff> loadListFromCalendar(@Param("calendarId") Integer calendarId);

	default Long count(CalendarDayOffFilter filter) {
		return count(CalendarDayOffSpecification.filterBy(filter));
	}

	@Query("SELECT COUNT(e) FROM CalendarDayOff e WHERE e.calendar.id = :calendarId")
	Long countFromCalendar(@Param("calendarId") Integer calendarId);

	default List<CalendarDayOff> scroll(CalendarDayOffFilter filter, CalendarDayOffSorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, CalendarDayOffSpecification.getSort(sorting));
		return findAll(CalendarDayOffSpecification.filterBy(filter), pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM CalendarDayOff e LEFT JOIN e.calendar calendar WHERE calendar.code = :calendarCode AND e.dayOffDate = :dayOffDate")
	boolean exists(@Param("calendarCode") String calendarCode, @Param("dayOffDate") LocalDate dayOffDate);

	@Query("SELECT e FROM CalendarDayOff e LEFT JOIN FETCH e.calendar calendar WHERE calendar.code = :calendarCode AND e.dayOffDate = :dayOffDate")
	Optional<CalendarDayOff> find(@Param("calendarCode") String calendarCode, @Param("dayOffDate") LocalDate dayOffDate);

}
