package com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Dynamic MMA Rate Service Config",
        description = "Configure the props for dynamic mma rate service")
public @interface  MMARateServiceConfig {

    @AttributeDefinition(name="branchlocatorendpoint",description = "branchlocatorendpoint ",type = AttributeType.STRING)
    String branchlocatorendpoint();

    @AttributeDefinition(name="passpharse",description = "Provide the passpharse")
    String passpharse();

    @AttributeDefinition(name="soapheader",description = "soapheader",type = AttributeType.STRING)
    String soapheader();
    @AttributeDefinition(name="authorcert",description = "authorcert",type = AttributeType.STRING)
    String authorcert();
    @AttributeDefinition(name="publishcert",description = "publishcert",type = AttributeType.STRING)
    String publishcert();
    @AttributeDefinition(name="zafinmulendpoint",description = "zafinmulendpoint",type = AttributeType.STRING)
    String zafinmulendpoint();
    @AttributeDefinition(name="zipcodedetailsapi",description = "zipcodedetailsapi",type = AttributeType.STRING)
    String zipcodedetailsapi();
    @AttributeDefinition(name="certfilePath",description = "certfilePath",type = AttributeType.STRING)
    String certfilePath();
    @AttributeDefinition(name="timeOut",description = "timeOut",type = AttributeType.STRING)
    String timeOut();
    @AttributeDefinition(name = "channelInd",description = "provide channelInd val",type = AttributeType.STRING)
    String channelInd();

    @AttributeDefinition(name = "userId",description = "provide userId ",type = AttributeType.STRING)
    String userId();

}
