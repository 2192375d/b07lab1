import java.io.File;
import java.io.*;

class Polynomial {
    public double[] coefficients;
    public int[] nonzeroTerms;

    private void bubbleSortTerms() {

        int N = nonzeroTerms.length;

        boolean swapped = true;
        for (int i = 0; i < N - 1 && swapped == true; i++) {
            swapped = false;
            for (int j = 0; j < N - 1 - i; j++) {
                if (nonzeroTerms[j] > nonzeroTerms[j + 1]) {
                    int temp1 = nonzeroTerms[j];
                    nonzeroTerms[j] = nonzeroTerms[j + 1];
                    nonzeroTerms[j + 1] = temp1;

                    double temp2 = coefficients[j];
                    coefficients[j] = coefficients[j + 1];
                    coefficients[j + 1] = temp2;
                }
            }
        }
    }

    public Polynomial() {
        coefficients = new double[0];
        nonzeroTerms = new int[0];
    }

    public Polynomial(double coefficients[], int[] nonzeroTerms) {

        this.coefficients = new double[coefficients.length];
        this.nonzeroTerms = new int[nonzeroTerms.length];
        for (int i = 0; i < coefficients.length; i++) {
            this.coefficients[i] = coefficients[i];
        }
        for (int i = 0; i < nonzeroTerms.length; i++) {
            this.nonzeroTerms[i] = nonzeroTerms[i];
        }

        bubbleSortTerms();
    }

    public Polynomial(File f) {
        if (f.length() == 0) {
            coefficients = new double[0];
            nonzeroTerms = new int[0];
            return;
        }

        try {

            BufferedReader r = new BufferedReader(new FileReader(f.getPath()));
            String line = r.readLine();

            String[] nonzeroTermsStr = line.split("(?=[+-])");

            coefficients = new double[nonzeroTermsStr.length];
            nonzeroTerms = new int[nonzeroTermsStr.length];

            if (nonzeroTermsStr[0].indexOf("x") == -1) {
                coefficients[0] = Integer.parseInt(nonzeroTermsStr[0]);
                nonzeroTerms[0] = 0;
            } else {
                if (nonzeroTermsStr[0].charAt(0) == '-') {
                    int split = nonzeroTermsStr[0].indexOf("x");

                    coefficients[0] = Integer.parseInt(nonzeroTermsStr[0], 1, split, 10);
                    nonzeroTerms[0] = Integer.parseInt(nonzeroTermsStr[0], split + 1, nonzeroTermsStr[0].length(), 10);

                    coefficients[0] *= nonzeroTermsStr[0].charAt(0) == '+' ? 1 : -1;
                } else {
                    int split = nonzeroTermsStr[0].indexOf("x");

                    coefficients[0] = Integer.parseInt(nonzeroTermsStr[0], 0, split, 10);
                    nonzeroTerms[0] = Integer.parseInt(nonzeroTermsStr[0], split + 1, nonzeroTermsStr[0].length(), 10);
                }
            }

            for (int i = 1; i < nonzeroTermsStr.length; i++) {
                int split = nonzeroTermsStr[i].indexOf("x");

                coefficients[i] = Integer.parseInt(nonzeroTermsStr[i], 1, split, 10);
                nonzeroTerms[i] = Integer.parseInt(nonzeroTermsStr[i], split + 1, nonzeroTermsStr[i].length(), 10);

                coefficients[i] *= nonzeroTermsStr[i].charAt(0) == '+' ? 1 : -1;

            }

            bubbleSortTerms();
            r.close();

        } catch (

        FileNotFoundException e) {
            System.out.println("error, file not found");
        } catch (IOException e) {
            System.out.println("error, IO error");
        }
    }

    private boolean isNonzeroEntry(int value) {

        int min = 0;
        int max = nonzeroTerms.length - 1;
        int mid = 0;

        while (min <= max) {
            mid = min + (max - min) / 2;

            if (nonzeroTerms[mid] < value) {
                min = mid + 1;
            }

            else if (nonzeroTerms[mid] > value) {
                max = mid - 1;
            }

            else {
                return true;
            }
        }

        return false;
    }

