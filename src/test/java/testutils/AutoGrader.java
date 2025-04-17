package testutils;

import com.yaksha.assignment.StringValidationProgram;

public class AutoGrader {

	// Test if the code correctly implements the string validation using regular
	// expressions
	public boolean testStringValidation() {
		System.out.println("Starting testStringValidation...");

		// Sample test cases
		String alphabeticTestValue = "HelloWorld";
		String alphanumericTestValue = "Hello123";
		String invalidAlphabeticTestValue = "Hello123";
		String invalidAlphanumericTestValue = "Hello@123";

		// Validate alphabetic and alphanumeric validation methods directly
		boolean alphabeticTestPassed = StringValidationProgram.isValidAlphabetic(alphabeticTestValue)
				&& !StringValidationProgram.isValidAlphabetic(invalidAlphabeticTestValue);
		boolean alphanumericTestPassed = StringValidationProgram.isValidAlphanumeric(alphanumericTestValue)
				&& !StringValidationProgram.isValidAlphanumeric(invalidAlphanumericTestValue);

		// Log the results of the tests
		System.out.println("Alphabetic validation test passed: " + alphabeticTestPassed);
		System.out.println("Alphanumeric validation test passed: " + alphanumericTestPassed);

		// Final result - all the checks should pass
		boolean result = alphabeticTestPassed && alphanumericTestPassed;

		System.out.println("Test result: " + result);
		return result;
	}
}
