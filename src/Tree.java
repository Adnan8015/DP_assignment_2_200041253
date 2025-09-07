public class Tree implements VillageComponent {
    private String treeType;

    public Tree(String treeType) {
        this.treeType = treeType;
    }

    @Override
    public void show(String indent) {
        System.out.println(indent + "Tree: " + treeType);
        System.out.println(indent + "[This is a " + treeType + " tree]");
    }
}
