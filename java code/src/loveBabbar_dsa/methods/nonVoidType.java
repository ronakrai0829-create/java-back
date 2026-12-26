package loveBabbar_dsa.methods;

public class nonVoidType {

    static int add(int x,int y){
           int sum = x*y;
           return sum;

    }

    static void main() {
      int result = add(5,2);
      System.out.println("Result: "+result);
    }
}
