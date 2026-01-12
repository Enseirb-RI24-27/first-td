package human;

public abstract class ClothingItem {
    private String name;

    public ClothingItem(final String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
