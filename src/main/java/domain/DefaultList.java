package domain;

import java.util.LinkedList;

public class DefaultList implements WaitingList {
    private LinkedList<String> doctorList = new LinkedList<>();
    private LinkedList<String> radiologList = new LinkedList<>();
    private final Triage triageDoctorList;
    private final Triage triageRadiologistList;

    public DefaultList(Triage triageDoctorList, Triage triageRadiologistList) {
        this.triageDoctorList = triageDoctorList;
        this.triageRadiologistList = triageRadiologistList;
    }

    @Override
    public void triage(String name, int gravity, VisibleSymptom visibleSymptom){
        triageDoctorList(name, gravity, visibleSymptom);

        if(visibleSymptom.equals(VisibleSymptom.BROKEN_BONE) || visibleSymptom.equals(VisibleSymptom.SPRAIN)) {
            triageRadiologistList(name, gravity, visibleSymptom);
        }
    }

    @Override
    public void triageDoctorList(String name, int gravity, VisibleSymptom visibleSymptom){
        // doctorList.addFirst(name);
        triageDoctorList.triage(name, gravity, visibleSymptom, doctorList);
    }

    @Override
    public void triageRadiologistList(String name, int gravity, VisibleSymptom visibleSymptom){
        // radiologList.addFirst(name);
        triageRadiologistList.triage(name, gravity, visibleSymptom, radiologList);
    }

    @Override
    public String getNextPatient() {
        return doctorList.getFirst();
    }
}
