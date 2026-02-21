public class HotspotLoading implements Observer{
    Object layerName;
    @Override
    public void changeLayer(Object layerName) {
        this.layerName = layerName;
        display();
    }
    public void display(){
        System.out.println("Layer changed to : " + layerName + " Loading " + layerName + " Hot Spots..");
    }
}
