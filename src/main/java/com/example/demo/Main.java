package com.example.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main 
{
	public static void main(String[] args) 
	{
		ApplicationContext con= new ClassPathXmlApplicationContext("bean.xml");
		OutfitSuggester suggester = con.getBean(OutfitSuggester.class);
		System.out.println(suggester.suggestOutfit());
		
	}

}
