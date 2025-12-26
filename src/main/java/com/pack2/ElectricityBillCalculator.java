package com.pack2;

public class ElectricityBillCalculator 
{
	int units;

	public ElectricityBillCalculator(int units) 
	{
		super();
		this.units = units;
	}
	
	 double TotalBill=0;
	
	public double calculateBill()
	{
		if(units>0 && units<100)
		{
			return TotalBill=units*1.5;
		}
		else if(units>101 && units<300)
		{
			return TotalBill=units*2.5;
		}
		else 
		{
			return TotalBill=units*4;
		}
	}
	

}
