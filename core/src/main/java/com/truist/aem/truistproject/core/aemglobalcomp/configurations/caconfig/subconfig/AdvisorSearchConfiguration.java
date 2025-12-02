package com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig;

import org.apache.sling.caconfig.annotation.Property;

public @interface AdvisorSearchConfiguration {

    @Property(label = "designationCodeBasePath",order = 1, description = "designationCodeBasePath eg:/content/cq:tags/designationcodes",property = {
            "widgetType=pathbrowser",
            "pathbrowserRootPath=/content/cq:tags"
    })
    String designationCodeBasePath();

    @Property(label = "financialNeedsBasePath",order = 2, description = "financialNeedsBasePath  eg:/content/cq:tags/financialneeds",property = {
            "widgetType=pathbrowser",
            "pathbrowserRootPath=/content/cq:tags"
    })
    String financialNeedsBasePath();

    @Property(label = "specialtiesBasePath",order = 3, description = "specialtiesBasePath  eg:/content/dam/truist/specialities",property = {
            "widgetType=pathbrowser",
            "pathbrowserRootPath=/content/dam"
    })
    String specialtiesBasePath();

    @Property(label = "profileTypePath",order = 4, description = "profileTypePath eg:/content/cq:tags/truist/profile-type",property = {
            "widgetType=pathbrowser",
            "pathbrowserRootPath=/content/cq:tags"
    })
    String profileTypePath() default "/content/cq:tags/truist/profile-type";


}
