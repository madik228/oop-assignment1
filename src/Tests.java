public class Tests {
    private static int number = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        System.out.printf("%-3s| %-22s| %-48s| %-48s| %s%n", "#", "Input", "Expected", "Actual", "Result");
        System.out.println("-".repeat(135));

        check("", "put Aliya 15", "Aliya -> locker 2 (20 l)");
        check("", "put Aliya 20", "Aliya -> locker 2 (20 l)");
        check("", "put Bob 1", "Bob -> locker 1 (10 l)");
        check("", "put Dias 100", "Error: no free locker for Dias");
        check("put A 15; put B 15", "put C 15", "C -> locker 4 (30 l)");
        check("put A 15", "put B 15", "B -> locker 3 (20 l)");
        check("put A 15; take A", "put B 18", "B -> locker 2 (20 l)");
        check("put Aliya 15", "put Aliya 5", "Error: Aliya already has a locker");
        check("put A 5; put B 5; put C 5; put D 5; put E 5; put F 5", "put G 5", "Error: no free locker for G");
        check("put Dias 25", "where Dias", "Dias: locker 4");
        check("put Aliya 15", "take Aliya", "Aliya took the bag from locker 2");
        check("", "put Erlan 120", "Error: a bag must have 1-100 l");
        check("", "put Erlan 0", "Error: a bag must have 1-100 l");
        check("", "put Erlan abc", "Error: a bag size must be a number");
        check("", "put Erlan", "Error: use put <name> <size>");
        check("", "take Bob", "Error: Bob has no locker");
        check("put Aliya 15; take Aliya", "take Aliya", "Error: Aliya has no locker");
        check("", "where Bob", "Error: Bob has no locker");
        check("", "dance", "Error: unknown command dance");
        checkSetup("3", "10 0 30", "Error: a locker size must be 1-100");
        checkSetup("3", "10 20", "Error: expected 3 locker sizes");
        checkSetup("0", "", "Error: the number of lockers must be positive");
        checkSetup("abc", "10", "Error: the number of lockers must be a number");
        checkLastLine("put A 15; put B 25; put C 18", "report", "Occupied volume: 70 l (bags 58 l, empty 12 l)");
        checkLastLine("put S1 15; put S2 20; put S3 5; put S4 40; put S5 45; put S6 50;"
                + " take S2; take S5; put S7 40; put S8 15", "report",
                "Occupied volume: 180 l (bags 115 l, empty 65 l)");
        checkLastLine("put S1 15; put S2 35; put S3 15; put S4 30; put S5 15; put S6 15;"
                + " take S2; take S5; put S7 40; put S8 15", "report",
                "Occupied volume: 200 l (bags 115 l, empty 85 l)");

        System.out.println("-".repeat(135));
        System.out.println("Passed: " + passed + " of " + number);
    }

    private static LockerRoom task1Room() {
        return Main.createRoom("6", "10 20 20 30 50 80");
    }

    private static String run(String before, String input) {
        try {
            LockerRoom room = task1Room();
            if (!before.isEmpty()) {
                for (String command : before.split(";")) {
                    Main.execute(room, command.trim());
                }
            }
            return Main.execute(room, input);
        } catch (RuntimeException e) {
            return "The program crashed: " + e;
        }
    }

    private static void check(String before, String input, String expected) {
        show(before, input, expected, run(before, input));
    }

    private static void checkLastLine(String before, String input, String expected) {
        String[] lines = run(before, input).split("\n");
        show(before, input, expected, lines[lines.length - 1]);
    }

    private static void checkSetup(String countLine, String sizesLine, String expected) {
        String actual;
        try {
            Main.createRoom(countLine, sizesLine);
            actual = "no error";
        } catch (IllegalArgumentException | IllegalStateException e) {
            actual = "Error: " + e.getMessage();
        } catch (RuntimeException e) {
            actual = "The program crashed: " + e;
        }
        show("", countLine + " / " + sizesLine, expected, actual);
    }

    private static void show(String before, String input, String expected, String actual) {
        number++;
        boolean ok = expected.equals(actual);
        if (ok) {
            passed++;
        }
        System.out.printf("%-3d| %-22s| %-48s| %-48s| %s%n", number, input, expected, actual, ok ? "PASS" : "FAIL");
        if (!before.isEmpty()) {
            System.out.println("   |   after: " + before);
        }
    }
}
