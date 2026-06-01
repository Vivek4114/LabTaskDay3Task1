package com.nit.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.sbean.MobileRechargeBillCalculator;

public class DisplayMRBC {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/config/appconfig.xml");
		MobileRechargeBillCalculator mr = ctx.getBean(MobileRechargeBillCalculator.class);
		double rechargeBill = mr.generateRechargeBill();
		System.out.println(rechargeBill);
	}
}
