public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 20);
        dish.add(new Microbe("Asilbek", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));
        dish.add(new Microbe("Big", "Yeast", 60, 3.0));
        dish.add(new Microbe("Spore", "B.subtilis", 50, 1.5));
        dish.add(new Microbe("Lazy", "Yeast"));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 10; t++) {
            if (t <= 4) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Divisions: " + born + ", removed dead: " + removed);
            System.out.println();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
