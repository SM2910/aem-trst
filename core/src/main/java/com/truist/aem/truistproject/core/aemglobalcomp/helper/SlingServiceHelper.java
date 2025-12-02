package com.truist.aem.truistproject.core.aemglobalcomp.helper;

import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.ResourceResolver;
import javax.jcr.Session;
import java.io.Serializable;

public interface SlingServiceHelper extends Serializable{
    ResourceResolver getServiceUserResourceResolver(String serviceUser) throws LoginException;
    Session getServiceUserSession(String serviceUser) throws LoginException;
    ResourceResolver getReadServiceResourceResolver() throws LoginException;
    Session getReadServiceSession() throws LoginException;
    ResourceResolver getWriteServiceResourceResolver() throws LoginException;
    Session getWriteServiceSession() throws LoginException;
}
