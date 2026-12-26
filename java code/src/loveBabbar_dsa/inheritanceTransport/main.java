package loveBabbar_dsa.inheritanceTransport;

public class main {
    static void main() {
        Car c= new Car("maruti","800",4,4,"Auto");
        c.startAC();
        c.startEngine();
        c.stopEngine();

        Bike b = new Bike("Honda","125    ",2,"cool","Spring");
        b.wheelie();
        b.startEngine();
        b.stopEngine();
    }
}
