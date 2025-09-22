package com.ra.session09.config;
//Thay cho web.xml

import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import javax.servlet.Filter;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    // RootConfig thường để cấu hình service, repository, dataSource...
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[0];
    }
    // ServletConfig thường để cấu hình Web MVC (controller, view...)
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{AppConfig.class};
    }
// // Mapping đường dẫn cho DispatcherServlet
    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
// Tránh lỗi tiếng việt
    @Override
    protected Filter[] getServletFilters() {
        CharacterEncodingFilter characterEncodingFilter = new CharacterEncodingFilter();
        characterEncodingFilter.setEncoding("UTF-8");
        characterEncodingFilter.setForceEncoding(true);
        return new Filter[]{characterEncodingFilter};
    }
}
