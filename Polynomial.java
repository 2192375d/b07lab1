class Polynomial {
    public double[] coefficients;

    public Polynomial() {
        coefficients = new double[1];
        coefficients[0] = 0.0;
    }

    public Polynomial(double coefficients[]) {
        this.coefficients = new double[coefficients.length];
        for (int i = 0; i < coefficients.length; i++) {
            this.coefficients[i] = coefficients[i];
        }
    }

    public Polynomial add(Polynomial p) {
        boolean b = coefficients.length > p.coefficients.length ? true : false;
        double[] result = new double[b == true ? coefficients.length : p.coefficients.length];

        if (b == true) {

            for (int i = 0; i < p.coefficients.length; i++) {
                result[i] = coefficients[i] + p.coefficients[i];
            }

            for (int j = p.coefficients.length; j < coefficients.length; j++) {
                result[j] = coefficients[j];
            }
        }

        else {

            for (int i = 0; i < coefficients.length; i++) {
                result[i] = coefficients[i] + p.coefficients[i];
            }

            for (int j = coefficients.length; j < p.coefficients.length; j++) {
                result[j] = p.coefficients[j];
            }
        }

        return new Polynomial(result);
    }

    public double evaluate(double value) {
        double result = 0;
        for (int i = 0; i < coefficients.length; i++) {
            result += coefficients[i] * Math.pow(value, i);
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
