import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");

				if (!s.hasNext()) {
                    break;
                }

                Rational number1 = Rational.fromString(s.next());
                String operator = s.next();
                Rational number2 = Rational.fromString(s.next());
                Rational result;

                switch (operator) {
                case "+":
                    result = number1.add(number2);
                    System.out.print("Sum is: ");
                    break;

                case "-":
                    result = number1.add(number2.neg());
                    System.out.print("Difference is: ");
                    break;

                case "*":
                    result = number1.mul(number2);
                    System.out.print("Product is: ");
                    break;

                case "/":
                    result = number1.mul(number2.inv());
                    System.out.print("Quotient is: ");
                    break;

                default:
                    System.out.print("Invalid operation");
                    continue;
                }

                System.out.println(result);
			}
		}

	}

}
