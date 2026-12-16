public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;
    public PetriDish(String label, int capacity){
        if(label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }
        if(capacity > 100 || capacity < 1) {
            capacity = 10;
        }
        this.slots = new Microbe[capacity];
        this.count = 0;
        this.tickNumber = 0;
    }
    public String getLabel() {return label;}
    public int getCount() {return count;}
    public int getTickNumber() {return tickNumber;}
    public int getCapacity() {return slots.length;}
    public boolean add(Microbe m) {
        if(m == null || count == slots.length) {
            return false;
        } else {
            slots[count] = m;
            count++;
            return true;
        }
    }
    public Microbe get (int index) {
        if(index >= 0 && index < count) {
            return slots[index];
        } else {
            return null;
        }
    }
    public void feedAll(int portion){
        for(int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }
    public int tick() {
        tickNumber++;
        int before = count;
        for(int i = 0; i < before; i++) {
            slots[i].live();
        }
        int added = 0;
        for(int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if(daughter != null && add(daughter)) {
                added++;
            }
        }
        return added;
    }
    public int countAlive() {
        int alive = 0;
        for(int i = 0; i < count; i++) {
            if(slots[i].isAlive()){
                alive++;
            }
        }
        return alive;
    }
    public Microbe strongest() {
        Microbe strong = null;
        for(int i = 0; i < count; i++) {
            if(slots[i].isAlive()) {
                if(strong == null) {
                    strong = slots[i];
                } else if(slots[i].getEnergy() > strong.getEnergy()) {
                    strong = slots[i];
                }
            }
        }
        return strong;
    }
    public double averageEnergy() {
        double ener = 0.0;
        int aliveCount = 0;
        for(int i = 0; i< count; i++){
            if(slots[i].isAlive()) {
                ener = ener + slots[i].getEnergy();
                aliveCount++;
            }
        }
        if(aliveCount == 0) {
            return 0.0;
        }
        ener = ener / aliveCount;
        return ener;
    }
    public int removeDead() {
        int rem = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[rem] = slots[i];
                rem++;
            }
        }
        int oldCount = count;
        for(int j = rem; j < count; j++) {
            slots[j] = null;
        }
        count = rem;
        return oldCount - rem;
    }
    public void printReport() {
        System.out.println(label + " | tick=" + tickNumber + " | alive=" + countAlive() + " | count=" + count + " | capacity=" + slots.length);
        for(int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }

    }
    public String toString() {
        String avgFor = String.format(java.util.Locale.US, "%.1f", averageEnergy());
        return label + " | " + count + " / " + slots.length + " | alive=" + countAlive() + " | avgEnergy=" + avgFor;
    }
}
