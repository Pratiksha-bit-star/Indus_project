package com.indus.user.web.controller;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.indus.source.service.SourceService;
import com.indus.user.service.RegisterServies;
@Controller
@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
public class MainController {
	static final Logger logger = Logger.getLogger(MainController.class);
	@Autowired
	RegisterServies registerServies;
	@Autowired
	private SourceService contactService;
	@RequestMapping(value = { "/welcome**" }, method = { RequestMethod.POST, RequestMethod.GET })
	public String defaultPage() {
		logger.info("MainCall ");
		return "LeadsReports";
	}
	@RequestMapping(value = "/admin**", method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView adminPage() {
		logger.info("Admin call");
		ModelAndView model = new ModelAndView();
		model.addObject("title", "Spring Security + Hibernate Example");
		model.addObject("message", "This page is for ROLE_ADMIN only!");
		model.setViewName("admin");
		return model;
	}
	@RequestMapping(value = { "/login" }, method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView login(@RequestParam(value = "error", required = false) String error, @RequestParam(value = "logout", required = false) String logout, HttpServletRequest request) {
		logger.info("Login call");
		ModelAndView model = new ModelAndView();
		if (error != null) {
			model.addObject("error", getErrorMessage(request, "SPRING_SECURITY_LAST_EXCEPTION"));
		}
		if (logout != null) {
			model.addObject("msg", "You've been logged out successfully.");
		}
		model.setViewName("login");
		return model;
	}
	private String getErrorMessage(HttpServletRequest request, String key) {
		Exception exception = (Exception) request.getSession().getAttribute(key);
		String error = "";
		if (exception instanceof BadCredentialsException) {
			error = "Invalid username and password!";
		} else if (exception instanceof LockedException) {
			error = exception.getMessage();
		} else {
			error = "Invalid username and password!";
		}
		return error;
	}
	@RequestMapping(value = "/403", method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView accesssDenied() {
		ModelAndView model = new ModelAndView();
		model.setViewName("AccessDenied");
		return model;
	}
}