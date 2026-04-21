package budaqli.generics.learning2;

public class Calculator <T extends Number> {
    public double add(T a, T b) {
        String s1 = String.valueOf(a);
        String s2 = String.valueOf(b);
//        return (T) Double.valueOf(a.doubleValue() + b.doubleValue());
        return a.doubleValue() + b.doubleValue();
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        Calculator<Integer> calculator = new Calculator<>();

        System.out.println((int) calculator.add(a, b));
    }
}
