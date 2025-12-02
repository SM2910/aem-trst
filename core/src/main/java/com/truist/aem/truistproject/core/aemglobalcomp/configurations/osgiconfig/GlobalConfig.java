package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import com.day.cq.wcm.api.components.ComponentContext;
import com.truist.aem.truistproject.core.aemglobalcomp.utils.GlobalUtil;

import java.util.Dictionary;
import java.util.List;


public class GlobalConfig {

    private Dictionary<String, Object> properties;


    protected void deactivate(ComponentContext context){properties=null;}

    public  String getPropertyValue(String key){
        return GlobalUtil.getPropertyValue(key,properties);
    }

    public List<String> getPropertyArray(String key){
        return GlobalUtil.getPropertyArray(key,properties);
    }

}
