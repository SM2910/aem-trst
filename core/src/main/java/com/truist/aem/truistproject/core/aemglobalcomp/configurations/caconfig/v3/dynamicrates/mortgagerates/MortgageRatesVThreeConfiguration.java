package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.v3.dynamicrates.mortgagerates;

import org.apache.sling.caconfig.annotation.Configuration;
import org.apache.sling.caconfig.annotation.Property;

@Configuration(label = "Mortgage Rates V3 Configuration")
public @interface MortgageRatesVThreeConfiguration {
    @Property(label = "Mortgage Rate Type Configuration",order = 1)
    MortgageRateTableConfiguration[] getRateTableValues();
}
