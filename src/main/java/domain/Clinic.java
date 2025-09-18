package domain;

import java.util.*;

public class Clinic {
    private final WaitingList waitingList;

    public Clinic(WaitingList waitingList) {
        this.waitingList = waitingList;
    };

    public void triagePatient(String name, int gravity, VisibleSymptom visibleSymptom) {
        waitingList.triage(name, gravity, visibleSymptom);
    }

    public String whichList(VisibleSymptom visibleSymptom) {
        String list="";
        switch (visibleSymptom){
            case FLU:
            case COLD:
            case EBOLA:
            case CORONAVIRUS:
            case CHEST_PAIN:
            case MIGRAINE:
                list = "doctor";
                break;
            case SPRAIN:
            case BROKEN_BONE:
                list = "radiolog";
                break;
        }
        return list;
    }

    public String getNextPatient() {
        return waitingList.getNextPatient();
    }
}
