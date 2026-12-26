package loveBabbar_dsa.methods;



public class Method {
   static void printMultiple2(){
        for(int i = 1 ; i<=10 ; i++){
            int ans = 2*i;
            System.out.println("->"+ans);
        }
    }


    static void main() {
            System.out.println("hi");
            //method call
            printMultiple2();
            System.out.println("bye");
    }
}
