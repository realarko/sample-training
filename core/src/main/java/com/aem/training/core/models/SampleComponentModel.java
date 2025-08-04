package com.aem.training.core.models;

import com.aem.training.core.pojo.Student;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.util.ArrayList;
import java.util.List;

@Model(adaptables = SlingHttpServletRequest.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class SampleComponentModel {

    @Self
    private SlingHttpServletRequest request;

    @ValueMapValue
    @Default(values = StringUtils.EMPTY)
    private String customText;

    @ValueMapValue
    @Named(value = "jcr:lastModifiedBy")
    private String modifiedBy;

    private List<String> staticList = new ArrayList<>();

    private List<Student> students = new ArrayList<>();

    @PostConstruct
    protected void init() {
        customText = customText.toUpperCase();
    }

    public String getCustomText() {
        return customText;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public List<String> getStaticList() {
        return staticList;
    }

    public List<Student> getStudents() {
        return students;
    }
}
