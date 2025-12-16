package com.codegnan.IOStream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TransientExample {

	public static void main(String[] args) throws ClassNotFoundException {
String filePath="emp.txt";
		
		System.out.println("Serialization Started");
		Emp2 employee1=new Emp2(101,"harshi",50000,"hyd","java");
		System.out.println("Employee Details Before Serialization");
		employee1.displayEmpDetails();
		try(FileOutputStream fos=new FileOutputStream(filePath);
				ObjectOutputStream oos=new ObjectOutputStream(fos)){
			oos.writeObject(employee1);
			System.out.println("Serialized employee Object : " + employee1);
			System.out.println("Serialization ended");
			System.out.println();
		}catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("De-Serialization Started");
		try(FileInputStream fis=new FileInputStream(filePath);
				ObjectInputStream ois=new ObjectInputStream(fis)){
			System.out.println("Employee details after De-Serialization");
			Employee emp2=(Employee)ois.readObject();
			System.out.println("De-Serialization employee Object : " + emp2);
			emp2.displayEmpDetails();
			System.out.println("De-Serialization Ended");
			System.out.println();
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
	}
		