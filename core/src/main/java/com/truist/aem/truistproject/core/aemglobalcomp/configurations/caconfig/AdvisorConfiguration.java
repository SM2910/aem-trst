package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig.*;
import org.apache.sling.caconfig.annotation.Configuration;

@Configuration(label = "Advisor Configuration")
public @interface AdvisorConfiguration {

    AdvisorTypeConfiguration[] advisorTypeConfigurations();
    AdvisorSearchConfiguration advisorSearchConfiguration();


    AdvisorCsvConfiguration advisorCsvConfiguration();

    AdvisorImageConfiguration advisorImageonfiguration();
    AdvisorLanguageConfiguration advisorLanguageConfig();

}
