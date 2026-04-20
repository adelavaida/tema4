public class AvionDeCalatori extends Avioane {
public AvionDeCalatori(String planeID, int totalEnginePower) {
    super(planeID, totalEnginePower);

}
@Override
 public String getPlaneID() {
        return planeID;
    }
    
    public int getTotalEnginePower() {
        return totalEnginePower;
    }
   
    public void takeOff() {
        System.out.println("PlaneID Value - Initiating takeoff procedure - Starting engines - Accelerating down  the runway - Taking off - Retracting gear - Takeoff complete.");
    
    }
    public void land() {
            System.out.println("PlaneID Value - Flying.");
    }
    public void fly() {
        System.out.println("PlaneID Value - Initiating landing procedure - Enabling airbrakes - Lowering gear - Contacting runway - Decelerating - Stopping engines - Landing complete.");
    }   
}