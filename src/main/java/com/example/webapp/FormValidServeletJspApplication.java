package com.example.webapp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

import com.example.servlets.LoginServlet;
import com.example.servlets.LogoutServlet;
import com.example.servlets.SignupServlet;

@ServletComponentScan
@SpringBootApplication
public class FormValidServeletJspApplication {

	public static void main(String[] args) {
		SpringApplication.run(FormValidServeletJspApplication.class, args);
	}
	@Bean
    public ServletRegistrationBean<SignupServlet> signupServlet() {
        return new ServletRegistrationBean<>(new SignupServlet(), "/SignupServlet");
    }

    @Bean
    public ServletRegistrationBean<LoginServlet> loginServlet() {
        return new ServletRegistrationBean<>(new LoginServlet(), "/LoginServlet");
    }

    @Bean
    public ServletRegistrationBean<LogoutServlet> logoutServlet() {
        return new ServletRegistrationBean<>(new LogoutServlet(), "/LogoutServlet");
    }

}


