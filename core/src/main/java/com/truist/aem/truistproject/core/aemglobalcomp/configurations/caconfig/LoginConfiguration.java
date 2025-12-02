package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface LoginConfiguration {

    @Property(label = "Enter  Source Path")
    String loginFilePath();
}
