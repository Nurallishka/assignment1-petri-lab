public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Nurali's Petri Lab", 20);
        dish.add(new Microbe("Nurali", "Bacillus", 100, 2.0));
        dish.add(new Microbe("Ars", "E. coli", 90, 1.0));
        dish.add(new Microbe("Nurs", "E. coli", 84, 1.5));
        dish.add(new Microbe("Lina", "Yeast", 70, 2.0));
        dish.add(new Microbe("Alih", "Yeast", 65, 1.2));
        dish.add(new Microbe("Adil", "Bacillus", 50, 10.0));
        dish.add(new Microbe("Ers", "E. coli", 500, -3));

        for (int tick = 1; tick <= 8; tick++) {
            if (tick == 1 || tick == 4) dish.feedAll(18);
            dish.tick();
            System.out.println("After tick " + tick + (tick == 1 || tick == 4 ? " (fed)" : ""));
            dish.printReport();
            if (tick == 4) System.out.println("Dead microbes removed: " + dish.removeDead());
        }

        System.out.println("Final dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
