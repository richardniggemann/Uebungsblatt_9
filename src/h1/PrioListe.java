package h1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;

public class PrioListe {
    public ArrayList<Patient> myList = new ArrayList<>();

    public void addPatient(Patient p) {
        myList.add(p);
        myList.sort(Comparator.comparingInt(patient -> patient.prio));
    }

    public Patient getNextPatient() {
        Optional<Patient> patient = myList.stream().findFirst();
        patient.ifPresent(patient1 -> myList.remove(patient1));
        return patient.orElse(null);
    }

    public int getPosition(Patient p) {
        return myList.indexOf(p);
    }
}
