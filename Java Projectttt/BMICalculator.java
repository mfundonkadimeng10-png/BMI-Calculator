import java.util.Scanner;
import java.util.Locale;

public class BMICalculator {
	
	public static void main(String[] args) {
		
		Scanner scanner = new  Scanner(System.in);
		scanner.useLocale(Locale.US);
		
		
	System.out.println("===================================");
    System.out.println("MANDEM FITNESS BMI CALCULATOR");
    System.out.println("===================================");
    String choice = "Yes";
	do {
		//Input 
		System.out.print("\nEnter your weight my man(kg):");
		double weight =scanner.nextDouble();
	
		double height =scanner.nextDouble();
		
		//Validation for the values
		if (weight <=0 || height <= 0) {
			System.out.println("Invalid input! Height and weight must be positive numbers.");
			continue;
		}

        // BMI Calculation
		double bmi = calculateBMI(weight,height);
		calculateBMI(weight, height);
		
		// Determine category
		String category =
		determineBMICategory(bmi);
		
		// Output  
		System.out.printf("\nYour BMI is: %2f\n" , bmi);
		System.out.println("Category: " + category);
		// Custom feedback
		giveAdvice(category);
		// Repeat option
		System.out.print("\nDo you want to calculate again? (yes/no) ");
		choice = scanner.next();
	} while 
	(choice.equalsIgnoreCase("yes"));
	
	System.out.println("\nThanks for using Mandem Fitness BMI Calculator!");
	scanner.close();
	}
	
	// Method to calculate BMI 
	public static double
	calculateBMI(double weight, double height)
	{
		return weight / (height * height);
	}
	
	// Updated BMI categories
	public static String 
	determineBMICategory(double bmi) {
		if (bmi < 18.5) {
			return "Underweight";
		} else if (bmi < 25) {
			return "Normal weight";
		} else if (bmi < 30) {
			return "Overweight";
		} else if (bmi < 35) {
			return "Obese";
		} else {
			return "Severely obese";
		}
	}
	
	// Custom advice method (makes it UNIQUE)
	public static void giveAdvice(String category) {
		switch (category) {
			case "Underweight":
			System.out.println("You may need to eat more and gain weight.");
			break;
			case "Normal weight":
			System.out.println("Great job! Keep maintaining your lifestyle.");
			break;
			case "Overweight":
			System.out.println("Consider exercising more and eating healthier.");
			break;
			case "Obese":
			System.out.println("It's important to improve your health habits.");
			break;
			case "Severely obese":
			System.out.println("Seek medical advice and start a fitness plan.");
			break;
		}
	}
}
	
	
		
	
		
	
	
	
	



		

			
	
	
    
	
	
    
		
		
				
													
																
							
			
		
		
		
		
		
	
	















	
	
	
	
	

		