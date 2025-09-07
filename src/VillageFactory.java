public class VillageFactory {
    public static Village createVillage(int choice) {
        Village village = null;
        if (choice == 1) {
            village = new Village("Village 1");
            village.add(new House("Brick"));
            village.add(new Tree("Mango"));
            village.add(new WaterSource("Swimming Pool"));
        } else if (choice == 2) {
            village = new Village("Village 2");
            village.add(new House("Mud"));
            village.add(new Tree("Banana"));
            village.add(new WaterSource("Pond"));
        }
        return village;
    }
}
