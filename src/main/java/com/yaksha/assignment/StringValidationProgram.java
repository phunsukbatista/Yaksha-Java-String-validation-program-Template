package com.yaksha.assignment;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringValidationProgram {

	public static void main(String[] args) {
		// Sample test cases
		String alphabetic = "HelloWorld";
		String alphanumeric = "Hello123";
		String invalidAlphabetic = "Hello123";
		String invalidAlphanumeric = "Hello@123";

		// Validate if the input string is a valid alphabetic string
		if (isValidAlphabetic(alphabetic)) {
			System.out.println(alphabetic + " is a valid alphabetic string.");
		} else {
			System.out.println(alphabetic + " is NOT a valid alphabetic string.");
		}

		// Validate if the input string is a valid alphanumeric string
		if (isValidAlphanumeric(alphanumeric)) {
			System.out.println(alphanumeric + " is a valid alphanumeric string.");
		} else {
			System.out.println(alphanumeric + " is NOT a valid alphanumeric string.");
		}

		// Validate an invalid alphabetic string
		if (isValidAlphabetic(invalidAlphabetic)) {
			System.out.println(invalidAlphabetic + " is a valid alphabetic string.");
		} else {
			System.out.println(invalidAlphabetic + " is NOT a valid alphabetic string.");
		}

		// Validate an invalid alphanumeric string
		if (isValidAlphanumeric(invalidAlphanumeric)) {
			System.out.println(invalidAlphanumeric + " is a valid alphanumeric string.");
		} else {
			System.out.println(invalidAlphanumeric + " is NOT a valid alphanumeric string.");
		}
	}

	// Method to check if a string represents a valid alphabetic string
	public static boolean isValidAlphabetic(String input) {
		String alphabeticRegex = "^[a-zA-Z]+$";
		Pattern pattern = Pattern.compile(alphabeticRegex);
		Matcher matcher = pattern.matcher(input);
		return matcher.matches();
	}

	// Method to check if a string represents a valid alphanumeric string
	public static boolean isValidAlphanumeric(String input) {
		String alphanumericRegex = "^[a-zA-Z0-9]+$";
		Pattern pattern = Pattern.compile(alphanumericRegex);
		Matcher matcher = pattern.matcher(input);
		return matcher.matches();
	}
}
