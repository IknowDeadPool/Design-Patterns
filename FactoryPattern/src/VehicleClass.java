abstract class Vehicle{
    public abstract void printVehicle();
}

class TwoWheeler extends Vehicle{
    public void printVehicle(){
        System.out.println("This is a two wheeler");
    }
}

class FourWheeler extends Vehicle{
    public void printVehicle(){
        System.out.println("This is a four wheeler");
    }
}

interface VehicleFactory{
     Vehicle createVehicle();
}

class TwoWheelerFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new TwoWheeler();
    }
}

class FourWheelerFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new FourWheeler();
    }
}

class VehicleClient{
    private Vehicle vehicle;
    public VehicleClient(VehicleFactory factory){
        vehicle = factory.createVehicle();
    }
    public void  getVehicle(){
        vehicle.printVehicle();
    }
}

public class VehicleClass {
    public static void main(String args[]){
        VehicleFactory twoWheelerFactory = new TwoWheelerFactory();
        VehicleClient twoWheelerClient = new VehicleClient(twoWheelerFactory);
        twoWheelerClient.getVehicle();
    }
}
