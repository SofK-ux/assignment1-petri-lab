public class PetriTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }
    public static void main(String[] args){
        //normal
        Microbe m1 = new Microbe("A", "a", 60, 2.0);
        check("valid microbe stores fields",
                m1.getName().equals("A") && m1.getEnergy() == 60 && m1.isAlive());
        m1.eat(15);
        check("eat increases energy", m1.getEnergy() == 75);
        m1.live();
        check("live subtracts ceil(size * 3)", m1.getEnergy() == 69 && m1.isAlive());
        //boundary
        Microbe m2 = new Microbe("B", "b", 0, 0.5);
        check("energy=0 and size=0.5 accepted as alive",
                m2.getEnergy() == 0 && m2.getSize() == 0.5 && m2.isAlive());
        m2.live();
        check("live on energy=0 kills microbe", m2.getEnergy() == 0 && !m2.isAlive());
        Microbe a = new Microbe("C", "c", 80, 1.0);
        Microbe daughter = a.divide();
        check("divide at exact energy=80",
                daughter != null && a.getEnergy() == 40 && daughter.getEnergy() == 40 && daughter.getGeneration() == 2 && daughter.getName().equals("C-g2"));
        Microbe m4 = new Microbe("D", "d", 90, 1.0);
        m4.eat(Integer.MAX_VALUE);
        check("energy is capped at 100", m4.getEnergy() == 100);
        //invalid
        Microbe m5 = new Microbe("   ", null, -50, Double.NaN);
        check("invalid microbe inputs fall back to defaults",
                m5.getName().equals("microbe") && m5.getSpecies().equals("unknown") && m5.getEnergy() == 50 && m5.getSize() == 1.0);
        check("dead microbe cannot eat or divide",
                !m2.eat(20) && m2.divide() == null);
        PetriDish dish1 = new PetriDish("", 0);
        check("invalid dish inputs fall back to defaults",
                dish1.getLabel().equals("dish") && dish1.getCapacity() == 10);
        PetriDish dish2 = new PetriDish("Small", 1);
        Microbe m6 = new Microbe("F", "f", 90, 1.0);
        dish2.add(m6);
        check("add returns false when dish is full",
                !dish2.add(new Microbe("G", "f")));
        int born = dish2.tick();
        check("full dish loses daughter while parent halves energy",
                born == 0 && m6.getEnergy() == 43 && dish2.getCount() == 1);
        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }

}
