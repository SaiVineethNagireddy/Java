public class FormattingOutput {
    public static void main(String[] args) {

        int age = 25;
        String name = "sai";
        double percent = 86.5678;
        double trick = 86.6778;

        System.out.println("Hello!!");
        System.out.print("My Name is sai ");
        System.out.println("I am learning java ");
        System.out.print("I am from hyd ");
        System.out.printf("My age is %d \n", age);
        System.out.printf("My name is %s and my age is %d \n", name, age);
        System.out.printf("My percent is %.2f \n", percent);
        System.out.println("if  we use .2f will it print 86.67 or 86.68 or 86.677");
        System.out.printf("the correct value is %.2f", trick);
        System.out.printf("A%nB%nC\nboth these send to next line");

    }
}