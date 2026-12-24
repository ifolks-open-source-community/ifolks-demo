package org.ifolks.demo.components.processor.organizations;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Component;

import org.ifolks.demo.components.processor.organizations.base.OrganizationBaseProcessor;
import org.ifolks.demo.model.organizations.Organization;

/**
 * auto generated state manager class file
 * <br/>write modifications between specific code marks
 * <br/>processed by ifolks-generator
 */

@Component
public class OrganizationProcessor extends OrganizationBaseProcessor {

/* Specific Code Start */
	@Override
	public Integer save(Organization organization) {
		organization.setCreationDate(OffsetDateTime.now(ZoneOffset.UTC));
		return super.save(organization);
	}
/* Specific Code End */
}
