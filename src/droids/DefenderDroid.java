package droids;

public class DefenderDroid extends Droid {
    public DefenderDroid(String name) {
        super(name, 150, 20);
    }

    @Override
    public void takeDamage(int dmg) {
        dmg *= 0.8; // має броню
        super.takeDamage(dmg);
    }
}
