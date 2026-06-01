package com.nit.sbean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@Configuration
public class AppConfig {
	@Bean
	public MobileRechargeBillCalculator billCalculator() {
		return new MobileRechargeBillCalculator(299, 4, 25);
		
	}

}
