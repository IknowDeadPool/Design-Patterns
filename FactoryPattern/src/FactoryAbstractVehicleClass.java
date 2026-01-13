
interface  VehicleAbstract{
    public  void printVehicle();

}

interface Engine{
    public void printEngine();
}

interface Tyre {
    public void printTyre();
}
class TwoWheelerTyre implements Tyre{
    public void printTyre(){
        System.out.println("This is a Two wheeler Tyre");
    }
}

class FourWheelerTyre implements Tyre{
    public void printTyre(){
        System.out.println("This is a Four wheeler Tyre");
    }
}

interface TyreFactory{
    public Tyre createTyre();
}

class TwoWheelerTyreFactory implements TyreFactory{
    public Tyre createTyre(){
        return new TwoWheelerTyre();
    }
}

class FourWheelerTyreFactory implements TyreFactory{
    public Tyre createTyre(){
        return new FourWheelerTyre();
    }
}



class TwoWheelerEngine implements Engine{
    public void printEngine(){
        System.out.println("This is a Two wheeler Engine");
    }
}
class FourWheelerEngine implements Engine{
    public void printEngine(){
        System.out.println("This is a Four wheeler Engine");
    }
}

class TwoWheelerAbstract implements VehicleAbstract{
    public void printVehicle(){
        System.out.println("This is a two wheeler");
    }

}

class FourWheelerAbstract implements VehicleAbstract{
    public void printVehicle(){
        System.out.println("This is a four wheeler");
    }
}

interface VehicleFactoryAbstract{
    VehicleAbstract createVehicle();
    Engine createEngine();

    Tyre createTyre();
}

class TwoWheelerFactoryAbstract implements VehicleFactoryAbstract{
    @Override
    public VehicleAbstract createVehicle() {
        return new TwoWheelerAbstract();
    }

    public Engine createEngine() {
        return new TwoWheelerEngine();
    }
    public Tyre createTyre(){
        return new TwoWheelerTyre();
    }
}

class FourWheelerFactoryAbstract implements VehicleFactoryAbstract{
    @Override
    public VehicleAbstract createVehicle() {
        return new FourWheelerAbstract();
    }
    public Engine createEngine() {
        return new FourWheelerEngine();
    }
    public Tyre createTyre(){
        return new FourWheelerTyre();
    }
}

class VehicleClientAbstract{
    final private VehicleAbstract vehicle;
    final private Engine engine;

    final private Tyre tyre;
    public VehicleClientAbstract(VehicleFactoryAbstract factory){
        vehicle = factory.createVehicle();
        engine = factory.createEngine();
        tyre = factory.createTyre();
    }
    public void  getVehicle(){
        vehicle.printVehicle();
    }
    public void  getEngine(){
        engine.printEngine();
    }
    public void getTyre(){
       tyre.printTyre();
    }
}




public class FactoryAbstractVehicleClass {
    public static void main(String args[]){
        VehicleFactoryAbstract twoWheelerFactory = new TwoWheelerFactoryAbstract();
        VehicleClientAbstract twoWheelerClient = new VehicleClientAbstract(twoWheelerFactory);
        twoWheelerClient.getVehicle();
        twoWheelerClient.getEngine();
        twoWheelerClient.getTyre();
    }
}