    public Polynomial add(Polynomial p) {
        if (coefficients.length == 0) {
            return p;
        }

        if (p.coefficients.length == 0) {
            return this;
        }

        int n = 0;

        for (int i = 0; i < nonzeroTerms.length; i++) {
            if (!p.isNonzeroEntry(nonzeroTerms[i])) {
                n++;
            }
        }
        n += p.nonzeroTerms.length;

        double[] resultCoefficients = new double[n];
        int[] resultNonzeroTerms = new int[n];

        // boolean is_self_turn = true;

        int i = 0;
        int j = 0;

        for (int count = 0; i + j < coefficients.length + p.coefficients.length; count++) {
            if (i >= coefficients.length) {
                resultCoefficients[count] = p.coefficients[j];
                resultNonzeroTerms[count] = p.nonzeroTerms[j];
                j++;
            } else if (j >= p.coefficients.length) {
                resultCoefficients[count] = coefficients[i];
                resultNonzeroTerms[count] = nonzeroTerms[i];
                i++;
            } else if (nonzeroTerms[i] < p.nonzeroTerms[j]) {
                resultCoefficients[count] = coefficients[i];
                resultNonzeroTerms[count] = nonzeroTerms[i];
                i++;
            } else if (nonzeroTerms[i] > p.nonzeroTerms[j]) {
                resultCoefficients[count] = p.coefficients[j];
                resultNonzeroTerms[count] = p.nonzeroTerms[j];
                j++;
            } else {
                resultCoefficients[count] = coefficients[i] + p.coefficients[j];
                resultNonzeroTerms[count] = nonzeroTerms[i];
                i++;
                j++;
            }
        }

        return new Polynomial(resultCoefficients, resultNonzeroTerms);
    }

    public void saveToFile(String fileName) {
        if (coefficients.length == 0) {
            return;
        }

        try {

            FileWriter w = new FileWriter(fileName);
            w.write(String.valueOf(coefficients[0]));
            if (nonzeroTerms[0] != 0) {
                w.write("x");
                w.write(String.valueOf(nonzeroTerms[0]));
            }

            for (int i = 1; i < coefficients.length; i++) {
                if (coefficients[i] > 0.0) {
                    w.write("+");
                }

                w.write(String.valueOf(coefficients[i]));
                w.write("x");
                w.write(String.valueOf(nonzeroTerms[i]));
            }

            w.close();

        } catch (FileNotFoundException e) {
            System.out.println("error, file not found");
        } catch (IOException e) {
            System.out.println("error, IO error");
        }

    }

    public Polynomial multiply(Polynomial p) {
        if (coefficients.length == 0 || p.coefficients.length == 0) {
            return new Polynomial();
        }

        double[] allCoefficients = new double[nonzeroTerms[nonzeroTerms.length - 1]
                + p.nonzeroTerms[p.nonzeroTerms.length - 1] + 1];

        for (int i = 0; i < coefficients.length; i++) {
            for (int j = 0; j < p.coefficients.length; j++) {
                allCoefficients[nonzeroTerms[i] + p.nonzeroTerms[j]] += coefficients[i] * p.coefficients[j];
            }
        }

        int n = 0;
        for (int i = 0; i < allCoefficients.length; i++) {
            if (allCoefficients[i] != 0.0) {
                n++;
            }
        }

        double[] resultCoefficients = new double[n];
        int[] resultNonzeroTerms = new int[n];
        int count = 0;

        for (int i = 0; i < allCoefficients.length; i++) {
            if (allCoefficients[i] != 0.0) {
                resultCoefficients[count] = allCoefficients[i];
                resultNonzeroTerms[count] = i;
                count++;
            }
        }

        return new Polynomial(resultCoefficients, resultNonzeroTerms);
    }

    public double evaluate(double value) {
        double result = 0;
        for (int i = 0; i < coefficients.length; i++) {
            result += coefficients[i] * Math.pow(value, nonzeroTerms[i]);
        }

        return result;
    }

    public boolean hasRoot(double value) {
        if (evaluate(value) == 0) {
            return true;
        }
        return false;
    }
}
