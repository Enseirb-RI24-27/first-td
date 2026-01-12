public class D6 extends Dice {
    public D6() {
        super(6);
    }
    @Override
    protected int rollExtended(final int rollValue) {
        return rollValue;
    }
}
