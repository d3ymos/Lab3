package droids;

public class DefenderDroid extends Droid {
    private final double armorMultiplier = 0.8; // takes 80% damage

    public DefenderDroid(String name) {
        super(name, 150, 20, 60, 60);
    }

    @Override
    public void takeDamage(int d) {
        int reduced = (int)Math.ceil(d * armorMultiplier);
        super.takeDamage(reduced);
    }
}