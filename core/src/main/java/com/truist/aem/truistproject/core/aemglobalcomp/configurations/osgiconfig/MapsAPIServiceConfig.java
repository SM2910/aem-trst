package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Maps API Service Config",
        description = "Configure Maps API Service url and key")
public @interface MapsAPIServiceConfig {


    @AttributeDefinition(name="Maps API url",description = "Maps API endpoint url",type = AttributeType.STRING)
    String url();


    @AttributeDefinition(name="key",description = "Maps API key",type = AttributeType.STRING)
    String key();
}
