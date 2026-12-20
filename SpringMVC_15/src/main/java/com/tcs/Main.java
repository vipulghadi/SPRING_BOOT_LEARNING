package com.tcs;

import com.tcs.config.AppConfig;
import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws  Exception {

        Tomcat tomcat=new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        String webAppPath = new File("src/main/webapp")
                .getAbsolutePath();

        Context context = tomcat.addWebapp("/", webAppPath);



        AnnotationConfigWebApplicationContext springContext= new AnnotationConfigWebApplicationContext();
        springContext.register(AppConfig.class);

        DispatcherServlet dispatcherServlet=new DispatcherServlet(springContext);
        tomcat.addServlet(context,
                "dispatcherServlet",dispatcherServlet);

        context.addServletMapping("/","dispatcherServlet");

        tomcat.start();
        System.out.println("server started");
        tomcat.getServer().await();

    }
}