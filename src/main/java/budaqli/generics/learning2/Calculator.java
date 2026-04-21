package budaqli.generics.learning2;

public class Calculator <T extends Number> {
    public T add(T a, T b) {
        return (T) (a.doubleValue() + b.doubleValue());
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        Calculator<Number> calculator = new Calculator<Number>();
        System.out.println(calculator.add(a,b));
    }
}
