package com.annotation;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


public class TestWebInitializer  extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		return null;

	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		return new Class[] {Myconfig.class};

	}


	@Override
	protected String[] getServletMappings() {
		return new String[] {"/"};

	}
}
