package org.ifolks.demo.api.model.organizations.filters;

import java.io.Serializable;
import java.time.OffsetDateTime;

import org.ifolks.demo.api.model.organizations.enums.OrganizationRole;

/**
 * auto generated filter class file
 * <br/>basic representation of filter used along with jsf datatable
 * <br/>write modifications between specific code marks
 * <br/>processed by ifolks-generator
 */
public class OrganizationFilter implements Serializable {

private static final long serialVersionUID = 1L;

/*
 * properties
 */
private String code;
private OrganizationRole role;
private OffsetDateTime creationDateMinValue;
private OffsetDateTime creationDateMaxValue;
private String description;

/*
 * getters and setters
 */
public String getCode() {
return this.code;
}
public void setCode(String code) {
this.code = code;
}
public OrganizationRole getRole() {
return this.role;
}
public void setRole(OrganizationRole role) {
this.role = role;
}
public OffsetDateTime getCreationDateMinValue() {
return this.creationDateMinValue;
}
public void setCreationDateMinValue(OffsetDateTime creationDateMinValue) {
this.creationDateMinValue = creationDateMinValue;
}
public OffsetDateTime getCreationDateMaxValue() {
return this.creationDateMaxValue;
}
public void setCreationDateMaxValue(OffsetDateTime creationDateMaxValue) {
this.creationDateMaxValue = creationDateMaxValue;
}
public String getDescription() {
return this.description;
}
public void setDescription(String description) {
this.description = description;
}

/* Specific Code Start */
/* Specific Code End */
}
