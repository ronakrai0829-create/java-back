package loveBabbar_dsa.inheritanceTransport;

public class vehicle {

    public String name;

    public String model;

    public int noOfTyers;


    vehicle(String name, String model, int noOfTyers) {
        this.name = name;
        this.model = model;
        this.noOfTyers = noOfTyers;
    }

    public void startEngine(){
        System.out.printf("Engine is started of %s : %s \n" ,name,model);
     }

     public void stopEngine(){
         System.out.printf("Engine is stoped of %s : %s \n" ,name,model);
     }
}
