package com.truist.aem.truistproject.core.aemglobalcomp.services.impl;

import com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.AdvisorConfiguration;
import com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig.*;
import com.truist.aem.truistproject.core.aemglobalcomp.constants.AdvisorConstants;
import com.truist.aem.truistproject.core.aemglobalcomp.exceptions.EmptyAdvisorConfigException;
import com.truist.aem.truistproject.core.aemglobalcomp.exceptions.ReadResourceResolverException;
import com.truist.aem.truistproject.core.aemglobalcomp.helper.SlingServiceHelper;
import com.truist.aem.truistproject.core.aemglobalcomp.services.CAConfigService;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.caconfig.ConfigurationBuilder;
import org.osgi.framework.Constants;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.security.auth.login.Configuration;
import javax.security.auth.login.LoginException;

@Component(service = CAConfigService.class,immediate = true,property = {
        Constants.SERVICE_DESCRIPTION+"=CA config service"
})
public class CAConfigServiceImpl implements CAConfigService {
    private static final Logger log= LoggerFactory.getLogger(CAConfigServiceImpl.class);

    private static final long serialVersionUID=-762227148779398949L;

    @Reference
    private SlingServiceHelper slingServiceHelper;

    private String defaultContextPath="/content/truist-bank/language-masters/en/advisor-data";


    @Override
    public AdvisorTypeConfiguration[] getAllAdvisorTypeConfigurations(String contextPath) throws LoginException, EmptyAdvisorConfigException {
       if(StringUtils.isEmpty(contextPath)){
           contextPath=defaultContextPath;
       }
        ResourceResolver readResourceResolver=null;
       try {
           readResourceResolver=slingServiceHelper.getReadServiceResourceResolver();
       } catch (org.apache.sling.api.resource.LoginException e) {
           throw new LoginException("unable to ge ca config");
       }
        Resource conRes=readResourceResolver.getResource(contextPath);
        AdvisorConfiguration advisorConfiguration=null;
        if(conRes!=null){
            ConfigurationBuilder configurationBuilder=conRes.adaptTo(ConfigurationBuilder.class);
            if(configurationBuilder!=null){
                advisorConfiguration=configurationBuilder.as(AdvisorConfiguration.class);
            }
        }
        assert advisorConfiguration != null;
        AdvisorTypeConfiguration[] advisorTypeConfigurations=advisorConfiguration.advisorTypeConfigurations();
        if (advisorTypeConfigurations ==null || advisorTypeConfigurations.length==0){
            throw new EmptyAdvisorConfigException("unabel to get advisorTypeConfigurations");
        }
        return advisorTypeConfigurations;
    }

    @Override
    public AdvisorTypeConfiguration getAllAdvisorTypeConfiguration(String contextPath, String advisorType, String nodeType) throws LoginException, EmptyAdvisorConfigException {
        AdvisorTypeConfiguration[] advisorTypeConfigurations=getAllAdvisorTypeConfigurations(contextPath);
        AdvisorTypeConfiguration advisorTypeConfiguration=null;
        AdvisorTypeConfiguration wealthIndConfig=null;
        for (AdvisorTypeConfiguration advisorTypeConfigurationTemp:advisorTypeConfigurations){
            if(advisorTypeConfigurationTemp.advisorType().equalsIgnoreCase(AdvisorConstants.ADVISOR_TYPE_WEALTH_ADVISOR)&&advisorTypeConfigurationTemp.nodeType().equalsIgnoreCase(AdvisorConstants.NODE_TYPE_INDIVIDUAL)){
                wealthIndConfig=advisorTypeConfigurationTemp;
            }
            if(advisorType.equalsIgnoreCase(advisorTypeConfigurationTemp.advisorType())&&nodeType.equalsIgnoreCase(advisorTypeConfigurationTemp.nodeType())){
                advisorTypeConfiguration=advisorTypeConfigurationTemp;
            }
        }
        if(null==advisorTypeConfiguration){
            log.info("advisor tyoe not match");
            advisorTypeConfiguration=null!=wealthIndConfig?wealthIndConfig:advisorTypeConfigurations[0];
        }


        return advisorTypeConfiguration;
    }

    @Override
    public AdvisorTypeConfiguration getAllAdvisorTypeConfiguration(String contextPath, String nodeType) {
        log.info("contextPath = {} : NodeType = {}",contextPath,nodeType);
        try {
            return getAllAdvisorTypeConfiguration(defaultContextPath,contextPath,nodeType);
        } catch (LoginException e) {
            log.error("LoginException : ",e);
        } catch (EmptyAdvisorConfigException e) {
            log.error("EmptyAdvisorConfigException : ",e);
        }
        return null;
    }

    @Override
    public AdvisorSearchConfiguration getAdvisorSearchConfiguration() throws EmptyAdvisorConfigException, ReadResourceResolverException {
        AdvisorConfiguration advisorConfiguration=getAdvisorConfiguration(null);
        if (null==advisorConfiguration.advisorSearchConfiguration()){
            throw new EmptyAdvisorConfigException("advisorSearchConfiguration is null");
        }

        return advisorConfiguration.advisorSearchConfiguration();
    }

    private AdvisorConfiguration getAdvisorConfiguration(String contextPath) throws EmptyAdvisorConfigException,ReadResourceResolverException{
        if(StringUtils.isEmpty(contextPath)){
            contextPath=defaultContextPath;
        }
        ResourceResolver readResourceResolver=null;
        try {
            readResourceResolver=slingServiceHelper.getReadServiceResourceResolver();
        } catch (org.apache.sling.api.resource.LoginException e) {
            throw new ReadResourceResolverException("unable to ge ca config");
        }
        Resource conRes=readResourceResolver.getResource(contextPath);
        AdvisorConfiguration advisorConfiguration=null;
        if(conRes!=null){
            ConfigurationBuilder configurationBuilder=conRes.adaptTo(ConfigurationBuilder.class);
            if(configurationBuilder!=null){
                advisorConfiguration=configurationBuilder.as(AdvisorConfiguration.class);
            }
        }
        assert advisorConfiguration != null;
        if (advisorConfiguration ==null){
            throw new EmptyAdvisorConfigException("unabel to get advisorTypeConfigurations");
        }
        return advisorConfiguration;
    }

    @Override
    public AdvisorCsvConfiguration getAdvisorCsvConfiguration(String contextPath) throws EmptyAdvisorConfigException, ReadResourceResolverException {
        AdvisorConfiguration advisorConfiguration=getAdvisorConfiguration(contextPath);
        if (null==advisorConfiguration.advisorCsvConfiguration()){
            throw new EmptyAdvisorConfigException("advisorCsvConfiguration is null");
        }

        return advisorConfiguration.advisorCsvConfiguration();
    }

    @Override
    public AdvisorImageConfiguration getAdvisorImageConfiguration() throws EmptyAdvisorConfigException, ReadResourceResolverException {
        AdvisorConfiguration advisorConfiguration=getAdvisorConfiguration(null);
        if (null==advisorConfiguration.advisorImageonfiguration()){
            throw new EmptyAdvisorConfigException("advisorImageonfiguration is null");
        }

        return advisorConfiguration.advisorImageonfiguration();
    }

    @Override
    public AdvisorLanguageConfiguration getLanguages() throws EmptyAdvisorConfigException, ReadResourceResolverException {
        AdvisorConfiguration advisorConfiguration=getAdvisorConfiguration(null);
        if (null==advisorConfiguration.advisorLanguageConfig()){
            throw new EmptyAdvisorConfigException("advisorCsvConfiguration is null");
        }

        return advisorConfiguration.advisorLanguageConfig();
    }
}
