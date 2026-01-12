public class Coin extends Dice {
    private double value;

    public Coin(double value) {
        super(2);
        this.value = value;
    }

    public double getValue() {
        return this.value;
    }

    @Override
    protected int rollExtended(final int rollValue) {
        return rollValue;
    }
}
