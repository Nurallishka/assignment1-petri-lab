public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Microbe defaults = new Microbe(" ", null, 101, -2);
        check("blank name defaults", defaults.getName().equals("microbe"));
        check("blank species defaults", defaults.getSpecies().equals("unknown"));
        check("invalid energy defaults", defaults.getEnergy() == 50);
        check("invalid size defaults", defaults.getSize() == 1.0);
        check("two-argument constructor defaults", new Microbe("A", "B").getEnergy() == 50);
        check("reject blank rename", !defaults.setName("  ") && defaults.getName().equals("microbe"));
        check("accept valid rename", defaults.setName("A") && defaults.getName().equals("A"));
        check("reject NaN size", !defaults.setSize(Double.NaN));
        check("reject out-of-range size", !defaults.setSize(10.1));
        check("accept boundary size", defaults.setSize(0.5) && defaults.getSize() == 0.5);
        Microbe eater = new Microbe("E", "B", 95, 1);
        boolean ate = eater.eat(20);
        check("energy capped at 100", ate && eater.getEnergy() == 100);
        check("reject nonpositive food", !eater.eat(0));
        check("metabolism rounds up", new Microbe("M", "B", 50, 1.5).metabolism() == 5);
        Microbe parent = new Microbe("Bob", "E. coli", 90, 1);
        Microbe daughter = parent.divide();
        check("division splits parent energy", daughter != null && parent.getEnergy() == 45);
        check("daughter inherits species and generation", daughter != null && daughter.getSpecies().equals("E. coli")
                && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));
        check("cannot divide below threshold", new Microbe("Low", "B", 79, 1).divide() == null);
        Microbe doomed = new Microbe("D", "B", 3, 1);
        doomed.live();
        check("live can cause death", !doomed.isAlive() && doomed.getEnergy() == 0);
        doomed.eat(50);
        check("dead microbe cannot eat", doomed.getEnergy() == 0);
        PetriDish dish = new PetriDish("  ", 0);
        check("dish defaults and capacity", dish.getLabel().equals("dish") && dish.getCapacity() == 10);
        check("null microbe rejected", !dish.add(null));
        dish.add(new Microbe("One", "A", 90, 1));
        check("valid get and invalid get", dish.get(0) != null && dish.get(-1) == null && dish.get(1) == null);
        dish.feedAll(5);
        check("feedAll increases energy", dish.get(0).getEnergy() == 95);
        check("tick advances and divides", dish.tick() == 1 && dish.getTickNumber() == 1 && dish.getCount() == 2);
        check("alive stats", dish.countAlive() == 2 && dish.strongest() != null && dish.averageEnergy() > 0);
        PetriDish empty = new PetriDish("empty", 1);
        check("empty average and strongest", empty.averageEnergy() == 0.0 && empty.strongest() == null);
        empty.add(new Microbe("X", "A"));
        check("dish capacity enforced", !empty.add(new Microbe("Y", "A")));
        PetriDish cleanup = new PetriDish("cleanup", 3);
        cleanup.add(new Microbe("dead", "A", 1, 10));
        cleanup.add(new Microbe("alive", "A"));
        cleanup.get(0).live();
        check("removeDead compacts array", cleanup.removeDead() == 1 && cleanup.getCount() == 1
                && cleanup.get(0).getName().equals("alive") && cleanup.get(1) == null);
        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
