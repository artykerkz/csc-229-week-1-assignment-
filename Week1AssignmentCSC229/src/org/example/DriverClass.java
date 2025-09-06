package org.example;


public class DriverClass {
  public static void main(String[] args) {
  	//Default constructor + setters
  	Course c1 = new Course();
  	System.out.println("Default c1: " + c1);
  	
  	c1.setId(229);
  	c1.setName("Data Structures");
  	c1.setCode("CSC-229");
  	System.out.println("Updated c1: " + c1);
  	
  	//Overloaded constructor
  	Course c2 = new Course(101, "Intro to CS", "CSC-101");
  	System.out.println("Constructed c2: " + c2);
  	
  	c2.setId(102);
  	c2.setName("Intro to Programming");
  	c2.setCode("CSC-102");
  	System.out.println("Updated c2: "+ c2);
  	
  	//Getter demo
  	System.out.println("c2 Name via getter: " + c2.getName());

  }

}