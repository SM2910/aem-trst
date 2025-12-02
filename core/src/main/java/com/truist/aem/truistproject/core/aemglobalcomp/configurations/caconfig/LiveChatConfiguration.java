package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import org.apache.sling.caconfig.annotation.Configuration;
import org.apache.sling.caconfig.annotation.Property;

@Configuration(label = "Live Chat Configuration")
public @interface LiveChatConfiguration {

    @Property(label = "Enter Chat Source Path")
    String chatFilePath();
}
