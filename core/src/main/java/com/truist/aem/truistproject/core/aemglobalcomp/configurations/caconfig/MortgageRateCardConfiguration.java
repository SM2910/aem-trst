package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface MortgageRateCardConfiguration {
    @Property(label = "Mortgage Data Path",order = 1)
    String mrDataPath();
    @Property(label = "Mortgage Rate Key",order = 2)
    String mrRateKey();
    @Property(label = "Mortgage Rate Name",order = 3)
    String mrRateName();
    @Property(label = "Rate Tool Help Text",order = 4)
    String mrRateHelpText();
    @Property(label = "Selection Header",order = 5)
    String mrSelectionHeader();
    @Property(label = "Item Rate Points",order = 6)
    String[] mrRatePoints();
    @Property(label = "Mortgage Icon",order = 7)
    String[] mrIcon();
}

