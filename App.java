public class App {
    public static void main(String[] args) throws Exception {
        Avioane plane1 = new Avioane("Plane1", 1000);
        AvionDeLupta plane2 = new AvionDeLupta("Plane2", 2000);
        Mig plane3 = new Mig("Plane3", 3000);
        TomCat plane4 = new TomCat("Plane4", 4000);
        
        plane1.takeOff();
        plane1.fly();
        plane1.land();
        
        plane2.takeOff();
        plane2.fly();
        plane2.launchMissiles();
        plane2.land();
        
        plane3.takeOff();
        plane3.fly();
        plane3.launchMissiles();
        plane3.highSpeedGeometry();
        plane3.normalGeometry();
        plane3.land();
        
        plane4.takeOff();
        plane4.fly();
        plane4.launchMissiles();
        plane4.refuel();
        plane4.land();
    }
}
