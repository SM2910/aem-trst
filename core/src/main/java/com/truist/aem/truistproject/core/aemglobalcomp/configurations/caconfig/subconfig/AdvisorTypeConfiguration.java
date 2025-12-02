package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface AdvisorTypeConfiguration {
    @Property(label = "Advisor Type",order = 1, description = "advisorType")
    String advisorType();

    @Property(label = "Node Type",order = 2, description = "Node Type")
    String nodeType();

    @Property(label = " advisorDataRootPath Image",description = "advisorDataRootPath Image",order = 3,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content"})
    String advisorDataRootPath();

    @Property(label = "blueprintPagePath Default -AltText",description = "Desktop Default -AltText",order = 4,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content"})
    String blueprintPagePath();

    @Property(label = "liveCopyRootPath",description = "liveCopyRootPath",order = 5,property =
    { "widgetType=pathbrowser","pathbrowserRootPath=/content"})
    String liveCopyRootPath();

    @Property(label = "isMakeAnAppointmentEnabled",description = "isMakeAnAppointmentEnabled",order = 6)
    String isMakeAnAppointmentEnabled();

    @Property(label = "makeAnAppointmentLabel",description = "makeAnAppointmentLabel",order = 7)
    String makeAnAppointmentLabel();

    @Property(label = "makeAnAppointmentScreenReaderText",description = "makeAnAppointmentScreenReaderText",order = 8)
    String makeAnAppointmentScreenReaderText();

    @Property(label = "makeAnAppointmentUrl",description = "makeAnAppointmentUrl",order = 9)
    String makeAnAppointmentUrl();

    @Property(label = "isOpenNewWindow",description = "isOpenNewWindow",order = 10)
    String isOpenNewWindow();

    @Property(label = "isApplyNowEnabled",description = "isApplyNowEnabled",order = 11)
    String isApplyNowEnabled();

    @Property(label = "applyNowLabel",description = "applyNowLabel",order = 12)
    String applyNowLabel();

    @Property(label = "applyNowScreenReaderText",description = "applyNowScreenReaderText",order = 13)
    String applyNowScreenReaderText();

    @Property(label = "applyNowUrl",description = "applyNowUrl",order = 14)
    String applyNowUrl();

    @Property(label = "isOpenNewWindowApplyNow",description = "isOpenNewWindowApplyNow",order = 15)
    String isOpenNewWindowApplyNow();

    @Property(label = " advisorDataArchiveRootPath ",description = "advisorDataArchiveRootPath",order = 3,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content"})
    String advisorDataArchiveRootPath();

    @Property(label = " advisorPageArchiveRootPath",description = "advisorPageArchiveRootPath",order = 3,property =
            { "widgetType=pathbrowser","pathbrowserRootPath=/content"})
    String advisorPageArchiveRootPath();
}
