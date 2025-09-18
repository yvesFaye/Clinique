package domain;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ClinicTest {
    WaitingList waitingList;
    Clinic clinic;
    TriageType triageType = TriageType.FIFO;
    Triage fifoTriageDoctor;
    Triage fifoTriageRadiologist;

    @BeforeEach
    void setUp() {
        fifoTriageDoctor = mock(FifoTriage.class);
        fifoTriageRadiologist = mock(FifoTriage.class);
        this.waitingList = new DefaultList(fifoTriageDoctor, fifoTriageRadiologist);
        this.clinic = new Clinic(waitingList);
    }

    @Test
    public void whenPatientArrives_thenAddedToWaitingList(){
        WaitingList waitingList = mock(DefaultList.class);
        Clinic clinic = new Clinic(waitingList);


        clinic.triagePatient("John", 4, VisibleSymptom.FLU);


        verify(waitingList).triage("John", 4, VisibleSymptom.FLU);

    }

    @Test
    public void whenPatientInFirstPosition_thenNextToSeeDoctor(){
        clinic.triagePatient("John", 4, VisibleSymptom.FLU);

        String nextPatient = clinic.getNextPatient();

        assertEquals("John", nextPatient);
    }

    @Test
    public void whenPatientArrivesWithBrokenBone_thenAddToRadiologyList(){

        clinic.triagePatient("John", 4, VisibleSymptom.BROKEN_BONE);

        verify(fifoTriageRadiologist).triage("John", 4, VisibleSymptom.BROKEN_BONE, new LinkedList<String>());
    }

}
