//package com.aem.training.core.sharedprops.services.servlets;
//
//import org.apache.sling.api.SlingHttpServletRequest;
//import org.apache.sling.api.SlingHttpServletResponse;
//import org.apache.sling.api.servlets.SlingAllMethodsServlet;
//import org.osgi.service.component.annotations.Component;
//
//import javax.servlet.Servlet;
//import javax.servlet.ServletException;
//import java.util.Map;
//
//@Component(
//        service = Servlet.class,
//        property = {
//                "sling.servlet.methods=POST",
//                "sling.servlet.resourceTypes=aem-training/components/static/samplestatic",
//        }
//)
//public class SharedDialogSaveServlet extends SlingAllMethodsServlet {
//    @Override
//    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
//            throws ServletException {
//        Map<String, String[]> paramMap = request.getParameterMap();
//
//    }
//}
