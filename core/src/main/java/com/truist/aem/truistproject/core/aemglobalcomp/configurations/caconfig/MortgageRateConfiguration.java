package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.v3.dynamicrates.mortgagerates.MortgageRateTableConfiguration;
import org.apache.sling.caconfig.annotation.Property;

public @interface MortgageRateConfiguration {

    @Property(label = "Mortgage Rate Card Configuration",order = 1)
    MortgageRateCardConfiguration[] getRateCards();
}
