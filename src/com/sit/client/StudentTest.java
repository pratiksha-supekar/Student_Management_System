package com.sit.client;

import java.util.Scanner;
import com.sit.controller.Student;

public class StudentTest {
	// Declaring Array
	static int index = 0;
	static int maxvalue = 10;
	static Student[] student = new Student[maxvalue];

	// Scanner
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		while (true) {
			System.out.println("*******Welcome To Student Management System******");
			System.out.println(
					"1.Add Student\n 2.Display All Student Records\n 3.Search Student by ID\n 4.Search Student by Name\n 5. Search Student Whose Marks is Greater Than 70\n 6.Search Student Whose Marks is less than 70");
			System.out.println("Enter Your Choice:-");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.println("Enter Student ID:-");
				int id = sc.nextInt();
				System.out.println("Enter Student Name:-");
				String name = sc.next();
				System.out.println("Enter Student marks:-");
				double mark = sc.nextDouble();

				// creation of student object
				System.out.println("Enter student ID");
				int id1 = sc.nextInt();
				boolean id1found = false;
				for (Student obj1 : student) {
					if (obj1 != null) {
						if (obj1.id == id1found) {
							id1found = true;
							System.err.println("Id is already Present..!");
							break;
						}
					}
				}
				if (!id1found) {
					System.out.println("Add is not present ..Now you can add records");
					System.out.println("Enter Additional details such as sname ,smarks");

				}
				Student obj = new Student(sc.nextInt(), sc.next(), sc.nextDouble());
				obj.sid = id;
				obj.sname = name;
				obj.smarks = mark;

				student[index++] = obj;
				System.out.println("Student Record Added Sucessfully");

				break;

			case 2:
				System.out.println("Display All Student Records:-");
				for (Student obj1 : student) {
					if (obj1 != null) {
						System.out.println(obj1);
					}
				}
				break;

			case 3:
				System.out.println("Enter id of Student To be searched");
				int id1 = sc.nextInt();
				boolean found = false;

				for (Student obj1 : student) {
					if (obj1 != null) {
						if (obj1.sid == id1) {
							found = true;
							System.out.println(obj1);
						}
					}
				}

				if (!found) {
					System.out.println("Id is not present!!!");
				}

				break;

			case 4:
				System.out.println("Enter Student name to be searched..");
				String byname = sc.next();
				boolean founded = false;

				for (Student obj1 : student) {
					if (obj1 != null) {
						if (obj1.sname.equals(byname)) {
							founded = true;
							System.out.println("obj1");
						}
					}
				}

				if (!founded) {
					System.out.println("Student Name does Not exist");

				}
				break;

			case 5:
				System.out.println("Search student marks greater than 70:-");
				boolean founded1 = false;

				for (Student obj1 : student) {
					if (obj1 != null) {

						if (obj1 < 70) {
							founded1 = true;
							System.out.println(obj1);
						}
					}
				}

//		
//								
//								

			}
		}
	}

}
