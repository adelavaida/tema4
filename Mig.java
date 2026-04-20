public class Mig extends AvionDeLupta {
    public Mig(String planeID, int totalEnginePower) {
    super(planeID, totalEnginePower);
}
@Override 
public void launchMissiles() {
    System.out.println(planeID +" - Initiating missile launch procedure - Acquiring target - Launching missile - Breaking away - Missile launch complete.");
}
public void highSpeedGeometry() {
    System.out.println(planeID +" - High speed geometry selected");
}
public void normalGeometry() {
    System.out.println(planeID +" - Normal geometry selected");
}
}