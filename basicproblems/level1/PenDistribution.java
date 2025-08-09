public class PenDistribution {
    public static void main(String[] args) {
    // Given values
    int totalPens = 14; int totalStudents = 3;
    
    // Calculating pens per student and remaining pens 
    int pensPerStudent = totalPens / totalStudents;
    int remainingPens = totalPens % totalStudents;
     
    
    // Displaying the results
    System.out.println("The Pen Per Student is " + pensPerStudent + " and the remaining pen not distributed is " + remainingPens);
    }
    }
    