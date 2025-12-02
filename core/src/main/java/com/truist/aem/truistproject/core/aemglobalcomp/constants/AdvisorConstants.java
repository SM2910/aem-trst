package com.truist.aem.truistproject.core.aemglobalcomp.constants;

public class AdvisorConstants {
    private AdvisorConstants() {
        // utility class
    }
    // Truist to truist-bank changes
    public static final String ADVISOR_DATA_ROOT_PATH = "/content/truist-bank/language-masters/en/advisor-data";
    public static final String ADVISOR_DATA_INDIVIDUAL_RESOURCE_TYPE = "stcom-aem-globalcomponents/components/content/people-finder-form/v1/agentdatainsertionform/people-finder-data";
    public static final String ADVISOR_DATA_TEAM_RESOURCE_TYPE = "stcom-aem-globalcomponents/components/content/team-finder-form/v1/teamdatainsertionform/team-finder-data";

    // Name and team params
    public static final String MIDDLE_INITIAL_PARAM = "middleInitial";
    public static final String SUFFIX_PARAM = "suffix";
    public static final String LAST_NAME_PARAM = "lastName";
    public static final String FIRST_NAME_PARAM = "firstName";
    public static final String TEAM_NAME_PARAM = "teamName";

    // Operations
    public static final String OPERATION_UPDATE = "update";
    public static final String OPERATION_CREATE = "create";
    public static final String OPERATION_MOVE = "move";
    public static final String PARAM_TITLE = "title";
    public static final String PARAM_OPERATION = "operation";
    public static final String OPERATION_DELETE = "delete";

    // Sample text
    public static final String SAMPLE_BACKGROUND_TEXT = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.";
    public static final String SAMPLE_PERSONAL_INTERESTS_TEXT = "<p><a href='http://lorempsum.net/' target='_blank'>sample</a></p>";

    // CQ and page properties
    public static final String CQ_PAGE_PATH = "cq:pagePath";
    public static final String PAGE_PATH = "pagePath";
    public static final String CQ_DATA_PATH = "cq:dataPath";
    public static final String CQ_LAST_MODIFIED = "cq:lastModifiedBy";
    public static final String LAST_MODIFIED_TIME_STAMP = "lastModifiedTimeStamp";
    public static final String PAGE_TITLE = "pageTitle";

    // Profile and images
    public static final String PROFILE_IMAGE = "profileImage";
    public static final String DEFAULT_PROFILE_IMAGE = "https://static.truist.com/content/dam/profiles/profile-placeholder.jpg";
    public static final String DEFAULT_TEAM_IMAGE = "https://static.truist.com/content/dam/profiles/team/desktop/team-hero.jpg";

    // JCR content properties
    public static final String EMAIL_PARAM = "email";
    public static final String JCR_CONTENT_RESOURCE_TYPE = "jcr:content/sling:resourceType";
    public static final String JCR_CONTENT_EMAIL_PROPERTY = "jcr:content/email";
    public static final String ADVISOR_DATA_NODE_PAGE_RESOURCE_TYPE = "stcom-aem-globalcomponents/components/content/people-finder-form/v1/agentdata-page";

    // Address and hours (mon–sun open/close, city, state, etc.)
    public static final String ADDRESS_MONDAY_OPEN_HOURS = "mOpenHours";
    public static final String ADDRESS_MONDAY_CLOSE_HOURS = "mCloseHours";
    public static final String ADDRESS_TUESDAY_OPEN_HOURS = "tuOpenHours";
    public static final String ADDRESS_TUESDAY_CLOSE_HOURS = "tuCloseHours";
    public static final String ADDRESS_WEDNESDAY_OPEN_HOURS = "wOpenHours";
    public static final String ADDRESS_WEDNESDAY_CLOSE_HOURS = "wCloseHours";
    public static final String ADDRESS_THURSDAY_OPEN_HOURS = "thOpenHours";
    public static final String ADDRESS_THURSDAY_CLOSE_HOURS = "thCloseHours";
    public static final String ADDRESS_FRIDAY_OPEN_HOURS = "fOpenHours";
    public static final String ADDRESS_FRIDAY_CLOSE_HOURS = "fCloseHours";
    public static final String ADDRESS_SATURDAY_OPEN_HOURS = "saOpenHours";
    public static final String ADDRESS_SATURDAY_CLOSE_HOURS = "saCloseHours";
    public static final String ADDRESS_SUNDAY_OPEN_HOURS = "suOpenHours";
    public static final String ADDRESS_SUNDAY_CLOSE_HOURS = "suCloseHours";

