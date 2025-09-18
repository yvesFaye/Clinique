package domain;

import java.util.LinkedList;

public interface Triage {
    void triage(String name, int gravity, VisibleSymptom visibleSymptom, LinkedList<String> waitingList);
}
