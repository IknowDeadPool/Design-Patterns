public class StructuresLoading implements Observer{
    Object layerName;
    @Override
    public void changeLayer(Object layerName) {
        this.layerName = layerName;
        display();
    }
    public void display(){
        System.out.println("Layer changed to : "  + layerName + " Loading " + layerName + " Structures..");
    }
}
