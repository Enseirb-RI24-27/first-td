import java.util.Random;

public abstract class Dice {
    private int nbSides;

    protected Dice(int nbSides) {
        this.nbSides = Math.max(2, nbSides);
    }

    public final int roll() {
        return this.rollExtended(new Random().nextInt(this.nbSides) + 1);
    }

    protected abstract int rollExtended(int rollValue);

    @Override
    public boolean equals(final Object object) {
        if (object == null || this.getClass() != object.getClass()) return false;
        final Dice dice = (Dice) object;
        return this.getNbSides() == dice.getNbSides();
    }

    public int getNbSides() {
        return this.nbSides;
    }

    @Override
    public String toString() {
        return this.nbSides + "";
    }
}
