package com.truist.aem.truistproject.core.aemglobalcomp.services.impl;

import com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig.TruistRunModeServiceConfig;
import com.truist.aem.truistproject.core.aemglobalcomp.constants.GlobalConstants;
import com.truist.aem.truistproject.core.aemglobalcomp.services.TruistRunModeService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;

@Component(immediate = true,property = {
        "label=Truist Run Mode Service",
        "description=Provides the instance Type"
},service = TruistRunModeService.class)
@Designate(ocd = TruistRunModeServiceConfig.class)
public class TruistRunModeServiceImpl implements TruistRunModeService {
    private static final long serialVersionUID=1L;
    private String instanceType;
    private String runMode;
    private boolean isPublisherMode;

    @Activate
    @Modified
    protected void activate(TruistRunModeServiceConfig config){
        this.instanceType=config.instanceType();
        this.runMode=config.runMode();
        this.isPublisherMode=this.runMode.contains(GlobalConstants.PUBLISH_INSTANCE);
    }

    @Override
    public String[] getRunModes(){return new String[]{instanceType,runMode};}
    @Override
    public String getRunModeString(){return instanceType+","+runMode;}


    @Override
    public  boolean isPublisherMode(){ return isPublisherMode;}
}
