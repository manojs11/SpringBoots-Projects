package java8Feature;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Employee {

	public static void main(String[] args) {

		Runnable obj = new Runnable() {
			@Override
			public void run() {
				System.out.println("This is for java 7 Operation");
			}
		};

		obj.run();

		// **********************************************************************

		userDetails obb = () -> {
			System.out.println("This is for java Interface function");
		};

		obb.demoUser();

		// **********************************************************************

		Runnable runData = () -> {
			System.out.println("This is for java 8 Runnable");
		};
		runData.run();
		
		
		//**********************************************************************
		
		Function<Integer,Integer>func=num->num*2;     //one parameter one return type we using apply method
		System.out.println(func.apply(5));
		
		BiFunction<Integer, Integer, String> bifunc=(a,b)->"Addition :"+(a+b);
		System.out.println(bifunc.apply(30, 30));     //two paramter one return type we using apply method
		
		
		//**********************************************************************
		
		
		
		

	}

}
