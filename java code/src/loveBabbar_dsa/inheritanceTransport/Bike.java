package loveBabbar_dsa.inheritanceTransport;

public class Bike extends vehicle{

    public String handleBarStyle;

    public String suspensionType;


    Bike(String name, String model, int noOfTyers , String handleBarStyle , String suspensionType){
        super(name, model, noOfTyers);
        this.handleBarStyle = handleBarStyle;
        this.suspensionType = suspensionType;

    }

     public void wheelie(){
        System.out.println("MotorCycle is doing Whellieeeeee! "+name);
     }

}
