package domain;

import java.util.LinkedList;

public class FifoTriage implements Triage {
    private final TriageType triageType = TriageType.FIFO;

    @Override
    public void triage(String name, int gravity, VisibleSymptom visibleSymptom, LinkedList<String> waitingList) {
        waitingList.add(name);
    }
}
