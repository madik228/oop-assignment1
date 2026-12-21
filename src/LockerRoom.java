public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the number of lockers must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public Locker addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("the locker room is full");
        }
        Locker locker = new Locker(count + 1, size);
        lockers[count] = locker;
        count++;
        return locker;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("no student given");
        }
        if (findByName(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.fits(student)) {
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }

    public Locker where(String name) {
        Locker locker = findByName(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    private Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return lockers.length;
    }

    public int getOccupiedCount() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }

    public int getFreeVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    public int getOccupiedVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    public int getBagVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getOwner().getBagSize();
            }
        }
        return result;
    }

    public int getEmptyVolume() {
        return getOccupiedVolume() - getBagVolume();
    }

    public String getStatus() {
        String result = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                result += "\n";
            }
            result += lockers[i].getStatusLine();
        }
        return result;
    }

    public String getReport() {
        String result = "";
        for (int i = 0; i < count; i++) {
            result += lockers[i].getReportLine() + "\n";
        }
        result += "Occupied lockers: " + getOccupiedCount() + " of " + count + "\n";
        result += "Free volume: " + getFreeVolume() + " l\n";
        result += "Occupied volume: " + getOccupiedVolume() + " l (bags " + getBagVolume()
                + " l, empty " + getEmptyVolume() + " l)";
        return result;
    }
}
