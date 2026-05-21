package rgr;

public class Derivative implements Evaluatable {
    private Evaluatable function;
    private double tolerance;

    public Derivative(Evaluatable function, double tolerance) {
        this.function = function;
        this.tolerance = tolerance;
    }

    private double calculateDifference(double x, double h) {
        return 0.5 * (function.evalf(x + h) - function.evalf(x - h)) / h;
    }

    @Override
    public double evalf(double x) {
        final int MAX_STEPS = 100;
        double h = 0.1;

        double one = calculateDifference(x, h);
        h *= 0.1;
        double two = calculateDifference(x, h);

        int step = 0;
        double tmp;
        boolean isPrecise;

        do {
            h *= 0.1;
            tmp = calculateDifference(x, h);
            isPrecise = (Math.abs(tmp - two) >= Math.abs(two - one)) ||
                    (Math.abs(two - one) < tolerance);

            if (step > MAX_STEPS) {
                System.err.println("Похибка: досягнуто ліміт ітерацій");
                break;
            }
            step++;
            one = two;
            two = tmp;
        } while (!isPrecise);

        return two;
    }
}