package com.util;

import java.util.Scanner;

public class InputUtil {

	public static int getValidInteger(Scanner sc, String message) {

		while (true) {
			System.out.print(message);

			if (sc.hasNextInt()) {
				return sc.nextInt();
			}

			System.out.println("[!] Invalid input! Please enter a number.");
			sc.nextLine(); // Clear invalid input
		}
	}

	public static String getValidName(Scanner sc) {

		while (true) {

			System.out.print("Enter Your Name: ");

			String name = sc.nextLine().trim();

			if (name.length() < 3) {
				System.out.println("[!] Invalid input! Please enter at least 3 characters.");
			} else {
				return name;
			}
		}
	}

	public static String getValidEmail(Scanner sc) {
		while (true) {
			System.out.print("Enter Email Address: ");
			String email = sc.nextLine().trim();

			if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
				return email;
			}

			System.out.println("[!] Invalid email address.");
		}
	}

	public static String getValidMobile(Scanner sc) {
		while (true) {
			System.out.print("Enter Mobile Number: ");
			String mobile = sc.nextLine().trim();

			if (mobile.matches("[6-9][0-9]{9}")) {
				return mobile;
			}

			System.out.println("[!] Enter a valid 10-digit mobile number.");
		}
	}

	public static String getValidAddress(Scanner sc) {
		while (true) {
			System.out.print("Enter Delivery Address: ");
			String address = sc.nextLine().trim();

			if (address.length() < 5) {
				System.out.println("[!] Invalid input! Please enter at least 5 characters.");
			} else {
				return address;
			}
		}
	}
}