import java.util.Scanner;

public class Program1 extends Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator cal = new Calculator();

        System.out.println("Enter first number:");
        double a = sc.nextDouble();

        System.out.println("Enter second number:");
        double b = sc.nextDouble();

        System.out.println("Enter operation (add / sub / mul / div):");
        String operation = sc.next();

        if (operation.equals("add")) {
            System.out.println("Result = " + cal.add(a, b));
        } 
        else if (operation.equals("sub")) {
            System.out.println("Result = " + cal.subtract(a, b));
        } 
        else if (operation.equals("mul")) {
            System.out.println("Result = " + cal.multiply(a, b));
        } 
        else if (operation.equals("div")) {
            System.out.println("Result = " + cal.divide(a, b));
        } 
        else {
            System.out.println("Invalid Operation");
        }

        sc.close();
    }
}

