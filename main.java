//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      PetriDish dish = new PetriDish("small", 8);
      dish.add(new Microbe("microbe1", "Streptococcus", 90,2.0));
      dish.add(new Microbe("microbe2", "Streptococcus", 35,1.0));
      dish.add(new Microbe("microbe3", "Staphylococcus aureus", 76,3.0));
      dish.add(new Microbe("Jack", "Bacillus", 100,6.0));
      dish.add(new Microbe("microbe4", "Bacillus", 5,1.0));
      Microbe invalid = new Microbe("", "E.coli", 500, -3 );
      System.out.println(invalid);
      for(int i = 1; i <= 8; i++) {
          if(i % 3 == 0) {
              dish.feedAll(20);
          }
          dish.tick();
          dish.printReport();
          dish.removeDead();
      }
      System.out.println("Dish: " + dish);
      System.out.println("Strongest: " + dish.strongest());
      System.out.println("Average energy: " + dish.averageEnergy());
    }
}
