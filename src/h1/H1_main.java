package h1;

public class H1_main {

    static int zone = 4;
    static double price = 0;

    public static void main(String[] arg) {

        switch ( zone ) {

            case 1:
                price = 2.0;
                break;

            case 2:
                price = 2.35;
                break;

            case 3, 4:
                price = 2.85;
                break;

            case 5:
                price = 3.55;
                break;

            // Für zone >= 6
            default:
                price = 4.00;



        }
        System.out.printf("Die Fahrkarte kostet: %s, weil %s Zonen befahren wurden.", price, zone);
    }

}
