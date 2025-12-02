package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Mortgage Rates V2 Service Config",
        description = "Configure the props for Mortgage Rates V2 Service")
public @interface MortgageRatesVTwoServiceConfig {

    @AttributeDefinition(name="connectionTimeout",description = "Provide gate way host")
    String connectionTimeout();

    @AttributeDefinition(name="requestTimeout",description = "Provide gate way host")
    String requestTimeout();

    @AttributeDefinition(name="socketTimeout",description = "Provide gate way host")
    String socketTimeout();

    @AttributeDefinition(name = "endpoint",description = "Provide  End point API without query parameters",type = AttributeType.STRING)
    String endpoint();
}
