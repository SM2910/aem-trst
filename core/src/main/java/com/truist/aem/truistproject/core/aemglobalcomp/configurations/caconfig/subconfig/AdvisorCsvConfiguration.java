package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface AdvisorCsvConfiguration {

    @Property(label = "advisorPageProperties",order = 1, description = "advisorPageProperties to csv")
    String advisorPageProperties();

    @Property(label = "advisorDataProperties",order = 2, description = "advisorDataProperties to csv")
    String advisorDataProperties();
}
