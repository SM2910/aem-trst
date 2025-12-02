package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "AEM AEP Offer Card Rate Config",description = "AEM AEP Offer Card Rate Config")
public interface AEPOfferCardRateConfig {

    @AttributeDefinition(name = "Inter-Connect Domain",description = "Inter connect domain for cached json")
    String getInterconnectDomain();

    @AttributeDefinition(name = "Credit Card Rate Json",description = "Credit Card Rate Json EG: /content/truist-api/creditcardrate")
    String getCreditCardRateAPI();

    @AttributeDefinition(name = "Offer Variable path",description = "Generic list path EX : /etc/acs-commons/lists/global/offers/substituion-variables")
    String getOfferVariablePath();


}
