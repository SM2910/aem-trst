package com.truist.aem.truistproject.core.aemglobalcomp.constants;

import org.apache.http.annotation.Contract;

public class GlobalConstants {


    // Delimiters and symbols
    public static final String FORWARD_SLASH_DELIMITER = "/";
    public static final String HYPHEN_DELIMITER = "-";
    public static final String QUESTION_MARK = "?";
    public static final String SYMBOL_DOT = ".";
    public static final String SYMBOL_UNDERSCORE = "_";

    // Paths and resource types
    public static final String DAM_PATH = "/content/dam";
    public static final String XF_PATH = "/experience-fragments";
    public static final String CONTENT_TAGS = "content/tags";
    public static final String DEFAULT_CONTEXT_PATH = "/content/truist-global-configs/global-configuration/jcr:content";
    public static final String DEFAULT_CONTEXT_SUFFIX = ".rootContext";
    public static final String PUBLISH_INSTANCE = "publish";
    public static final String AUTHOR_INSTANCE = "author";
    public static final String SLING_RESOURCE_TYPE = "sling:resourceType";

    // Page and asset types
    public static final String PAGE_TYPE = "cq:Page";
    public static final String ASSET_TYPE = "dam:Asset";
    public static final String PROPERTY_PAGE_PATH = "PROPERTY_PAGE_PATH";

    // Boolean and common params
    public static final String TRUE = "true";
    public static final String PARAMETER = "q";
    public static final String QUERY_GROUP = "group";
    public static final String QUERY_ORDER = "orderby";
    public static final String ORDER_BY_SORT = "orderby.sort";
    public static final String MSG = "message";
    public static final String STATUS = "status";

    // Form components
    public static final String FORM_BUTTON_V1 = "stcom-aem-globalcomponents/components/content/form/button/v1/button";
    public static final String FORM_TEXT_V1 = "stcom-aem-globalcomponents/components/content/form/forrtext/v1/forrtext";
    public static final String FORM_MULTIFIELD_V1 = "stcom-aem-globalcomponents/components/content/form/multifield/v1/multifield";
    public static final String FORM_OPTIONS_V1 = "stcom-aem-globalcomponents/components/content/form/options/v1/options";
    public static final String FORM_SECTION_V1 = "stcom-aem-globalcomponents/components/content/form/section/v1/section";
    public static final String FORM_FILEUPLOAD_V1 = "stcom-aem-globalcomponents/components/content/form/fileupload/v1/fileupload";
    public static final String FORM_CONTAINER_V1 = "stcom-aem-globalcomponents/components/content/form/container/v1/container";

    // Microsite and clientlibs
    public static final String MICROSITE_PREFIX = "truist-microsite-extension.";
    public static final String MICROSITE_CLIENT_LIB_PREFIX = "/microsites/clientlibs/clientlibs-micro-site/clientlibs";

    // Search and suggestion
    public static final String DEFAULT_SEARCH_PATH = FORWARD_SLASH_DELIMITER + "content";
    public static final int DEFAULT_SUGGESTION_LIMIT = 5;
    public static final String SUGGESTION_LIMIT = "suggestionLimit";
    public static final String PARAM_OPERATION_SEARCH = "search";

    // External domains and URLs
    public static final String ADOBE_DTM_DOMAIN = "assets.adobedtm.com";
    public static final String TRUST_DOMAIN = "https://www.truist.com";
    public static final String SCHEMA_TAG_ORG_URL = "https://schema.org";
    public static final String SCHEMA_TAG_TYPE = "BankOrCreditUnion";
    public static final String PERSON_SCHEMA_TAG_TYPE = "Person";
    public static final String ORG_SCHEMA_TAG_TYPE = "Organization";
    public static final String LOC_BUS_SCHEMA_TAG_TYPE = "LocalBusiness";
    public static final String FIN_SER_SCHEMA_TAG_TYPE = "FinancialService";
    public static final String TRUST_LOGO = "https://static.truist.com/content/dam/global-images/truist-logo-purple.svg";

    // Misc values
    public static final String NOT_APPLICABLE = "N/A";
    public static final String SCHEMA_TAG_NAME = "Truist Bank";
    public static final String DEFAULT_TEAM_NAME = "default";
    public static final String SITE_NAME = ".siteName";
    public static final String CARD_LIST_RESOURCE_TYPE = "stcom-aem-globalcomponents/components/structure/cardspage";
    public static final String HTM_EXTENSION = ".html";
    public static final String KEY_NAME = "name";
    public static final String KEY_VALUE = "value";

    // Filters and locales
    public static final String FILTER_BY_MEDIA_TYPE = "Filter by media type";
    public static final String FILTER_RESOURCES_DEFAULT = "resources";
    public static final String ES_PREFIX = "es.";
    public static final String EN_PREFIX = "www.";
    public static final String FR_PREFIX = "fr.";

    public static final String ROOT_CONTEXT_SUFFIX = ".root.context";
}

