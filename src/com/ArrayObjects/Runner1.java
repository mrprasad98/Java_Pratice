package com.ArrayObjects;

public class Runner1 {

	public static void main(String[] args) {

		
		Person p[] = new Person[3];
		p[0] = new Person("Rajendra", 10);
		p[1] = new Person("Prasad",20);
		p[2] = p[0];
		
		System.out.println(p[0]);
		System.out.println(p[1]);
		System.out.println(p[2]);

	}

}
