public class AvionDeLupta extends Avioane {
public AvionDeLupta(String planeID, int totalEnginePower) {
    super(planeID, totalEnginePower);
}
public void launchMissiles() {
    System.out.println(planeID +" - Initiating missile launch procedure - Acquiring target - Launching missile - Breaking away - Missile launch complete.");  
}
}