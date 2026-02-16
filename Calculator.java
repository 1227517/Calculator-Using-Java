import java.util.Scanner;
public class Calculator {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Welcome to Your Calculator App-");
    System.out.println("Enter the first Number:");
    int num1 = input.nextInt();
    System.out.println("Enter the second Number:");
    int num2 = input.nextInt();
    System.out.println("Choose Operation : (+, - , /, * , %) ");
    char op = input.next().charAt(0);
    double result = 0;
    switch(op){
        case '+' : result = num1 + num2;
        break;
        case '-' : result = num1 - num2;
        break;
        case '/' : if(num2 != 0) result = num1/num2;
        else System.out.println("Error! , Division by Zero.");
        break;
        case '*' : result = num1 * num2;
        break;
        case '%' : result = num1 % num2;
        break;
        default : System.out.println("Invalid Operation");
    }
    System.out.println("Result: " + result);
}
}
