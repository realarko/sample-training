package com.aem.training.core.sharedprops.services.impl;

import com.aem.training.core.sharedprops.services.StaticComponentConfig;
import com.aem.training.core.sharedprops.services.StaticComponentEligibilityService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.ConfigurationPolicy;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component(service = StaticComponentEligibilityService.class, immediate = true)
@Designate(ocd = StaticComponentConfig.class)
public class StaticComponentEligibilityServiceImpl implements StaticComponentEligibilityService {
    private Set<String> eligibleResourceTypes = new HashSet<>();

    @Activate
    @Modified
    protected void activate(StaticComponentConfig config) {
        eligibleResourceTypes = new HashSet<>(Arrays.asList(config.resourceTypes()));
    }

    @Override
    public boolean isEligible(String resourceType) {
        return eligibleResourceTypes.contains(resourceType);
    }
}
