package loveBabbar_dsa.Polymorphism;

public class Calculator {
//overloading using same add function with different attributes
    int add(int a, int b) {
        return a + b;
    }


    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(int a, int b, int c, double d) {
        return a + b + c + d;
    }
}

