package loveBabbar_dsa.loop.patternPrinting;

public class p4 {
    static void main() {

        int n = 5;
        for (int row =1 ; row<=n ; row++){

            //coloum
            //space
            for (int col =1; col<=n-row; col++){
                System.out.print(" ");
            }

            //star
            for (int col = 1; col<=n ; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
