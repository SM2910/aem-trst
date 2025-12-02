package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Truist Run Mode Serive Config",
description = "Configure current run mode")
public @interface TruistRunModeServiceConfig {



    @AttributeDefinition(name="instanceType",description = "Provide the instanceType")
    String instanceType();


    @AttributeDefinition(name="runMode",description = "Provide the runMode")
    String runMode();
}
