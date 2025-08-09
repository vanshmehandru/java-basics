public class EarthVolume {
    public static void main(String[] args) {
    // Radius of Earth in kilometers
     
    double radiusKm = 6378.0;
    
    // Value of pi
    double pi = Math.PI;
    
    // Calculate volume in cubic kilometers using the sphere volume formula 
    double volumeKm3 = (4.0 / 3.0) * pi * Math.pow(radiusKm, 3);
    
    // Convert volume from cubic kilometers to cubic miles (1 km^3 = 0.621371^3 miles^3) 
    double conversionFactor = 0.621371;
    double volumeMiles3 = volumeKm3 * Math.pow(conversionFactor, 3);
    
    
    // Display the results in one sentence
    System.out.println("The volume of Earth is " + volumeKm3 + " cubic kilometers and " + volumeMiles3 + " cubic miles.");
    }
    }
    