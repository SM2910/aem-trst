package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Pepole Profile service Mule Gateway Config",
description = "Configure the prop for pepole service for using mule")
public @interface AdvisorLocationMuleCnfig {

    @AttributeDefinition(name="muleHost",description = "Provide gate way host")
    String muleHost();

    @AttributeDefinition(name="passpharse",description = "Provide the passpharse")
    String passpharse();

    @AttributeDefinition(name="certfileName",description = "Provide the certfileName")
    String certFileName();

    @AttributeDefinition(name="Create Advisor Location API",description = "Provide Create Advisor Location API")
    String createAdvisorEndPoint();

    @AttributeDefinition(name="updateAdvisorEndPoint",description = "Url updateAdvisorEndPoint location")
    String updateAdvisorEndPoint();

    @AttributeDefinition(name="deleteAdvisorEndPoint",description = "deleteAdvisorEndPoint location")
    String deleteAdvisorEndPoint();

    @AttributeDefinition(name="searchAdvisorEndPoint",description = "searchAdvisorEndPoint location")
    String searchAdvisorEndPoint();

    @AttributeDefinition(name="Total search count API",description = " total search count API")
    String totalSearchCountEndPoint();

    @AttributeDefinition(name="NMLS API end point",description = "inactive nmls feed")
    String nmlsValidationAPIEndpoint();

    @AttributeDefinition(name="connectionTimeout",description = "Provide gate way host")
    String connectionTimeout();

    @AttributeDefinition(name="requestTimeout",description = "Provide gate way host")
    String requestTimeout();

    @AttributeDefinition(name="socketTimeout",description = "Provide gate way host")
    String socketTimeout();

}
