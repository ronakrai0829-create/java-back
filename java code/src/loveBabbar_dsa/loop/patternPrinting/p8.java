package loveBabbar_dsa.loop.patternPrinting;

public class p8 {

    static void main() {

        int rows = 4;
        int cols = 6;

        for (int row = 1; row <= rows; row++) {

            for (int col = 1; col <= cols; col++) {

                if (row == 1 || row == rows || col == 1 || col == cols) {
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}