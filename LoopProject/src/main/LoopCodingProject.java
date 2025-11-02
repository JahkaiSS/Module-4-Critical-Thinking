package main;
import java.util.Scanner;
import java.util.Arrays;

public class LoopCodingProject {

	public static void main(String[] args) {
		int iterations 			= 0;
		float[] userValues 		= new float[5];
//		float[] userValues = {2.55f, 6000.25f, 100.5f, 6500000f, 0.005f};
		Scanner valueScanner 	= new Scanner(System.in); 
		
		while (iterations < 5) {
			if (iterations == 0) {
				System.out.println("Enter value " + (iterations + 1));
				userValues[iterations] = valueScanner.nextFloat();  
			} else if (iterations == 1) {
				System.out.println("Enter value " + (iterations + 1));  
				userValues[iterations] = valueScanner.nextFloat();  
			} else if (iterations == 2) {
				System.out.println("Enter value " + (iterations + 1));  
				userValues[iterations] = valueScanner.nextFloat();  
			} else if (iterations == 3) {
				System.out.println("Enter value " + (iterations + 1));    
				userValues[iterations] = valueScanner.nextFloat();
			} else if (iterations == 4) {
				System.out.println("Enter value " + (iterations + 1));  
				userValues[iterations] = valueScanner.nextFloat(); 
			}
			
			iterations 	+= 1;
			
		} 

//		System.out.println(Arrays.toString(userValues));
		
		
		
		
		
		// SUM (add it up)
		float sum = 0;
		
		for (int i = 0; i < 5; i++) {
			sum += userValues[i];
		} 
		System.out.println("sum: " + sum);
		
		
		// Average (total divided by the array's length)
		float average = sum / userValues.length;
		System.out.println("average value: " + average);
		
		// Maximum value (use comparisons through the list)
		float max = userValues[0];
		for (int i = 0; i < 4; i++) {
			if (userValues[i + 1] > max) {
				max = userValues[i + 1];
			}
			
		}

		System.out.println("maximum value: " + max);
		// Minimum value (similar to max but check for smaller values)
		float min = userValues[0];
		for (int i = 0; i < 4; i++) {
			if (userValues[i + 1] < min) {
				min = userValues[i + 1];
			}
			
		}
		System.out.println("minimum value: " + min);
		// total interest = total * .2
		float totalInterest = sum * 0.2f;
		System.out.println("The interest based on a total of $" + sum + " is $" + totalInterest);
	} 
}

