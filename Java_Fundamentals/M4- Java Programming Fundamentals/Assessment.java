/* Write a Java program with these requirements:
1. Create a public class named StudentDetails (I am using it as assessment).
2. Create the main() method.
3. Declare these variables:
- String name = "Sai";
- int age = 22;
- double percentage = 89.5678;

4. Print the following information using printf():
Student Details
Name: Sai
Age: 22
Percentage: 89.57
Learning Java Programming!

Conditions:
- Use %s, %d, and %.2f appropriately.
- Use %n to move to new lines.
- Don't hardcode the variable values in the formatted output.
- Keep proper indentation.*/

public class Assessment {
    public static void main(String[] args) {
        
        String name = "sai";
        int age = 22;
        double percentage = 89.5678;

        System.out.printf("Student Details %nName: %s %nAge: %d %nPercentage: %.2f %nLearning Java Programming!", name, age, percentage);
        
    }
}
