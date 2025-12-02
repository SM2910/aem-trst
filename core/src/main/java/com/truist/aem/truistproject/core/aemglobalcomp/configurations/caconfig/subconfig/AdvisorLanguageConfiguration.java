package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface AdvisorLanguageConfiguration {

    @Property(label = "advisor languages",order = 1, description = "languages ")
    String[] languages();


}
