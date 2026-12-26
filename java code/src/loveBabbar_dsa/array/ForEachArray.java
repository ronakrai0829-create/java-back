package loveBabbar_dsa.array;

public class ForEachArray {
    static void main() {
        int array[] ={10,20,30,40,50};

        int n = array.length;
//        for(int index=0 ; index<=n-1  ; index++){
//            System.out.println(array[index]);
//        }

       // for each loop
        for ( int val : array){
            System.out.println(val);
        }
    }

}

// n= size of array