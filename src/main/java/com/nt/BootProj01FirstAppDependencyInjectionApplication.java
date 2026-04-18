package com.nt;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.WishMessageGenerator;

@SpringBootApplication
public class BootProj01FirstAppDependencyInjectionApplication {

	@Bean(name="ldt")
	public LocalDateTime CreateLDT()
	{
		return LocalDateTime.now();
	}
	public static void main(String[] args) {
		// get IOC Conainer
		
		ApplicationContext ctx = SpringApplication.run(BootProj01FirstAppDependencyInjectionApplication.class, args);
		
		//get  target Spring  bean class object
		WishMessageGenerator generator = ctx.getBean("wmg",WishMessageGenerator.class);
				// invoke the b. methode
		
		String result = generator.genereMessage("Noor Mohammed Khan");
		System.out.println(" WishMessageGenerator :: "+result);
		
		((ConfigurableApplicationContext) ctx).close();
		
		}

}
