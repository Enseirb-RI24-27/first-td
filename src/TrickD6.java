import java.util.Random;

public class TrickD6 extends D6 {
    public TrickD6() {
        super();
    }

    @Override
    public int roll() {
        return this.getNbSides() - new Random().nextInt(2);
    }
}
