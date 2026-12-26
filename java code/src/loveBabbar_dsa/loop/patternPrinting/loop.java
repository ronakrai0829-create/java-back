package loveBabbar_dsa.loop.patternPrinting;

public class loop {
    static void main() {

        //nested loop
        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {
                System.out.println(" i="+i+" j="+j);
            }

        }

        //break
        for (int i = 1; i<=10 ; i++){
            if (i==5){
                break;
            }
            System.out.println(i);
        }

        //continue
        for (int i = 1; i<=10 ; i++){
            if (i==5){
                continue;
            }
            System.out.println(i);
        }

        //while loop
        int k = 3 ;
        while(k<=6){
            System.out.println(k);
            k++;
        }

        // do-while loop
        int z=3;
        do {
            System.out.println(z);
            z++;
        }while(z<=4);




    }

}

