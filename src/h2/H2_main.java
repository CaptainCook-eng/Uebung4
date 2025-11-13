package h2;

public class H2_main {

    static boolean x = true, y = false, a = true, b = true, c = true;

    static int input = 10;

    static boolean e1 = x, e2 = y, e3 = (x != y);

    public static void main(String[] args) {

        if ( input == 10 || input == 11) {
            x = true;
        } else {
            x = false;

            if ( input == 11 || input == 1 ) {
                y = true;
            } else {
                y = false;
            }

            if ( e1 && e2 ) {
                a = true;
            } else {
                a = false;
            }

            if ( e1 || e3 ) {
                b = true;
            } else {
                b = false;
            }

            if (( !x && !y) || ( x && !y )) {
                c = true;
            } else {
                c = false;
            }
        }
        System.out.printf( "x: %s %n y: %s %n a: %s %n b: %s %n c: %s %n", x, y, a, b, c);
    }


}