package loveBabbar_dsa.methods;
//method name same parameter different
public class methodOverloading {
    static int add(int x,int y){
        int sum = x+y;
        return sum;
    }

    static  int add(int a ,int b, int c ){
        int addition = a+b+c;
        return addition;
    }

    static void main() {
        int ans1 = add(5,6);
        System.out.println("x+y: " +ans1);

      int ans2 =  add(1,2,3);
      System.out.println("a+b+c: " + ans2);
    }
}
