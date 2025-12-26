package com.example.demo;

public class OutfitSuggester 
{
	int temperature;

	public OutfitSuggester(int temperature) 
	{
		super();
		this.temperature = temperature;
	}
	
	public String suggestOutfit()
	{
		if(temperature<10)
		{
			return "Wear a heavy Jacket";
		}
		else if(temperature>10 && temperature<20)
		{
			return "Wear a Sweater";
		}
		else
		{
			return "Wear Light Clothes";
		}
	}
	

}
