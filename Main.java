public class Main {
    public static void main(String[] args) {
        double res = toFahrenheit(0);
        System.out.println( "Fahrenheit: " + res);
    }

    public static double toFahrenheit(double celsius) {
        return celsius * 9.0 /5 + 32;
    }
}

