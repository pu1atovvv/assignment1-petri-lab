public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Microbe m = new Microbe("Bob", "E.coli", 60, 1.0);
        check("normal: constructor keeps valid values",
                m.getName().equals("Bob") && m.getSpecies().equals("E.coli")
                && m.getEnergy() == 60 && m.getSize() == 1.0
                && m.getGeneration() == 1 && m.isAlive());

        check("normal: eat adds food", m.eat(10) && m.getEnergy() == 70);

        check("normal: metabolism 1.5 -> 5", new Microbe("a", "b", 50, 1.5).metabolism() == 5);

        Microbe parent = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = parent.divide();
        check("normal: divide 90 -> 45 and 45, name Bob-g2, gen 2",
                parent.getEnergy() == 45 && d != null && d.getEnergy() == 45
                && d.getName().equals("Bob-g2") && d.getGeneration() == 2
                && d.getSpecies().equals("E.coli"));

        PetriDish dish = new PetriDish("A", 5);
        dish.add(new Microbe("x", "s", 10, 1.0));
        dish.add(new Microbe("y", "s", 90, 1.0));
        check("normal: tick adds one daughter", dish.tick() == 1 && dish.getCount() == 3
                && dish.getTickNumber() == 1);

        Microbe full = new Microbe("f", "s", 95, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("boundary: energy is capped at 100 (no overflow)", full.getEnergy() == 100);

        Microbe zero = new Microbe("z", "s", 0, 1.0);
        check("boundary: energy 0 is valid and still alive", zero.getEnergy() == 0 && zero.isAlive());
        zero.live();
        check("boundary: energy 0 dies after live()", zero.getEnergy() == 0 && !zero.isAlive());

        check("boundary: size 0.5 and 10.0 accepted",
                new Microbe("a", "b", 50, 0.5).getSize() == 0.5
                && new Microbe("a", "b", 50, 10.0).getSize() == 10.0);

        check("boundary: energy 80 can divide, 79 cannot",
                new Microbe("a", "b", 80, 1.0).canDivide()
                && !new Microbe("a", "b", 79, 1.0).canDivide());

        Microbe odd = new Microbe("o", "s", 81, 1.0);
        Microbe oddD = odd.divide();
        check("boundary: divide 81 -> 40 and 40", odd.getEnergy() == 40 && oddD.getEnergy() == 40);

        PetriDish one = new PetriDish("one", 1);
        check("boundary: full dish rejects add",
                one.add(new Microbe("a", "b")) && !one.add(new Microbe("c", "d"))
                && one.getCount() == 1);

        Microbe bad = new Microbe("  ", null, 500, -3);
        check("invalid: constructor replaces bad values",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        Microbe s = new Microbe("Sam", "E.coli");
        check("invalid: setName(null) and setName(\"  \") rejected",
                !s.setName(null) && !s.setName("  ") && s.getName().equals("Sam"));

        check("invalid: setSize(NaN) and setSize(11) rejected",
                !s.setSize(Double.NaN) && !s.setSize(11) && s.getSize() == 1.0);

        check("invalid: eat(0) and eat(-5) rejected",
                !s.eat(0) && !s.eat(-5) && s.getEnergy() == 50);

        PetriDish badDish = new PetriDish(null, 0);
        check("invalid: dish label null -> dish, capacity 0 -> 10",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);

        check("invalid: add(null) and get out of range",
                !badDish.add(null) && badDish.get(-1) == null && badDish.get(0) == null);

        PetriDish r = new PetriDish("R", 5);
        r.add(new Microbe("a", "s", 1, 1.0));
        r.add(new Microbe("b", "s", 50, 1.0));
        r.add(new Microbe("c", "s", 2, 1.0));
        r.add(new Microbe("d", "s", 70, 1.0));
        r.tick();
        int removed = r.removeDead();
        check("removeDead: removes 2, keeps order, no gaps",
                removed == 2 && r.getCount() == 2
                && r.get(0).getName().equals("b") && r.get(1).getName().equals("d")
                && r.get(2) == null);

        check("strongest and averageEnergy", r.strongest().getName().equals("d")
                && Math.abs(r.averageEnergy() - 57.0) < 0.001);

        PetriDish empty = new PetriDish("E", 3);
        check("empty dish: strongest null, average 0.0",
                empty.strongest() == null && empty.averageEnergy() == 0.0);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
