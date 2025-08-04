package com.aem.training.core.sharedprops.services.filter;

import org.apache.sling.api.SlingHttpServletRequest;
import org.osgi.framework.Constants;
import org.osgi.service.component.annotations.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component(
        service = Filter.class,
        property = {
                Constants.SERVICE_RANKING + ":Integer=5000",
                "sling.filter.scope=REQUEST"
        }
)
public class InjectParamOnStaticPathFilter implements Filter{
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        if (request instanceof SlingHttpServletRequest  &&
                "POST".equalsIgnoreCase(((HttpServletRequest) request).getMethod())) {
            SlingHttpServletRequest slingRequest = (SlingHttpServletRequest) request;
            String path = slingRequest.getRequestPathInfo().getResourcePath();

            // Only intercept if path contains "static"
            if (path != null && path.contains("/static/")) {
                HttpServletRequestWrapper wrapped = new HttpServletRequestWrapper((HttpServletRequest) request) {
                    @Override
                    public Map<String, String[]> getParameterMap() {
                        Map<String, String[]> map = new HashMap<>(super.getParameterMap());
                        // Inject extra parameter
                        map.putIfAbsent("resourcePath", new String[]{path});
                        return map;
                    }
                    @Override
                    public String getParameter(String name) {
                        if ("resourcePath".equals(name)) {
                            return path;
                        }
                        return super.getParameter(name);
                    }
                    @Override
                    public String[] getParameterValues(String name) {
                        if ("resourcePath".equals(name)) {
                            return new String[]{path};
                        }
                        return super.getParameterValues(name);
                    }
                };
                chain.doFilter(wrapped, response);
                return;
            }
        }
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {

    }
}
