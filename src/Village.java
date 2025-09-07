import java.util.ArrayList;
import java.util.List;

public class Village implements VillageComponent {
    private String name;
    private List<VillageComponent> components;

    public Village(String name) {
        this.name = name;
        components = new ArrayList<>();
    }

    public void add(VillageComponent component) {
        components.add(component);
    }

    public void remove(VillageComponent component) {
        components.remove(component);
    }

    @Override
    public void show(String indent) {
        System.out.println("===================================");
        System.out.println(indent + "Village: " + name);
        System.out.println("===================================");
        for (VillageComponent component : components) {
            component.show(indent + "  ");
        }
        System.out.println("===================================\n");
    }
}
