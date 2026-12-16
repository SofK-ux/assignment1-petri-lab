public class Main {
    public static void main(String[] args){
        PetriDish dish = new PetriDish("MY DISH", 10);
        dish.add(new Microbe("Sofiya", "Human", 50, 3));
        dish.add(new Microbe("Microbic", "Micro", 67, 2.5));
        dish.add(new Microbe("Meme", "Amoeba", 20, 1));
        dish.add(new Microbe("HZ", "Micro", 10, 0.5));
        dish.add(new Microbe("Pepe", "Amoeba", 25, 6));
        Microbe invalid = new Microbe("", "Human", 500, -3);
        System.out.println("Invalid input: " + invalid);
        dish.add(invalid);
        for (int t = 1; t <= 8; t++){
            if (t == 4){
                System.out.println("=== Feeding everyone (tick 4)");
                dish.feedAll(25);
            }
            int born = dish.tick();
            System.out.println("Tick " + t + " completed. New daughters born: " + born + ". Alive: " + dish.countAlive());
            dish.printReport();
            System.out.println();
        }
        int removed = dish.removeDead();
        System.out.println("Removed dead microbes: " + removed);
        dish.printReport();
        System.out.println("\n*** FINAL SUMMARY ***");
        System.out.println("Dish summary: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}