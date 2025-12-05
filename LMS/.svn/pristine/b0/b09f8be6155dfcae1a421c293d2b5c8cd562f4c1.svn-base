package com.indus.listener;
import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletResponse;
public class CacheControl implements Filter {
    public CacheControl() {
    }
	public void destroy() {
	}
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletResponse resp = (HttpServletResponse) response; 
		resp.setDateHeader("Expires", System.currentTimeMillis() + 604800000L); 
        resp.setHeader("Cache-Control", "public, private, no-store, no-cache, must-revalidate, max-age=0, post-check=0, pre-check=0");
        resp.setHeader("Pragma", "no-cache");       
        resp.setHeader("Vary", "Accept-Encoding,Cookie");   
        chain.doFilter(request, response);	
	}
	public void init(FilterConfig fConfig) throws ServletException {
	}
}
