package loveBabbar_dsa.inheritanceTransport;

public class Car extends vehicle{

    public int noOfDoors;

    public String transmission;

    Car(String name , String model, int noOfTyers , int noOfDoors, String transmission){
        super(name , model , noOfTyers);
        this.noOfDoors = noOfDoors;
        this.transmission = transmission ;

    }
         public void startAC(){
        System.out.println("Ac started of " + name);
    }
}
