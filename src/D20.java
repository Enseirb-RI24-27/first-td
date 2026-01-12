public class D20 extends Dice{
    public D20() {
        super(20);
    }
    @Override
    protected int rollExtended(final int rollValue) {
        return rollValue;
    }
}
