package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface AdvisorCommonConfiguration {

    @Property(label = "nodeType",order = 1, description = "nodeType ")
    String nodeType();

    @Property(label = "desktopDefaultImageAltText",order = 3, description = "desktopDefaultImageAltText")
    String desktopDefaultImageAltText();

    @Property(label = "desktopDefaultImagePath",description = "desktopDefaultImagePath",order = 2,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content/dam"})
    String desktopDefaultImagePath();

    @Property(label = "mobileDefaultImageAltText",order = 5, description = "mobileDefaultImageAltText")
    String mobileDefaultImageAltText();

    @Property(label = "mobileDefaultImagePath",description = "mobileDefaultImagePath",order = 4,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content/dam"})
    String mobileDefaultImagePath();
}
