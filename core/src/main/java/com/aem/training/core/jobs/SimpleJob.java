package com.aem.training.core.jobs;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(
        service = JobConsumer.class,
        property = {
                JobConsumer.PROPERTY_TOPICS + "=com/aem/training/core/jobs/hello"
        }
)
public class SimpleJob implements JobConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(SimpleJob.class);

    @Override
    public JobResult process(Job job) {
        LOG.info("Hello World");
        return JobResult.OK;
    }
}