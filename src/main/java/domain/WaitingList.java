package domain;

public interface WaitingList {
// FIFO or Gravity
    void triage(String name, int gravity, VisibleSymptom visibleSymptom);

    void triageDoctorList(String name, int gravity, VisibleSymptom visibleSymptom);

    void triageRadiologistList(String name, int gravity, VisibleSymptom visibleSymptom);

    String getNextPatient();
}
