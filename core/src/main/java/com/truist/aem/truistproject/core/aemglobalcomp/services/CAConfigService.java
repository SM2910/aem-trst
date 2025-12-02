package com.truist.aem.truistproject.core.aemglobalcomp.services;

import com.truist.aem.truistproject.core.aemglobalcomp.configurations.caconfig.subconfig.*;
import com.truist.aem.truistproject.core.aemglobalcomp.exceptions.EmptyAdvisorConfigException;
import com.truist.aem.truistproject.core.aemglobalcomp.exceptions.ReadResourceResolverException;

import javax.security.auth.login.LoginException;
import java.io.Serializable;

public interface CAConfigService extends Serializable {
    AdvisorTypeConfiguration[] getAllAdvisorTypeConfigurations(String contextPath)throws LoginException, EmptyAdvisorConfigException;
    AdvisorTypeConfiguration getAllAdvisorTypeConfiguration(String contextPath,String advisorType,String nodeType)throws LoginException, EmptyAdvisorConfigException;
    AdvisorTypeConfiguration getAllAdvisorTypeConfiguration(String contextPath,String nodeType);
    AdvisorSearchConfiguration getAdvisorSearchConfiguration()throws EmptyAdvisorConfigException, ReadResourceResolverException;
    AdvisorCsvConfiguration getAdvisorCsvConfiguration(String contextPath) throws  EmptyAdvisorConfigException,ReadResourceResolverException;
    AdvisorImageConfiguration getAdvisorImageConfiguration() throws EmptyAdvisorConfigException,ReadResourceResolverException;
    AdvisorLanguageConfiguration getLanguages() throws EmptyAdvisorConfigException,ReadResourceResolverException;
}
