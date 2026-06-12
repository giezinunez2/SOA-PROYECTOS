package edu.itq.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@Configuration(proxyBeanMethods = false)
public class WebServiceConfig {

    /**
     * Auto generates a WSDL using the XSD schema.
     * It is useful when you do not receive a WSDL from your client.
     * @param multiplication
     * @return
     */
	@Bean
	public DefaultWsdl11Definition multiplication(XsdSchema multiplication) {
		DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
		wsdl11Definition.setPortTypeName("MultiplicationTablePort");
		wsdl11Definition.setLocationUri("/multiplication");
		wsdl11Definition.setTargetNamespace("http://itq.edu/multiplication");
		wsdl11Definition.setSchema(multiplication);
		return wsdl11Definition;
	}

	@Bean
	public XsdSchema multiplicationSchema() {
		return new SimpleXsdSchema(new ClassPathResource("META-INF/schemas/multiplication.xsd"));
	}

}