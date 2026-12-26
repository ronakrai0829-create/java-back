package loveBabbar_dsa.loop.patternPrinting;

public class p7 {
    static void main() {
        int n = 4 ;
        for (int i = 1 ; i<=n ; i++){
        for (int j =1 ; j<=i-1 ; j++){
            System.out.print(" ");
        }
        for (int j =1 ; j<= 2*n -2*i +1; j++){
            System.out.print("* ");
        }
        System.out.println();
        }
    }
}
