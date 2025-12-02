package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "Credit Card Rate Service Config",
        description = "Config for prop for Credit Card Rate Service"
)
public interface CreditCardRateServiceConfig {

    @AttributeDefinition(name = "endpoint",description = "Provide Mule End point API",type = AttributeType.STRING)
    String endpoint();

    @AttributeDefinition(name = "soapActionHeader",description = "provide the val of soapActionHeader",type = AttributeType.STRING)
    String soapActionHeader();

    @AttributeDefinition(name = "certFilePath",description = "certFilePath",type = AttributeType.STRING)
    String certFilePath();

    @AttributeDefinition(name = "channelInd",description = "provide channelInd val",type = AttributeType.STRING)
    String channelInd();

    @AttributeDefinition(name = "userId",description = "provide userId ",type = AttributeType.STRING)
    String userId();

    @AttributeDefinition(name = "passpharse",description = "provide passpharse val",type = AttributeType.PASSWORD)
    String passpharse();

    @AttributeDefinition(name = "timeOut",description = "provide timeOut ",type = AttributeType.INTEGER)
    String timeOut();


}
