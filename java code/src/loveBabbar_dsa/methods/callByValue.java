package loveBabbar_dsa.methods;

public class callByValue {

    static void solve (int n){
        System.out.println("inside solve: " +n);
        n=n*10;
        System.out.println("inside solve: " +n);
    }

    static void main() {
         int n = 5;
         System.out.println("inside main : " +n);
         solve(5);
         System.out.println("inside main : " +n);
    }
}
