package human;

public abstract class Organ {
    private String name;

    public Organ(final String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public boolean is(String organName) {
        return this.name.equals(organName);
    }

    @Override
    public String toString() {
        return this.name;
    }
}
