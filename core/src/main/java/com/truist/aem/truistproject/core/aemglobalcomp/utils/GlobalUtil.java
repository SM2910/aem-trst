package com.truist.aem.truistproject.core.aemglobalcomp.utils;

import com.day.cq.dam.api.Asset;
import com.day.cq.dam.commons.util.DamUtil;
import com.day.cq.tagging.Tag;
import com.day.cq.tagging.TagManager;
import com.day.cq.wcm.api.Page;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.truist.aem.truistproject.core.aemglobalcomp.configurations.osgiconfig.GlobalConfig;
import com.truist.aem.truistproject.core.aemglobalcomp.constants.GlobalConstants;
import com.truist.aem.truistproject.core.aemglobalcomp.services.TruistRunModeService;
import org.apache.commons.lang3.StringUtils;
import org.apache.jackrabbit.oak.commons.PropertiesUtil;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.PersistenceException;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class GlobalUtil {

    private static final int NUMBER_SIX=6;
    private static final int NUMBER_TWO=2;
    private static final int NUMBER_THREE=3;
    private static final int NUMBER_FOUR=4;
    private static final String HTML_EX= ".html";

    private static final Logger log= LoggerFactory.getLogger(GlobalUtil.class.getName());

    private GlobalUtil(){
        //hiding default constructor
    }

    public static String generateUniqueHashId(String prefix,String postfix){
        String generateId= StringUtils.EMPTY;

        if(StringUtils.isNotEmpty(postfix)&&StringUtils.isNotEmpty(prefix)){
            generateId=StringUtils.join(prefix, GlobalConstants.HYPHEN_DELIMITER,String.valueOf(Math.abs(postfix.hashCode()-1)));
            log.info("generateUniqueHashId id is {}",generateId);

        }
        return generateId;
    }

    public static String generateUniqueHashIdDLL(String prefix,String postfix){
        String generateId= StringUtils.EMPTY;

        if(StringUtils.isNotEmpty(postfix)&&StringUtils.isNotEmpty(prefix)){
            generateId=StringUtils.join(prefix, String.valueOf(Math.abs(postfix.hashCode()-1)));
            log.info("generateUniqueHashIdDLL id is {}",generateId);

        }
        return generateId;
    }

    public static void customPropertyWriter(ResourceResolver resolver, String resourcePath,
                                            Map<String,String>customProerty) throws PersistenceException {
        if(resolver!=null &&customProerty!=null){
            Resource resource= resolver.getResource(resourcePath);
            if(resource!=null){
                getMapValue(customProerty,resource);
                resource.getResourceResolver().commit();
            }
        }
    }

    private static void getMapValue(Map<String, String> customProerty, Resource resource) {

        ModifiableValueMap map=resource.adaptTo(ModifiableValueMap.class);

        for (Map.Entry<String,String> entry:customProerty.entrySet()){
            if(map!=null){
                map.put(entry.getKey(),entry.getValue());
            }
        }
    }
    public static Boolean isAssetPath(String path){
        if(StringUtils.isNotEmpty(path)&&StringUtils.contains(path,GlobalConstants.DAM_PATH)){
            return Boolean.TRUE;
        }else {
            return Boolean.FALSE;
        }
    }

    public static Boolean isContentPath(String path){
        if(StringUtils.isNotEmpty(path)&&StringUtils.contains(path,GlobalConstants.XF_PATH)){
            return Boolean.TRUE;
        }else {
            return Boolean.FALSE;
        }
    }

    public static String getApplicationName(String requestPath){
        String[] requestSplit=requestPath.split(GlobalConstants.FORWARD_SLASH_DELIMITER);
        if(requestSplit!=null && !StringUtils.startsWith(requestPath,"/content/wealth-foundations")&& requestSplit.length>=NUMBER_THREE){
            String applicationName=requestSplit[NUMBER_TWO];
            if(applicationName.contains(HTML_EX)){
                applicationName=applicationName.replace(HTML_EX,"");
            }
            return applicationName;
        } else if(requestSplit!=null && !StringUtils.startsWith(requestPath,"/content/wealth-foundations")&& requestSplit.length>=NUMBER_FOUR) {
            String applicationName=requestSplit[NUMBER_THREE];
            if(applicationName.contains(HTML_EX)){
                applicationName=applicationName.replace(HTML_EX,"");
            }
            log.info("applicationName {}",applicationName);
            return applicationName;
        }else {
            log.info("Page not found");
        }
        return StringUtils.EMPTY;
    }

    public static String getPropertyValue(String key, Dictionary<String,Object> props){
        if(null!=props){
            return PropertiesUtil.toString(props.get(key),"");
        }
        return "";
    }

    public static ArrayList<String> getPropertyArray(String key, Dictionary<String,Object> props){
       ArrayList<String> arrList=new ArrayList<>();
        if(null!=props){
            String[] val=PropertiesUtil.toStringArray(props.get(key));
            if(val!=null){
                Collections.addAll(arrList,val);
            }
        }
        return arrList;
    }

    public static String getSiteRootContextpath(Page currentPage, GlobalConfig globalConfig){
        String siteRootContextPath=null;
        String siteName=null;
        if(currentPage!=null && null !=globalConfig){
            if(null!=currentPage.getAbsoluteParent(1)){
                log.info("getAbsoluteParent",currentPage.getAbsoluteParent(1));
                if(currentPage.getAbsoluteParent(1).getName()!=null){
                    siteName=currentPage.getAbsoluteParent(1).getName();
                    log.info("siteName: {}",siteName);
                }else {
                    siteName="truist";
                }
                log.info("globalconfig props",globalConfig.getPropertyValue(siteName));
                siteRootContextPath=globalConfig.getPropertyValue(siteName+GlobalConstants.ROOT_CONTEXT_SUFFIX);
            }
        }
        log.info("siteRootContextPath:{}",siteRootContextPath);
        return siteRootContextPath;
    }

    public static String getUrlLink(TruistRunModeService runModeService, String siteRootPath, String pagePath){
        String shortenpath="";
        if(runModeService!=null && StringUtils.isNotBlank(siteRootPath) && StringUtils.isNotBlank(pagePath)){
            if(runModeService.getRunModeString().contains(GlobalConstants.PUBLISH_INSTANCE)){
                if (pagePath.contains(siteRootPath)){
                    shortenpath=pagePath.replace(siteRootPath,"");
                }else {
                    shortenpath=pagePath;
                }
            }else {
                if (pagePath.contains(siteRootPath)){
                    shortenpath=pagePath.concat(GlobalConstants.HTM_EXTENSION);
                }else {
                    shortenpath=pagePath;
                }
                log.info("short url {}",shortenpath);
            }
        }
        return shortenpath;
    }

    public static List<Resource> collectResourceWithType(Resource parent,String resourceType,boolean breakAfterFirst){
        ArrayList<Resource> returnRes=new ArrayList<>();
        if(parent!=null&& parent.isResourceType(resourceType)){
            returnRes.add(parent);
        }
        if(breakAfterFirst && !returnRes.isEmpty()){
            return  returnRes;
        }
        if (parent!=null&&parent.hasChildren()){
            for (Resource child:parent.getChildren()){
               returnRes.addAll(collectResourceWithType(child,resourceType,breakAfterFirst));
               if (breakAfterFirst&&!returnRes.isEmpty()){
                   return returnRes;
               }
            }
        }
        return returnRes;
    }

    public static  List<String> formatTags(TagManager tagManager,String[] configureTags,String tagPrefix,boolean useParentTag){
        List<String> formattedTagList=new ArrayList<>();
        if(Objects.nonNull(configureTags)&& configureTags.length>0 && tagManager!=null){
            for(String configurTag:configureTags){
                Tag tag=tagManager.resolve(configurTag);
                if(tag!=null){
                    getFormattedTag(tagPrefix,useParentTag,formattedTagList,tag);
                }
            }
        }
        return formattedTagList;
    }

    private static void getFormattedTag(String tagPrefix, boolean useParentTag, List<String> formattedTagList, Tag tag) {

        String formatTag=tagPrefix;
        if(useParentTag){
            Tag parentTag=tag.getParent();
            formatTag+= parentTag.getTitle()+"|"+tag.getTitle();
        }else {
            formatTag+=tag.getTitle();
        }
        formattedTagList.add(formatTag.toLowerCase());
    }

    public static List<String> productViewFormatTags(TagManager tagManager,String[] configureTags,String tagPrefix){
        List<String> formattedTagList=new ArrayList<>();
        if(Objects.nonNull(configureTags)&& configureTags.length>0 && tagManager!=null){
            for(String configurTag:configureTags){
                Tag tag=tagManager.resolve(configurTag);
                if(tag!=null){
                    getProductViewFormatTags(tagPrefix,formattedTagList,tag);
                }
            }
        }
        return formattedTagList;
    }

    private static void getProductViewFormatTags(String tagPrefix, List<String> formattedTagList, Tag tag) {
        String formatTag=tagPrefix;
        int tagLength=tag.getPath().split("/").length;
        if(tagLength>NUMBER_SIX){
            Tag parentTag=tag.getParent();
            formatTag+= parentTag.getTitle()+"|"+tag.getTitle();
        }else {
            formatTag+=tag.getTitle();
        }
        formattedTagList.add(formatTag.toLowerCase());
    }


    public static boolean validImage(ResourceResolver resolver,String imagePath) {
        if(!imagePath.startsWith("/content/dam")){
           log.info("Invalid Image path");
        }
        Resource imgRes=resolver.getResource(imagePath);
        Asset img=null;
        if(imgRes!=null){
            img=imgRes.adaptTo(Asset.class);
        }
        if(img!=null){
            if(!DamUtil.isImage(img)){
                log.error("not valid img res");
            }
            return  true;
        }
        return false;
    }




    public static Optional<JsonObject> getSpeedBumpCFDataAsJson(SlingHttpServletRequest request) {
        log.info("Inside getSpeedBumpCFDataAsJson");

        String url = request.getScheme() + "://" +
                request.getServerName() + ":" +
                request.getServerPort() +
                "/truist-api/generic-cf-wrapper" +
                "?lob=non-lob" +
                "&productCategory=miscellaneous" +
                "&product=speedbump-whitelist-ids";

        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int status = conn.getResponseCode();
            if (status != HttpServletResponse.SC_OK) {
                log.warn("Non-200 from {} : {}", url, status);
                return Optional.empty();
            }

            try (InputStream is = conn.getInputStream();
                 InputStreamReader isr = new InputStreamReader(is, StandardCharsets.UTF_8);
                 BufferedReader br = new BufferedReader(isr)) {

                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }

                String responseString = sb.toString();
                if (responseString.isBlank()) {
                    log.warn("Empty response received from {}", url);
                    return Optional.empty();
                }

                JsonObject json = JsonParser.parseString(responseString).getAsJsonObject();
                return json.has("speedbump-whitelist-ids")
                        ? Optional.of(json.getAsJsonObject("speedbump-whitelist-ids"))
                        : Optional.empty();
            }
        } catch (Exception ex) {
            log.error("Error fetching SpeedBump CF JSON :: ", ex);
            return Optional.empty();
        }
    }


}
