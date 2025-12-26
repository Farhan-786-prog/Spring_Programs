package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main
{

	public static void main(String[] args) 
	{
		ApplicationContext con= new ClassPathXmlApplicationContext("bean1.xml");
		TicketPriceCalculator calculator = con.getBean(TicketPriceCalculator.class);
		
		System.out.println(calculator.calculatePrice());

	}

}
