import java.io.File;
import java.io.*;

public class Driver {

    public static void test1() {

        double[] coefficients = { 6.0, -2.0, 4.0 };
        int[] nonzeroTerms = { 0, 1, 3 };
        Polynomial p = new Polynomial(coefficients, nonzeroTerms);

        // 6 * 1 - 2 * 3 + 4 * 3^3 = 108
        System.out.println(p.evaluate(3));
    }

    public static void test2() {

        double[] coefficients = { -3.0, -1.0, -1.0, 5.0 };
        int[] nonzeroTerms = { 0, 2, 3, 5 };
        Polynomial p = new Polynomial(coefficients, nonzeroTerms);

        System.out.println(p.hasRoot(1));
        System.out.println(p.hasRoot(-1));
    }

    public static void test3() {

        double[] coefficients1 = { -3.0, -1.0, -1.0, 5.0 };
        int[] nonzeroTerms1 = { 0, 2, 3, 5 };
        Polynomial p1 = new Polynomial(coefficients1, nonzeroTerms1);

        double[] coefficients2 = { 6.0, -2.0, 4.0 };
        int[] nonzeroTerms2 = { 0, 1, 3 };
        Polynomial p2 = new Polynomial(coefficients2, nonzeroTerms2);

        Polynomial result = p1.add(p2);
        for (int i = 0; i < result.coefficients.length; i++) {
            System.out.printf("+%fx%d ", result.coefficients[i], result.nonzeroTerms[i]);
        }

    }

    public static void test4() {

        double[] coefficients1 = { -3.0, -1.0, -1.0, 5.0 };
        int[] nonzeroTerms1 = { 0, 2, 3, 5 };
        Polynomial p1 = new Polynomial(coefficients1, nonzeroTerms1);
        // -3 - x2 - x3 + 5x5

        double[] coefficients2 = { 6.0, -2.0, 4.0 };
        int[] nonzeroTerms2 = { 0, 1, 3 };
        Polynomial p2 = new Polynomial(coefficients2, nonzeroTerms2);
        // 6 - 2x + 4x3

        Polynomial result = p1.multiply(p2);
        for (int i = 0; i < result.coefficients.length; i++) {
            System.out.printf("+%fx%d ", result.coefficients[i], result.nonzeroTerms[i]);
        }

    }

    public static void test5() {
        double[] coefficients = { -3.0, -1.0, -1.0, 5.0 };
        int[] nonzeroTerms = { 0, 2, 3, 5 };
        Polynomial p = new Polynomial(coefficients, nonzeroTerms);

        p.saveToFile("./test.txt");
    }

    public static void main(String[] args) {

        test5();
    }
}
