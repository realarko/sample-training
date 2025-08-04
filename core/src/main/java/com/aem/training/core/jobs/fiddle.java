package com.aem.training.core.jobs;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.scripting.SlingBindings;
import org.apache.sling.api.scripting.SlingScriptHelper;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.event.jobs.JobManager;

import java.io.IOException;
import java.util.HashMap;

public class fiddle extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) throws IOException {

        SlingBindings bindings = (SlingBindings) request.getAttribute(SlingBindings.class.getName());
        SlingScriptHelper scriptHelper = bindings != null ? bindings.getSling() : null;
        JobManager jobManager = scriptHelper != null ? scriptHelper.getService(JobManager.class) : null;

        if (jobManager != null) {
            jobManager.addJob("com/aem/training/core/jobs/hello", new HashMap<>());
            response.getWriter().println("Job triggered!");
        } else {
            response.getWriter().println("JobManager not available.");
        }
    }
}
