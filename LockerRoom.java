public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        if (count >= lockers.length) {
            throw new IllegalArgumentException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public String put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (findLocker(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }

        Locker bestLocker = null;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                if (bestLocker == null
                        || locker.getSize() < bestLocker.getSize()
                        || (locker.getSize() == bestLocker.getSize()
                        && locker.getNumber() < bestLocker.getNumber())) {
                    bestLocker = locker;
                }
            }
        }

        if (bestLocker == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }

        bestLocker.put(student);
        return student.getName() + " -> locker " + bestLocker.getNumber()
                + " (" + bestLocker.getSize() + " l)";
    }

    public String take(String name) {
        validateName(name);
        Locker locker = findLocker(name.trim());

        if (locker == null) {
            throw new IllegalArgumentException(name.trim() + " has no locker");
        }

        Student student = locker.take();
        return student.getName() + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        validateName(name);
        Locker locker = findLocker(name.trim());

        if (locker == null) {
            throw new IllegalArgumentException(name.trim() + " has no locker");
        }

        return name.trim() + ": locker " + locker.getNumber();
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("student name cannot be empty");
        }
    }

    private Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()
                    && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public String status() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            result.append("Locker ").append(locker.getNumber())
                    .append(" (").append(locker.getSize()).append(" l): ");

            if (locker.isFree()) {
                result.append("free");
            } else {
                Student owner = locker.getOwner();
                result.append(owner.getName())
                        .append(", bag ").append(owner.getBagSize()).append(" l");
            }
            result.append("\n");
        }
        return result.toString();
    }

    public String report() {
        StringBuilder result = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            result.append("Locker ").append(locker.getNumber())
                    .append(" (").append(locker.getSize()).append(" l): ");

            if (locker.isFree()) {
                result.append("free\n");
                freeVolume += locker.getSize();
            } else {
                Student student = locker.getOwner();
                int bagSize = student.getBagSize();
                int emptySpace = locker.getEmptySpace();

                occupiedCount++;
                occupiedVolume += locker.getSize();
                bagsVolume += bagSize;
                emptyVolume += emptySpace;

                result.append(student.getName())
                        .append(", bag ").append(bagSize)
                        .append(" l, empty ").append(emptySpace).append(" l\n");
            }
        }

        result.append("Occupied lockers: ").append(occupiedCount)
                .append(" of ").append(count).append("\n");
        result.append("Free volume: ").append(freeVolume).append(" l\n");
        result.append("Occupied volume: ").append(occupiedVolume)
                .append(" l (bags ").append(bagsVolume)
                .append(" l, empty ").append(emptyVolume).append(" l)");
        return result.toString();
    }

    public String runOwnDay(String barcode) {
        if (barcode == null || !barcode.matches("[0-9]{6}")) {
            throw new IllegalArgumentException("barcode must contain exactly 6 digits");
        }

        LockerRoom dayRoom = new LockerRoom(6);
        int[] initialSizes = {10, 20, 20, 30, 50, 80};

        for (int size : initialSizes) {
            dayRoom.addLocker(size);
        }

        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            int bagSize = (digit + 1) * 5;
            dayRoom.put(new Student("S" + (i + 1), bagSize));
        }

        dayRoom.take("S2");
        dayRoom.take("S5");
        dayRoom.put(new Student("S7", 40));
        dayRoom.put(new Student("S8", 15));

        return dayRoom.report();
    }
}
