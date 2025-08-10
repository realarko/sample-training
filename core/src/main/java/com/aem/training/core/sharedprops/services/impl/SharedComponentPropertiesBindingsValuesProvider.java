package com.aem.training.core.sharedprops.services.impl;

import com.aem.training.core.sharedprops.services.PageRootProvider;
import com.aem.training.core.sharedprops.services.SharedComponentProperties;
import com.day.cq.wcm.api.LanguageManager;
import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.components.Component;
import com.day.cq.wcm.commons.WCMUtils;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.api.wrappers.ValueMapDecorator;
import org.apache.sling.scripting.api.BindingsValuesProvider;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.script.Bindings;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@org.osgi.service.component.annotations.Component(service = BindingsValuesProvider.class)
public class SharedComponentPropertiesBindingsValuesProvider implements BindingsValuesProvider {
    private static final Logger log = LoggerFactory.getLogger(SharedComponentPropertiesBindingsValuesProvider.class);

    @Reference
    private PageRootProvider pageRootProvider;

    @Reference
    private SharedComponentProperties sharedComponentProperties;

    @Reference
    private LanguageManager languageManager;

    @Override
    public void addBindings(Bindings bindings) {
        Resource resource = (Resource) bindings.get("resource");
        Component component = WCMUtils.getComponent(resource);
        if (component != null) {
            if (pageRootProvider != null) {
                setSharedProperties(bindings, resource, component);
            } else {
                log.debug("Page Root Provider must be configured for shared component properties to be supported");
            }
            setMergedProperties(bindings, resource);
        }
    }

    private String getLanguage(Resource resource) {
        Locale locale = languageManager.getLanguage(resource);
        return locale != null ? locale.getLanguage() : "en";
    }

    private void setSharedProperties(Bindings bindings, Resource resource, Component component) {
        Page pageRoot = pageRootProvider.getRootPage(resource);
        if (pageRoot != null) {
            String language = getLanguage(resource);
            String languageSegment = (language != null) ? language + "/" : "";
            String globalPropsPath = pageRoot.getPath() + "/jcr:content/" + languageSegment + SharedComponentProperties.NN_GLOBAL_COMPONENT_PROPERTIES;
            Resource globalPropsResource = resource.getResourceResolver().getResource(globalPropsPath);
            if (globalPropsResource != null) {
                bindings.put(SharedComponentProperties.GLOBAL_PROPERTIES, globalPropsResource.getValueMap());
                bindings.put(SharedComponentProperties.GLOBAL_PROPERTIES_RESOURCE, globalPropsResource);
            }

            String sharedPropsPath = getSharedPropsPath(pageRoot, component.getResourceType(), resource, languageSegment);
            Resource sharedPropsResource = resource.getResourceResolver().getResource(sharedPropsPath);
            if (sharedPropsResource != null) {
                bindings.put(SharedComponentProperties.SHARED_PROPERTIES, sharedPropsResource.getValueMap());
                bindings.put(SharedComponentProperties.SHARED_PROPERTIES_RESOURCE, sharedPropsResource);
            }
        } else {
            log.debug("Could not determine shared properties root for resource {}", resource.getPath());
        }
    }

    private void setMergedProperties(Bindings bindings, Resource resource) {
        ValueMap globalPropertyMap = (ValueMap) bindings.get(SharedComponentProperties.GLOBAL_PROPERTIES);
        ValueMap sharedPropertyMap = (ValueMap) bindings.get(SharedComponentProperties.SHARED_PROPERTIES);
        ValueMap localPropertyMap = resource.getValueMap();

        bindings.put(SharedComponentProperties.MERGED_PROPERTIES, mergeProperties(localPropertyMap, sharedPropertyMap, globalPropertyMap));
    }

    private ValueMap mergeProperties(ValueMap instanceProperties, ValueMap sharedProperties, ValueMap globalProperties) {
        Map<String, Object> mergedProperties = new HashMap<String, Object>();

        // Add Component Global Configs
        if (globalProperties != null) {
            mergedProperties.putAll(globalProperties);
        }

        // Add Component Shared Configs
        if (sharedProperties != null) {
            mergedProperties.putAll(sharedProperties);
        }

        // Merge in the Component Local Configs
        if (instanceProperties != null) {
            mergedProperties.putAll(instanceProperties);
        }

        return new ValueMapDecorator(mergedProperties);
    }

    private String getSharedPropsPath(Page pageRoot, String resourceType, Resource resource, String languageSegment) {
        String basePath = pageRoot.getPath() + "/jcr:content/" + languageSegment + SharedComponentProperties.NN_SHARED_COMPONENT_PROPERTIES + "/";
        if (resourceType.contains("static")) {
            int lastSlash = resourceType.lastIndexOf('/');
            String newResourceType = (lastSlash != -1)
                    ? resourceType.substring(0, lastSlash + 1) + resource.getName()
                    : resource.getName();
            return basePath + newResourceType;
        } else {
            return basePath + resourceType;
        }
    }
}