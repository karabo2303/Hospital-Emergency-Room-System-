/** Manages the ER: a queue of waiting patients and a stack of treatments. */
public class HospitalERSystem {
    private final QueueAsMyLinkedList<Patient> patientQueue = new QueueAsMyLinkedList<>();
    private final StackAsMyLinkedList<Patient> treatmentHistory = new StackAsMyLinkedList<>();

    public void admitPatient(String name, boolean isEmergency) {
        Patient patient = new Patient(name, isEmergency);
        if (isEmergency) {
            addEmergency(patient);
        } else {
            patientQueue.enqueue(patient); // normal cases join the back
        }
        System.out.println(name + " admitted. Emergency: " + isEmergency);
    }

    // Places an emergency behind earlier emergencies but ahead of normal patients
    private void addEmergency(Patient patient) {
        boolean placed = false;
        int waiting = patientQueue.size();
        // Rotate the whole queue once, slotting the new patient in on the way
        for (int i = 0; i < waiting; i++) {
            Patient next = patientQueue.dequeue();
            if (!placed && !next.isEmergency()) {
                patientQueue.enqueue(patient);
                placed = true;
            }
            patientQueue.enqueue(next);
        }
        if (!placed) patientQueue.enqueue(patient);
    }

    public void treatPatient() {
        if (patientQueue.isEmpty()) {
            System.out.println("No patients to treat!");
            return;
        }
        Patient patient = patientQueue.dequeue();
        treatmentHistory.push(patient); // remember it for undo
        System.out.println("Treated: " + patient);
    }

    public void undoTreatment() {
        if (treatmentHistory.isEmpty()) {
            System.out.println("No treatments to undo!");
            return;
        }
        Patient last = treatmentHistory.pop();
        patientQueue.addFront(last);
        System.out.println("Treatment undone for: " + last);
    }

    public void displayStatus() {
        System.out.println("Current Queue (" + patientQueue.size() + "): " + patientQueue);
        System.out.println("Treatment History Stack (" + treatmentHistory.size() + "): "
                + treatmentHistory);
    }
}