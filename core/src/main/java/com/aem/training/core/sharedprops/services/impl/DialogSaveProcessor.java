package com.aem.training.core.sharedprops.services.impl;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.servlets.post.Modification;
import org.apache.sling.servlets.post.SlingPostProcessor;
import org.osgi.service.component.annotations.Component;

import java.util.List;

@Component(service = SlingPostProcessor.class, immediate = true)
public class DialogSaveProcessor implements SlingPostProcessor {

    @Override
    public void process(SlingHttpServletRequest slingHttpServletRequest, List<Modification> list) throws Exception {
        String resourceType = slingHttpServletRequest.getResource().getResourceType();
    }
}
