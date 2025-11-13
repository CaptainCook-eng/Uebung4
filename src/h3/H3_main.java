package h3;

public class H3_main {

    static float celsiusFloat = 14.2f;

    static double celsiusDouble =  14.2;

    public static void main(String[] args) {

        float result1 = celsiusFloat * 9/5 + 32;

        System.out.printf( " %s Celsius sind %s Fahrenheit (in float)", celsiusFloat, result1 );

        double result2 = celsiusDouble * 9/5 + 32;

        System.out.printf( " %s Celsius sind %s Fahrenheit (in double", celsiusDouble, result2 );
    }
}

