public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("LabDish-1", 12);

        Microbe invalidMicrobe = new Microbe("   ", "E.coli", 500, -3.0);
        System.out.println("Invalid microbe created: " + invalidMicrobe);
        dish.add(invalidMicrobe);

        Microbe m1 = new Microbe("Dilnaz", "E.coli", 60, 1.0);
        Microbe m2 = new Microbe("Micb-A", "E.coli", 55, 2.5);
        Microbe m3 = new Microbe("Micb-B", "Bacillus", 45, 3.0);
        Microbe m4 = new Microbe("Micb-C", "Bacillus", 35, 4.0);
        Microbe m5 = new Microbe("Micb-D", "E.coli", 25, 3.5);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);



        dish.feedAll(20);
        dish.tick();
        dish.printReport();


        dish.feedAll(15);
        dish.tick();
        dish.printReport();

        


        for (int t = 3; t <= 8; t++) {
            if (t == 5) {
                dish.removeDead();
            }
            dish.tick();
            dish.printReport();
        }

        dish.removeDead();
        System.out.println("--- Final Summary ---");
        System.out.println(dish);
        Microbe top = dish.strongest();
        System.out.println("Strongest: " + (top != null ? top : "none"));
        System.out.println("Average energy: " + dish.averageEnergy());
         System.out.println("Big microbe:" 
    }
}
