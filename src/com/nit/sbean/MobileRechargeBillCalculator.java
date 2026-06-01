package com.nit.sbean;

public class MobileRechargeBillCalculator {
	
	double planAmount;
	double extraDataUsedGB;
	double costPerGB;
	

	public MobileRechargeBillCalculator(double planAmount, double extraDataUsedGB, double costPerGB) {
		System.out.println("MobileRechargeBillCalculator.MobileRechargeBillCalculator(): 3 param constructor");
		this.planAmount = planAmount;
		this.extraDataUsedGB = extraDataUsedGB;
		this.costPerGB = costPerGB;
	}
	
	
	public double generateRechargeBill() {
		double total = planAmount + (extraDataUsedGB * costPerGB);
		return total;
	}
	

}
