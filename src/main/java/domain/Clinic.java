package domain;

import java.util.*;

public class Clinic {
    private static LinkedList<String> doctorList = new LinkedList<>();
    private static LinkedList<String> radiologList = new LinkedList<>();

    public Clinic(WaitingList waitingList) {

    };

//    public boolean exists() {
//
//        return true;
//    }

    public void triagePatient(String name, int gravity, VisibleSymptom visibleSymptom) {
        if (gravity > 5) {
            doctorList.addFirst(name);
            if (whichList(visibleSymptom).equals("radiolog")) {
                radiologList.addFirst(name);
            }
        } else {
            doctorList.add(name);
            if (whichList(visibleSymptom).equals("radiolog")) {
                radiologList.add(name);
            }
        }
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
}
