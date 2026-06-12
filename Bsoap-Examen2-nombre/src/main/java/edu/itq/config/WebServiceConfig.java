package edu.itq.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/examen/*");
    }
    @Bean(name = "examen") 
    public DefaultWsdl11Definition defaultWsdl11Definition(SimpleXsdSchema examenSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("Examen-nombre"); 
        wsdl11Definition.setLocationUri("/examen");
        wsdl11Definition.setTargetNamespace("http://itq.edu.mx/examen"); 
        wsdl11Definition.setSchema(examenSchema);
        return wsdl11Definition;
    }

    @Bean
    public SimpleXsdSchema examenSchema() {
        return new SimpleXsdSchema(new ClassPathResource("Examen-nombres.xsd")); 
    }
}