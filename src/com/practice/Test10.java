package com.practice;

public class Test10 {
	
	int x=5;
static int z=10;
	
	static {
		z=z+20;
		System.out.println("static block: "+z);
	}
	{
		z=z+5;
		System.out.println("instance block:"+z);
	}
	
	Test10()
	{
		
		this(10);
		z++;
		System.out.println("Default constr"+x);
	}
	
	Test10(int x)
	{
		this.x=x;
		System.out.println("Para cons"+x);
	}
	
	

	public static void main(String[] args) {

		System.out.println("main method started");
		
		new Test10();
		new Test10();
		
		try {
			System.out.println("In try");
		}
		catch(Exception e)
		{
			System.out.println("catch");
		}
		System.out.println("Good Morning!!");
		System.out.println("main method ended");
	}

}
