package org.ifolks.demo.persistence.interfaces.dummy.base;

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

import org.ifolks.demo.api.model.dummy.filters.StupidFilter;
import org.ifolks.demo.api.model.dummy.sortings.StupidSorting;
import org.ifolks.demo.model.dummy.Stupid;
import org.ifolks.demo.persistence.interfaces.dummy.specifications.StupidSpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface StupidBaseRepository extends JpaRepository<Stupid, Long>, JpaSpecificationExecutor<Stupid> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM Stupid e WHERE e.id = :id")
	Optional<Stupid> findByIdForUpdate(@Param("id") Long id);

	@Query("SELECT e FROM Stupid e LEFT JOIN FETCH e.fool fool")
	List<Stupid> loadAll();

	default Long count(StupidFilter filter) {
		return count(StupidSpecification.filterBy(filter));
	}

	default List<Stupid> scroll(StupidFilter filter, StupidSorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, StupidSpecification.getSort(sorting));
		return findAll(StupidSpecification.filterBy(filter), pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Stupid e WHERE e.code = :code")
	boolean exists(@Param("code") String code);

	@Query("SELECT e FROM Stupid e WHERE e.code = :code")
	Optional<Stupid> find(@Param("code") String code);

}
