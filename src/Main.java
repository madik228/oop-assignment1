import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;

        while (room == null && scanner.hasNextLine()) {
            String countLine = scanner.nextLine();
            if (countLine.isBlank()) {
                continue;
            }
            if (!scanner.hasNextLine()) {
                System.out.println("Error: the locker sizes are missing");
                return;
            }
            String sizesLine = scanner.nextLine();
            try {
                room = createRoom(countLine, sizesLine);
                System.out.println(room.getStatus());
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        if (room == null) {
            return;
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }
            System.out.println(execute(room, line));
        }
    }

    public static LockerRoom createRoom(String countLine, String sizesLine) {
        int capacity = parseNumber(countLine.trim(), "the number of lockers");
        LockerRoom room = new LockerRoom(capacity);
        String[] sizes = sizesLine.trim().split("\\s+");
        if (sizesLine.isBlank() || sizes.length != capacity) {
            throw new IllegalArgumentException("expected " + capacity + " locker sizes");
        }
        for (String size : sizes) {
            room.addLocker(parseNumber(size, "a locker size"));
        }
        return room;
    }

    public static String execute(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        String command = words[0];
        try {
            if (command.equals("put")) {
                if (words.length != 3) {
                    return "Error: use put <name> <size>";
                }
                Student student = new Student(words[1], parseNumber(words[2], "a bag size"));
                Locker locker = room.put(student);
                return student.getName() + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
            } else if (command.equals("take")) {
                if (words.length != 2) {
                    return "Error: use take <name>";
                }
                Locker locker = room.take(words[1]);
                return words[1] + " took the bag from locker " + locker.getNumber();
            } else if (command.equals("where")) {
                if (words.length != 2) {
                    return "Error: use where <name>";
                }
                Locker locker = room.where(words[1]);
                return words[1] + ": locker " + locker.getNumber();
            } else if (command.equals("status")) {
                return room.getStatus();
            } else if (command.equals("report")) {
                return room.getReport();
            } else {
                return "Error: unknown command " + command;
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    private static int parseNumber(String text, String what) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(what + " must be a number");
        }
    }
}
