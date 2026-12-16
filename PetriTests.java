public class PetriTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else { failed++; System.out.println("FAIL  " + name); }
    }
    public static void main(String[] args) {
        Microbe m = new Microbe("microbe1", "Streptococcus", 90, 2.0);
        check("normal: name stored", m.getName().equals("microbe1"));
        check("normal: species stored", m.getSpecies().equals("Streptococcus"));
        check("normal: energy stored", m.getEnergy() == 90);
        Microbe mic = new Microbe("Jack", "Bacillus", 100, 0.5);
        check("boundary: energy 100 accepted", mic.getEnergy() == 100);
        check("boundary: size 0.5 accepted", mic.getSize() == 0.5);
        Microbe mic1 =new Microbe("microbe4", "Bacillus", 100, 10.0);
        check("boundary: energy 100 accepted", mic1.getEnergy() == 100);
        check("boundary: size 10.0 accepted", mic1.getSize() == 10.0 );
        Microbe invalid = new Microbe("", "E.coli", 500, -3 );
        check("invalid: empty name replaced",invalid.getName().equals("microbe"));
        check("invalid: energy 500 becomes 50", invalid.getEnergy() == 50);
        check("invalid: size -3 becomes 1.0", invalid.getSize() == 1.0);
        System.out.println("passed:" + passed + ", failed :" + failed);

    }
}
