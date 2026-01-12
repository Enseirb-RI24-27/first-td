package human;

import java.util.ArrayList;
import java.util.List;

public class Human {
    private String name;
    private List<ClothingItem> clothes;
    private List<Organ> organs;

    public Human(final String name) {
        this.name = name;
        this.clothes = new ArrayList<>();
        this.organs = new ArrayList<>();
        this.organs.add(new Heart());
        this.organs.add(new Stomach());

    }

    public void wear(final ClothingItem clothingItem) {
        this.clothes.add(clothingItem);
    }

    public void transplant(final Organ organ) {
        this.organs.add(organ);
    }


    public Organ harvest(String organName) {
        for (Organ organ : this.organs) {
            if (organ.is(organName)) {
                this.organs.remove(organ);
                return organ;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Human: " + '\'' + getName() + '\'' +
                ", clothes=" + clothes +
                ", organs=" + organs +
                '}';
    }

    public String getName() {
        return this.name;
    }

    public void setName(final String name) {
        this.name = name;
    }
}
