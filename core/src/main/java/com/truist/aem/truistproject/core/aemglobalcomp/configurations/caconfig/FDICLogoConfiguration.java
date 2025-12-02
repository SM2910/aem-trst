package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface FDICLogoConfiguration {
    @Property(label = "showLogoParentPagePath",order = 1, description = "parent page path to show FDIC logo.All child pages of this parent page including this page sill display the FDIC logo ")
    String[] showLogoParentPagePath();
    @Property(label = "hideLogoParentPagePath",order = 2,  description = "parent page path to hide FDIC logo.All child pages of this parent page including this page sill hide the FDIC logo ")
    String[] hideLogoParentPagePath();
    @Property(label = "showLogoPagePaths",order = 3, description = "Individual page paths to show FDIC logo ")
    String[] showLogoPagePaths();
    @Property(label = "hideLogoPagePaths",order = 4, description = "Individual page paths to hide FDIC logo  ")
    String[] hideLogoPagePaths();
}
