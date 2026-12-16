public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Alpha", "E.coli", 80, 1.5);
        check("valid microbe constructor sets fields",
                m1.getName().equals("Alpha")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 80
                        && m1.getSize() == 1.5
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        check("eat increases energy normally",
                m1.eat(10) && m1.getEnergy() == 90);

        Microbe child = m1.divide();
        check("divide splits energy and creates daughter",
                child != null
                        && m1.getEnergy() == 45
                        && child.getEnergy() == 45
                        && child.getGeneration() == 2
                        && child.getName().equals("Alpha-g2"));


        Microbe edge = new Microbe("Edge", "Coccus", 0, 0.5);
        check("zero energy stays alive before first live()",
                edge.getEnergy() == 0 && edge.isAlive());

        edge.live();
        check("zero energy microbe dies on live()",
                !edge.isAlive() && edge.getEnergy() == 0);

        check("energy is capped at 100 on huge food",
                m1.eat(Integer.MAX_VALUE) && m1.getEnergy() == 100);


        Microbe bad = new Microbe("", "  ", -10, Double.NaN);
        check("invalid constructor values replaced with defaults",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);

        check("setName rejects blank and null",
                !bad.setName("   ") && !bad.setName(null) && bad.getName().equals("microbe"));

        check("setSize rejects NaN and out-of-range",
                !bad.setSize(Double.NaN) && !bad.setSize(0.4) && !bad.setSize(10.1));

        check("eat rejects negative or zero food",
                !bad.eat(0) && !bad.eat(-5) && bad.getEnergy() == 50);

        PetriDish dish = new PetriDish("TestDish", 2);
        check("dish rejects null and over-capacity add",
                !dish.add(null) && dish.add(bad) && dish.add(m1) && !dish.add(edge));

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}