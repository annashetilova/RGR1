package rgr;

public class AnalyticalFunction implements Evaluatable {
    private double a;

    public AnalyticalFunction(double a) {
        this.a = a;
    }

    public void setA(double a) {
        this.a = a;
    }

    @Override
    public double evalf(double x) {
        return Math.exp(-a * x * x) * Math.sin(x);
    }
}