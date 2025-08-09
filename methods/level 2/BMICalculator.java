import java.util.*;
public class BMICalculator
{
public static double calculateBMI(double weight, double heightCm)
{
// Convert height from cm to meters
double heightM = heightCm / 100.0;
return weight / (heightM * heightM);
}
public static String getBMIStatus(double bmi)
{
if (bmi < 18.5)
{
return "Underweight";
}
else if (bmi >= 18.5 && bmi < 25)
{
return "Normal weight";
}
else if (bmi >= 25 && bmi < 40)
{
return "Overweight";
}
else
{
return "Obese";
}
}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
double[][] personData = new double[10][3]; // [weight, height, BMI]
String[] bmiStatus = new String[10];
// Get input for weight and height
for (int i = 0; i < 10; i++)
{
System.out.println("\nPerson " + (i+1));
System.out.print("Enter weight (kg): ");
personData[i][0] = sc.nextDouble();
System.out.print("Enter height (cm): ");
personData[i][1] = sc.nextDouble();
// Calculate and store BMI
personData[i][2] = calculateBMI(personData[i][0], personData[i][1]);
// Get BMI status
bmiStatus[i] = getBMIStatus(personData[i][2]);
}
// Display results
System.out.println("\nBMI Analysis Results:");
System.out.println("Person\tWeight(kg)\tHeight(cm)\tBMI\t\tStatus");
System.out.println("--------------------------------------------------------");
for (int i = 0; i < 10; i++)
{
System.out.printf("%d\t%.1f\t\t%.1f\t\t%.2f\t\t%s%n",
(i+1),
personData[i][0],
personData[i][1],
personData[i][2],
bmiStatus[i]);
}
sc.close();
}
}
