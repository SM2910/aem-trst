package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import com.truist.aem.truistproject.core.aemglobalcomp.utils.GlobalUtil;
import org.osgi.service.component.ComponentContext;
import org.osgi.service.component.annotations.Component;

import java.util.Dictionary;
import java.util.List;

@Component(service = HrefLangConfig.class,immediate = true)
public class HrefLangConfig {
    private Dictionary<String,Object> properties;

    protected void activate(ComponentContext context) {properties=context.getProperties();}

    protected void deactivate(ComponentContext context) {properties=null;}
    public String getPropertyValue(String key){return GlobalUtil.getPropertyValue(key,properties);}
    public List<String> getPropertyArray(String key){return GlobalUtil.getPropertyArray(key,properties);}

}
