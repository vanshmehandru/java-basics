import java.util.Scanner;
public class Height{
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
int[] ages = new int[3];
double[] heights = new double[3];
String[] names = {&quot;Amar&quot;, &quot;Akbar&quot;, &quot;Anthony&quot;};
for (int i = 0; i &lt; 3; i++) {
System.out.print(&quot;Enter age of &quot; + names[i] + &quot;: &quot;);

ages[i] = scanner.nextInt();
System.out.print(&quot;Enter height of &quot; + names[i] + &quot;: &quot;);
heights[i] = scanner.nextDouble();
}
int youngestIndex = 0;
int tallestIndex = 0;
for (int i = 1; i &lt; 3; i++) {
if (ages[i] &lt; ages[youngestIndex]) {
youngestIndex = i;
}
if (heights[i] &gt; heights[tallestIndex]) {
tallestIndex = i;
}
}
System.out.println(&quot;The youngest friend is: &quot; + names[youngestIndex]);
System.out.println(&quot;The tallest friend is: &quot; + names[tallestIndex]);
}
}