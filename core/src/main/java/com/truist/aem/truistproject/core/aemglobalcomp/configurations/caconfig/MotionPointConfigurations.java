package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface MotionPointConfigurations {
    @Property(label = "Enable Spanish Site",order = 1)
    String enableSpanishSite();
    @Property(label = "Script Link",order = 2)
    String linkCode();
    @Property(label = "Javascript Inline Snippet",order = 3)
    String inlineScript();
    @Property(label = "Easy Link",order = 4)
    String easyLink();
}
