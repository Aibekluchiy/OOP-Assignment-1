import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = new LockerRoom(100);

        int[] initialSizes = {10, 20, 20, 30, 50, 80};
        for (int size : initialSizes) {
            room.addLocker(size);
        }

        System.out.println("Locker Room System");
        System.out.println("Commands: put name size | take name | where name");
        System.out.println("           status | report | add size | task4 | exit");
        System.out.println();
        System.out.print(room.status());

        while (true) {
            System.out.print("> ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");

            try {
                switch (words[0].toLowerCase()) {
                    case "put":
                        if (words.length != 3) {
                            throw new IllegalArgumentException("usage: put name size");
                        }
                        int bagSize = Integer.parseInt(words[2]);
                        Student student = new Student(words[1], bagSize);
                        System.out.println(room.put(student));
                        break;

                    case "take":
                        if (words.length != 2) {
                            throw new IllegalArgumentException("usage: take name");
                        }
                        System.out.println(room.take(words[1]));
                        break;

                    case "where":
                        if (words.length != 2) {
                            throw new IllegalArgumentException("usage: where name");
                        }
                        System.out.println(room.where(words[1]));
                        break;

                    case "status":
                        if (words.length != 1) {
                            throw new IllegalArgumentException("usage: status");
                        }
                        System.out.print(room.status());
                        break;

                    case "report":
                        if (words.length != 1) {
                            throw new IllegalArgumentException("usage: report");
                        }
                        System.out.println(room.report());
                        break;

                    case "add":
                        if (words.length != 2) {
                            throw new IllegalArgumentException("usage: add size");
                        }
                        room.addLocker(Integer.parseInt(words[1]));
                        System.out.println("Locker added successfully");
                        break;

                    case "task4":
                        if (words.length != 1) {
                            throw new IllegalArgumentException("usage: task4");
                        }
                        System.out.println("Task 4: Own Day (barcode 261348)");
                        System.out.println(room.runOwnDay("261348"));
                        break;

                    case "exit":
                        if (words.length != 1) {
                            throw new IllegalArgumentException("usage: exit");
                        }
                        System.out.println("Program finished.");
                        scanner.close();
                        return;

                    default:
                        throw new IllegalArgumentException("unknown command: " + words[0]);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: size must be an integer");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
