import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Dice> dices = new ArrayList<>();
        Coin myCoin = new Coin(0.50);
        dices.add(new D6());
        dices.add(new D20());
        dices.add(myCoin);
        for (int i = 0; i < 10; i++) {
            dices.add(new TrickD6());
        }
        for (Dice dice : dices) {
            System.out.println(dice.roll());
        }

    }
}