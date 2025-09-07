public class House implements VillageComponent {
    private String houseType;

    public House(String houseType) {
        this.houseType = houseType;
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "House: " + houseType);
        System.out.println(indent + "[This is a " + houseType + " house]");
    }
}
