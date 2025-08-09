import java.util.Scanner;
public class BMI{
public static void main(String[] args) {

Scanner scanner = new Scanner(System.in);
System.out.print(&quot;Enter number of persons: &quot;);
int number = scanner.nextInt();
double[][] personData = new double[number][3]; // Weight, Height, BMI
String[] weightStatus = new String[number];
for (int i = 0; i &lt; number; i++) {
boolean validInput = false;
while (!validInput) {
try {
System.out.print(&quot;Enter weight of person &quot; + (i + 1) + &quot;: &quot;);
personData[i][0] = scanner.nextDouble();
if (personData[i][0] &lt;= 0) throw new Exception(&quot;Invalid weight&quot;);
System.out.print(&quot;Enter height of person &quot; + (i + 1) + &quot;: &quot;);
personData[i][1] = scanner.nextDouble();
if (personData[i][1] &lt;= 0) throw new Exception(&quot;Invalid height&quot;);
validInput = true;
} catch (Exception e) {
System.out.println(e.getMessage() + &quot;. Please enter valid values.&quot;);
scanner.nextLine();
i--; // Decrement the counter to re-enter details for the person
}
}
personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);

if (personData[i][2] &lt; 18.5) {
weightStatus[i] = &quot;Underweight&quot;;
} else if (personData[i][2] &lt; 24.9) {
weightStatus[i] = &quot;Normal weight&quot;;
} else if (personData[i][2] &lt; 29.9) {
weightStatus[i] = &quot;Overweight&quot;;
} else {

weightStatus[i] = &quot;Obese&quot;;
}
}

for (int i = 0; i &lt; number; i++) {
System.out.println(&quot;Person &quot; + (i + 1) + &quot;: Weight = &quot; + personData[i][0] +
&quot;, Height = &quot; + personData[i][1] + &quot;, BMI = &quot; + personData[i][2] +
&quot;, Status = &quot; + weightStatus[i]);
}
}
}