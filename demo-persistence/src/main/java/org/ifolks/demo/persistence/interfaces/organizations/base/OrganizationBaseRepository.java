package org.ifolks.demo.persistence.interfaces.organizations.base;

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

import org.ifolks.demo.api.model.organizations.filters.OrganizationFilter;
import org.ifolks.demo.api.model.organizations.sortings.OrganizationSorting;
import org.ifolks.demo.model.organizations.Organization;
import org.ifolks.demo.persistence.interfaces.organizations.specifications.OrganizationSpecification;

/**
 * auto generated base repository interface file
 * <br/>no modification should be done to this file
 * <br/>processed by ifolks-generator
 */
public interface OrganizationBaseRepository extends JpaRepository<Organization, Integer>, JpaSpecificationExecutor<Organization> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT e FROM Organization e WHERE e.id = :id")
	Optional<Organization> findByIdForUpdate(@Param("id") Integer id);

	@Query("SELECT e FROM Organization e LEFT JOIN FETCH e.organizationDescription organizationDescription LEFT JOIN FETCH e.organizationCertification organizationCertification")
	List<Organization> loadAll();

	default Long count(OrganizationFilter filter) {
		return count(OrganizationSpecification.filterBy(filter));
	}

	default List<Organization> scroll(OrganizationFilter filter, OrganizationSorting sorting, Long firstResult, Long maxResults) {
		int page = (firstResult == null || maxResults == null || maxResults == 0) ? 0 : (int)(firstResult / maxResults);
		int size = (maxResults == null || maxResults == 0) ? Integer.MAX_VALUE : maxResults.intValue();
		Pageable pageable = PageRequest.of(page, size, OrganizationSpecification.getSort(sorting));
		return findAll(OrganizationSpecification.filterBy(filter), pageable).getContent();
	}

	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Organization e WHERE e.code = :code")
	boolean exists(@Param("code") String code);

	@Query("SELECT e FROM Organization e WHERE e.code = :code")
	Optional<Organization> find(@Param("code") String code);

	default List<Organization> search(String arg) {
		return findAll(OrganizationSpecification.searchSpec(arg), PageRequest.of(0, 20)).getContent();
	}

}
