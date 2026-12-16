public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;
    public Microbe(String name, String species, int energy, double size) {
        if(name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }
        if(species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }
        if(energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }
        if(size >= 0.5 && size <= 10.0) {
            this.size = size;
        } else {
            this.size = 1.0;
        }
        this.generation = 1;
        this.alive = true;
    }
    public Microbe(String name, String species) {
        this(name, species, 50,1.0 );
    }
    public String getName(){
        return name;
    }
    public String getSpecies(){
        return species;
    }
    public int getEnergy(){
        return energy;
    }
    public double getSize(){
        return size;
    }
    public int getGeneration(){
        return generation;
    }
    public boolean isAlive(){
        return alive;
    }
    public boolean setName(String name) {
        if(name == null || name.isBlank()) {
            return false;
        } else {
            this.name = name;
            return true;
        }
    }
    public boolean setSize(double size) {
        if(size >= 0.5 && size <= 10.0){
            this.size = size;
            return true;
        } else {
            return false;
        }
    }
    public boolean eat(int food) {
            if(this.alive == false || food<=0){
                return false;
            } else {
                if (food > 100 - energy) {
                    this.energy = 100;
                } else {
                    this.energy += food;
                }
                return true;
            }
    }
    public int metabolism(){
        if(this.alive == false){
            return 0;
        } else {
            int cost = (int) Math.ceil(size * 3);
            if (energy<= cost) {
                int spent = energy;
                this.energy = 0;
                this.alive = false;
                return spent;
            } else {
                this.energy -= cost;
                return cost;
            }
        }
    }
    public void live(){
        if(this.alive == false){
            return;
        } energy -= metabolism();
        if (this.energy <= 0) {
            this.energy = 0;
            this.alive = false;
        }
    }
    public boolean canDivide(){
        if(this.alive == false || this.energy < 80){
            return false;
        } else {
            return true;
        }
    }
    public Microbe divide(){
        if(!canDivide()){
            return null;
        } else {
            this.energy = this.energy / 2;
            String daughterName = this.name + "-g" + (this.generation +1);
            Microbe daughter = new Microbe(daughterName, this.species, this.energy, this.size);
            daughter.generation = this.generation + 1;
            return daughter;
        }
    }
    public String toString(){
        String status = alive ? "alive" : "dead";
        return name + "," + species + ", " + generation + ", " + energy + ", " + size + ", " + status;
        }
}





