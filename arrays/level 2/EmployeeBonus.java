import java.util.Scanner;
public class EmployeeBonus {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
double[] salaries = new double[10];
double[] yearsOfService = new double[10];
double[] bonus = new double[10];
double[] newSalaries = new double[10];
double totalBonus = 0;
double totalOldSalary = 0;
double totalNewSalary = 0;
for (int i = 0; i &lt; 10; i++) {
boolean validInput = false;
while (!validInput) {
try {
System.out.print(&quot;Enter salary of employee &quot; + (i + 1) + &quot;: &quot;);
salaries[i] = scanner.nextDouble();

if (salaries[i] &lt;= 0) throw new Exception(&quot;Invalid salary&quot;);
System.out.print(&quot;Enter years of service for employee &quot; + (i + 1) + &quot;: &quot;);
yearsOfService[i] = scanner.nextDouble();
if (yearsOfService[i] &lt; 0) throw new Exception(&quot;Invalid years of service&quot;);
validInput = true;
} catch (Exception e) {
System.out.println(e.getMessage() + &quot;. Please enter valid values.&quot;);
scanner.nextLine();
i--;
}
}
}
for (int i = 0; i &lt; 10; i++) {
if (yearsOfService[i] &gt; 5) {
bonus[i] = salaries[i] * 0.05;
} else {
bonus[i] = salaries[i] * 0.02;
}
newSalaries[i] = salaries[i] + bonus[i];
totalBonus += bonus[i];
totalOldSalary += salaries[i];
totalNewSalary += newSalaries[i];
}
System.out.println(&quot;Total Bonus Payout: &quot; + totalBonus);
System.out.println(&quot;Total Old Salary: &quot; + totalOldSalary);
System.out.println(&quot;Total New Salary: &quot; + totalNewSalary);
}
}