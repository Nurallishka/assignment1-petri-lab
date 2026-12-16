/** Fixed-capacity array of microbes advanced in discrete ticks. */
public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = label == null || label.isBlank() ? "dish" : label;
        int actualCapacity = capacity >= 1 && capacity <= 100 ? capacity : 10;
        this.slots = new Microbe[actualCapacity];
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe microbe) {
        if (microbe == null || count == slots.length) return false;
        slots[count++] = microbe;
        return true;
    }

    public Microbe get(int index) { return index >= 0 && index < count ? slots[index] : null; }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) slots[i].eat(portion);
    }

    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) slots[i].live();
        int daughtersAdded = 0;
        for (int i = 0; i < before; i++) {
            if (slots[i].canDivide()) {
                Microbe daughter = slots[i].divide();
                if (daughter != null && count < slots.length) {
                    slots[count++] = daughter;
                    daughtersAdded++;
                }
            }
        }
        return daughtersAdded;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) if (slots[i].isAlive()) aliveCount++;
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive() && (best == null || slots[i].getEnergy() > best.getEnergy())) best = slots[i];
        }
        return best;
    }

    public double averageEnergy() {
        int total = 0, aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) { total += slots[i].getEnergy(); aliveCount++; }
        }
        return aliveCount == 0 ? 0.0 : (double) total / aliveCount;
    }

    public int removeDead() {
        int write = 0, removed = 0;
        for (int read = 0; read < count; read++) {
            if (slots[read].isAlive()) slots[write++] = slots[read];
            else removed++;
        }
        for (int i = write; i < count; i++) slots[i] = null;
        count = write;
        return removed;
    }

    public void printReport() {
        System.out.printf("%s | tick %d | alive %d | count %d/%d%n", label, tickNumber, countAlive(), count, slots.length);
        for (int i = 0; i < count; i++) System.out.println("  " + slots[i]);
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, average energy %.1f", label, count, slots.length, countAlive(), averageEnergy());
    }
}
