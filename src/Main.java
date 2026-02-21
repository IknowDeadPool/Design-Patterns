public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Observer modelLoading, hotspotLoading, structuresLoading;

        modelLoading = new ModelLoading();
        hotspotLoading = new HotspotLoading();
        structuresLoading = new StructuresLoading();

        ChangeLayer layer = new ChangeLayer();
        layer.addObserver(modelLoading);
        layer.addObserver(hotspotLoading);
        layer.addObserver(structuresLoading);

        layer.changeLayer("Layer 1");
        layer.changeLayer("Layer 2");
        layer.removeObserver(hotspotLoading);
        layer.changeLayer("Layer 3");
        layer.changeLayer("Layer 4");
        layer.removeObserver(structuresLoading);
        layer.changeLayer("Layer 5");
        layer.removeObserver(modelLoading);
    }
}