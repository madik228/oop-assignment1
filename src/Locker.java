public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be positive");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean fits(Student student) {
        return student.getBagSize() <= size;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("no student given");
        }
        if (!isFree()) {
            throw new IllegalStateException("locker " + number + " is not free");
        }
        if (!fits(student)) {
            throw new IllegalArgumentException("the bag does not fit into locker " + number);
        }
        owner = student;
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("locker " + number + " is already free");
        }
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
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

    public String getStatusLine() {
        String line = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return line + "free";
        }
        return line + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    public String getReportLine() {
        if (isFree()) {
            return getStatusLine();
        }
        return getStatusLine() + ", empty " + getEmptySpace() + " l";
    }
}
