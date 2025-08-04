package com.aem.training.core.sharedprops.services.impl;

import com.aem.training.core.sharedprops.services.PageRootProvider;
import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;
import org.apache.sling.api.resource.Resource;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component(service = PageRootProvider.class, immediate = true)
public class PageRootProviderImpl implements PageRootProvider {
    private static final Logger log = LoggerFactory.getLogger(PageRootProviderImpl.class);

    @Reference
    private List<PageRootProviderConfig> configList;

    @Override
    public Page getRootPage(Resource resource) {
        String pagePath = getRootPagePath(resource.getPath());
        if (pagePath != null) {
            PageManager pageManager = resource.getResourceResolver().adaptTo(PageManager.class);
            if (pageManager != null) {
                Page rootPage = pageManager.getPage(pagePath);
                if (rootPage == null) {
                    log.debug("Page Root not found at [ {} ]", pagePath);
                } else if (!rootPage.isValid()) {
                    log.debug("Page Root invalid at [ {} ]", pagePath);
                } else {
                    return rootPage;
                }
            }
        }
        return null;
    }

    @Override
    public String getRootPagePath(String resourcePath) {
        if (configList != null) {
            for (PageRootProviderConfig config : this.configList) {
                for (Pattern pattern : config.getPageRootPatterns()) {
                    final Matcher matcher = pattern.matcher(resourcePath);
                    if (matcher.find()) {
                        String rootPath = matcher.group(1);
                        log.debug("Page Root found at [ {} ]", rootPath);
                        return rootPath;
                    }
                }
            }
        }
        log.debug("Resource path does not include the configured page root path.");
        return null;
    }
}
