package com.pack1;

public class TicketPriceCalculator 
{
	int age;

	public TicketPriceCalculator(int age) {
		super();
		this.age = age;
	}
	public String calculatePrice()
	{
		if(age<12)
		{
			return "₹100";
		}
		else if(age>12 && age <60)
		{
			return "₹200";
			
		}
		else
		{
			return "₹150";
		}
		
	}

}
