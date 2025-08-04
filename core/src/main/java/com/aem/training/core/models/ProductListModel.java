package com.aem.training.core.models;

import com.day.cq.commons.jcr.JcrConstants;
import com.day.cq.search.PredicateGroup;
import com.day.cq.search.Query;
import com.day.cq.search.QueryBuilder;
import com.day.cq.search.result.SearchResult;
import org.apache.sling.api.SlingHttpServletRequest;


import org.apache.sling.api.resource.*;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;
import javax.jcr.Session;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


@Model(adaptables = SlingHttpServletRequest.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class ProductListModel {

    @ValueMapValue
    private String parentPath;

    @ValueMapValue
    private String tagName;

    @OSGiService
    private ResourceResolverFactory resourceResolverFactory;

    @OSGiService
    private QueryBuilder queryBuilder;

    @PostConstruct
    protected void init() {
        ResourceResolver resourceResolver = getResourceResolver(resourceResolverFactory,"trainingUser");
        Session session = resourceResolver.adaptTo(Session.class);
        Map<String, String> queryMap = getQuery();
        PredicateGroup predicateGroup = PredicateGroup.create(queryMap);
        Query query = queryBuilder.createQuery(predicateGroup,session);

        SearchResult searchResult = query.getResult();

        Iterator<Resource> resourceIterator = searchResult.getResources();

        for (Iterator<Resource> it = resourceIterator; it.hasNext(); ) {
            Resource resource = it.next();
            resource.getValueMap();
          }








//
//        Session session = resourceResolver.adaptTo(Session.class);
//
//        Query query = queryBuilder.createQuery(PredicateGroup.create(queryMap),session);
//        Iterator<Resource> searchResults = query.getResult().getResources();
//
//        for (Iterator<Resource> it = searchResults; it.hasNext(); ) {
//            Resource resource = it.next();
//            ValueMap vm = resource.getValueMap();
//
//        }
    }

    private Map<String, String> getQuery() {
        Map<String,String> queryMap = new HashMap<>();
        queryMap.put("path",parentPath);
        queryMap.put("type", "cq:Page");
        queryMap.put("property","jcr:content/cq:tags");
        queryMap.put("property.value",tagName);
        queryMap.put("p.limit","-1");

        return queryMap;

    }


    public ResourceResolver getResourceResolver(final ResourceResolverFactory resourceResolverFactory,
                                                final String subService) {
        ResourceResolver resourceResolver = null;
        if (null != resourceResolverFactory && null != subService) {
            try {
                final Map<String, Object> authInfo = new HashMap<>();
                authInfo.put(ResourceResolverFactory.SUBSERVICE, subService);
                resourceResolver = resourceResolverFactory.getServiceResourceResolver(authInfo);
            } catch (final LoginException loginException) {
                loginException.printStackTrace();
            }
        }
        return resourceResolver;
    }



}
