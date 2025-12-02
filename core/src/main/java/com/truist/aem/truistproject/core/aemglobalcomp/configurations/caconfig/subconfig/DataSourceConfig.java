package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface DataSourceConfig {

    @Property(label = "Text")
    String text();

    @Property(label = "Value")
    String value();

}
