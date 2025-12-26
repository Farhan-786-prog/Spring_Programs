package com.pack2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) 
	{
		ApplicationContext con= new ClassPathXmlApplicationContext("bean2.xml");
		ElectricityBillCalculator bill = con.getBean(ElectricityBillCalculator.class);
		System.out.println(bill.calculateBill());
		

	}

}
