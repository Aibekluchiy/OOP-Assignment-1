public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("locker number must be positive");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (!isFree()) {
            throw new IllegalArgumentException("locker is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("bag does not fit in this locker");
        }
        owner = student;
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker is empty");
        }
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return 0;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}
