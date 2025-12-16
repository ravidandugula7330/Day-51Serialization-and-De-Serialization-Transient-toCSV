package com.codegnan.IOStream;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class CSVWriterExample {

	public static void main(String[] args) {
		List<Person>people=new ArrayList<>();
		people.add(new Person("Harshi",22,"AP"));
		people.add(new Person("Ravi",22,"hyd"));
		people.add(new Person("Virat",37,"Delhi"));
		people.add(new Person("Dhoni",40,"Ranchi"));
		try(PrintWriter out=new PrintWriter("people.csv")){
			out.print("name,age,city");
			out.println();
			for(Person person:people) {
				out.print(person.toCSV());
				out.println();
			}
			System.out.println("Data written to a file people.csv file");
		}catch(IOException e) {
			e.printStackTrace();
		}

	}

}