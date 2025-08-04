package com.aem.training.core.sharedprops.services;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "Static Component Config")
public @interface StaticComponentConfig {
    @AttributeDefinition(
            name = "Eligible Static Component Resource Types",
            description = "List of resourceTypes eligible for static shared property behavior")
    String[] resourceTypes() default {};
}
