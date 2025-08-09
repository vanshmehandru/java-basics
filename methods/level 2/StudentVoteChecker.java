import java.util.*;
public class StudentVoteChecker
{
public static boolean canStudentVote(int age)
{
if(age < 0)
{
return false;
}
return age >= 18;
}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int[] studentAges = new int[10];
// Get ages for all students
for(int i = 0; i < studentAges.length; i++)
{
System.out.print("Enter age for student " + (i+1) + ": ");
studentAges[i] = sc.nextInt();
}
// Check and display voting eligibility for each student
System.out.println("\nVoting Eligibility Results:");
for(int i = 0; i < studentAges.length; i++)
{
boolean canVote = canStudentVote(studentAges[i]);
System.out.println("Student " + (i+1) + " (Age: " + studentAges[i] + "): " + (canVote ? "Can vote" : "Cannot vote"));
}
sc.close();
}
}
