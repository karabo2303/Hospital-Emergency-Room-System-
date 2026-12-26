/** A patient and whether they are an emergency case. */
public class Patient {
    private final String name;
    private final boolean emergency;

    public Patient(String name, boolean emergency) {
        this.name = name;
        this.emergency = emergency;
    }

    public String getName() { return name; }
    public boolean isEmergency() { return emergency; }

    @Override
    public String toString() {
        return emergency ? name + " (E)" : name;
    }
}