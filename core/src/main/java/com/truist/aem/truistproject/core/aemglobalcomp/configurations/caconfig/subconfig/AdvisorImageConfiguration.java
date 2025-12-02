package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface AdvisorImageConfiguration {

    @Property(label = "advisorImagePath",order = 1, description = "advisorImagePath")
    String advisorImagePath() default "/content/dam/profiles/rep/";

    @Property(label = "teamDesktopImgPath",order = 2, description = "teamDesktopImgPath")
    String teamDesktopImgPath() default "/content/dam/profiles/teammates";

    @Property(label = "teamMobileImgPath",order = 3, description = "teamMobileImgPath")
    String teamMobileImgPath() default "/content/dam/profiles/team/mobile";

    @Property(label = "teammateImg",order = 4, description = "teammateImg")
    String teammateImg() default "/content/dam/profiles/teammates";
}
