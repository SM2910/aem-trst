package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig;

import org.apache.sling.caconfig.annotation.Configuration;
import org.apache.sling.caconfig.annotation.Property;

@Configuration(label = "Site Search Configuration")
public @interface SiteSearchConfiguration {

    @Property(label = "contentRootPath",description = "contentRootPath",order = 1,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content/"})
    String contentRootPath();

    @Property(label = "assetRootPath",description = "assetRootPath",order = 2,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content/dam"})
    String assetRootPath();

    @Property(label = "faqsRootPath",description = "faqsRootPath",order = 3,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content/dam"})
    String faqsRootPath();

    @Property(label = "keyWordsFilePath",description = "keyWordsFilePath",order = 4,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content/dam"})
    String keyWordsFilePath();
}