    public static final String ADDRESS_KEY = "address";
    public static final String ADDRESS_HOURS = "hours";
    public static final String ADDRESS_TIME_ZONE = "timeZone";
    public static final String ADDRESS_TIME_ZONE_VALUE = "indivdualOptions";
    public static final String ADDRESS_DAY_MONDAY = "monday";
    public static final String ADDRESS_DAY_TUESDAY = "tuesday";
    public static final String ADDRESS_DAY_WEDNESDAY = "wednesday";
    public static final String ADDRESS_DAY_THURSDAY = "thursday";
    public static final String ADDRESS_DAY_FRIDAY = "friday";
    public static final String ADDRESS_DAY_SATURDAY = "saturday";
    public static final String ADDRESS_DAY_SUNDAY = "sunday";
    public static final String ADDRESS_PREFERRED = "preferred";
    public static final String ADDRESS_LATITUDE = "latitude";
    public static final String ADDRESS_LONGITUDE = "longitude";
    public static final String ADDRESS_PHONE = "phone";

    // Input params
    public static final String INPUT_ZIP_PARAM = "inputZip";
    public static final String INPUT_CITY_PARAM = "inputCity";
    public static final String INPUT_ADDRESS_PARAM_2 = "inputAddress2";
    public static final String INPUT_ADDRESS_PARAM = "inputAddress";
    public static final String INPUT_ADDRESS_LOCATION_TITLE = "locationTitle";
    public static final String MARK_FOR_DELETE_PROPERTY = "markForDelete";

    // Advisor and team properties
    public static final String NODE_TYPE_INDIVIDUAL = "individual";
    public static final String NODE_TYPE_TEAM = "team";
    public static final String NODE_TYPE_ALL_KEYWORD = "all";
    public static final String ADVISOR_TYPE_WEALTH_ADVISOR = "wealthAdvisor";
    public static final String ADVISOR_TYPE_WEALTH_PROFILE = "wealthProfile";
    public static final String VALUE_TRUE = "true";
    public static final String SPECIALITIES = "specialties";
    public static final String SPECIALITY = "specialty";
    public static final String COMMA_SEPARATOR = ",";
    public static final String DATA_SOURCE_JDBC_TRUIST_DB_SQLPOOL = "sqlpool";

    public static final String TEAM_TITLE_PARAM = "teamTitle";
    public static final String TEAM_ADVISOR_NODE_TYPE = "team";
    public static final String TEAM_AFFILIATED_ORGANIZATION_PROPERTY = "affiliatedOrganization";
    public static final String TEAM_MOBILE_IMAGE = "imageMobile";
    public static final String MEET_OURTEAM_KEY = "meetOurTeam";
    public static final String TEAM_DATA_NODE_PAGE_RESOURCE_TYPE = "stcom-aem-globalcomponents/components/content/team-finder-form/v1/teamdata-page";
    public static final String OLD_URLS_UPDATE_WORK_FLOW_PROPERTY = "oldUrlsToUnPublish";
    public static final String IS_PAGE_MOVED = "isAdvisorPageMoved";

    // Misc
    public static final String FINRA_CHECK_ENABLED = "finraCheckEnabled";
    public static final String ADVISOR_PAGE_PATH = "advisorPagePath";
    public static final String PHONE_PARAM = "phone";
    public static final String STATE_PARAM = "state";
    public static final String FAX_PARAM = "fax";
    public static final String ORGANIZATION_PROPERTY = "organization";
    public static final String PROFILE_TYPE_PROPERTY = "profiletype";
    public static final String NODE_TYPE_PROPERTY = "nodeType";
    public static final String INPUT_ADDRESS_LOCATION_TITLE_PARAM = "inputAddressLocationTitle";
    public static final String NMLSR_ID = "nmlsr";
    public static final String BACKGROUND_PARAM = "biography";
    public static final String CREATE_ARCHIEVE = "archieve-create";
    public static final String TEAM_PARAM = "team";
}
