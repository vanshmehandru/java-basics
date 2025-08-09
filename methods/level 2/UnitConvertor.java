import java.util.*;
public class UnitConvertor
{
public static double convertKmToMiles(double km)
{
double km2miles = 0.621371;
return km * km2miles;
}
public static double convertMilesToKm(double miles)
{
double miles2km = 1.60934;
return miles * miles2km;
}
public static double convertMetersToFeet(double meters)
{
double meters2feet = 3.28084;
return meters * meters2feet;
}
public static double convertFeetToMeters(double feet)
{
double feet2meters = 0.3048;
return feet * feet2meters;
}
public static double convertFahrenheitToCelsius(double fahrenheit)
{
double fahrenheit2celsius = (fahrenheit - 32) * 5 / 9;
return fahrenheit2celsius;
}
public static double convertCelsiusToFahrenheit(double celsius)
{
double celsius2fahrenheit = (celsius * 9 / 5) + 32;
return celsius2fahrenheit;
}
public static double convertPoundsToKilograms(double pounds)
{
double pounds2kilograms = 0.453592;
return pounds * pounds2kilograms;
}
public static double convertKilogramsToPounds(double kilograms)
{
double kilograms2pounds = 2.20462;
return kilograms * kilograms2pounds;
}
public static double convertGallonsToLiters(double gallons)
{
double gallons2liters = 3.78541;
return gallons * gallons2liters;
}
public static double convertLitersToGallons(double liters)
{
double liters2gallons = 0.264172;
return liters * liters2gallons;
}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the distance in kilometers: ");
double km = sc.nextDouble();
double km2miles = convertKmToMiles(km);
System.out.println("Distance in miles: " + km2miles);
System.out.println("Enter the distance in miles: ");
double miles = sc.nextDouble();
double miles2km = convertMilesToKm(miles);
System.out.println("Distance in kilometers: " + miles2km);
System.out.println("Enter the distance in meters: ");
double meters = sc.nextDouble();
double meters2feet = convertMetersToFeet(meters);
System.out.println("Distance in feet: " + meters2feet);
System.out.println("Enter the distance in feet: ");
double feet = sc.nextDouble();
double feet2meters = convertFeetToMeters(feet);
System.out.println("Distance in meters: " + feet2meters);
System.out.println("Enter the temperature in Fahrenheit: ");
double fahrenheit = sc.nextDouble();
double fahrenheit2celsius = convertFahrenheitToCelsius(fahrenheit);
System.out.println("Temperature in Celsius: " + fahrenheit2celsius);
System.out.println("Enter the temperature in Celsius: ");
double celsius = sc.nextDouble();
double celsius2fahrenheit = convertCelsiusToFahrenheit(celsius);
System.out.println("Temperature in Fahrenheit: " + celsius2fahrenheit);
System.out.println("Enter the weight in pounds: ");
double pounds = sc.nextDouble();
double pounds2kilograms = convertPoundsToKilograms(pounds);
System.out.println("Weight in kilograms: " + pounds2kilograms);
System.out.println("Enter the weight in kilograms: ");
double kilograms = sc.nextDouble();
double kilograms2pounds = convertKilogramsToPounds(kilograms);
System.out.println("Weight in pounds: " + kilograms2pounds);
System.out.println("Enter the volume in gallons: ");
double gallons = sc.nextDouble();
double gallons2liters = convertGallonsToLiters(gallons);
System.out.println("Volume in liters: " + gallons2liters);
System.out.println("Enter the volume in liters: ");
double liters = sc.nextDouble();
double liters2gallons = convertLitersToGallons(liters);
System.out.println("Volume in gallons: " + liters2gallons);
sc.close();
}
}
