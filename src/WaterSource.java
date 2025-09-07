public class WaterSource implements VillageComponent {
    private String waterType;

    public WaterSource(String waterType) {
        this.waterType = waterType;
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "Water Source: " + waterType);
        System.out.println(indent + "[This is a " + waterType + "]");
    }
}
