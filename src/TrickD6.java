import java.util.Random;

public class TrickD6 extends D6 {
    public TrickD6() {
        super();
    }

    @Override
    protected int rollExtended(final int rollValue) {
        return this.getNbSides() - (rollValue % 2);
    }
}
