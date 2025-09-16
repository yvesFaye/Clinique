package domain;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ClinicTest {
    @Test
    public void givenEmptyClinic_whenPatientArrives_thenNextToSeeDoctor(){
        WaitingList waitingList = mock(WaitingList.class);
        Clinic clinic = new Clinic(waitingList);


//        clinic.triagePatient("John", 4, VisibleSymptom.FLU);
//
//
//        verify(waitingList).add("John", 4, VisibleSymptom.FLU);

    }

    public void whenPatientArrivesWhenBrokenBone_thenAddToRadiologyList(){

    }

}
