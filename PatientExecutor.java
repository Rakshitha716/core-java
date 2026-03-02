public class PatientExecutor {

    public static void main(String[] args) {

        Patient patient = new Patient();
        Mobile mobile = new Mobile();
        Reception reception = new Reception();
        Hospital hospital = new Hospital();
        Nurse nurse = new Nurse();
        Doctor doctor = new Doctor();

        patient.sick();

        mobile.register("Rakshitha", "Cold", "rakshitha62@gmail.com", 6360224677L);

        reception.book("Rakshitha", "Cold", "rakshitha62@gmail.com", 6360224677L);

        hospital.bookAppointment("Rakshitha", "Cold");

        nurse.basicCheck("Rakshitha", "Cold", 120, false);
		
		doctor.treat("Rakshitha", "Cold");

        System.out.println("Process Completed Successfully.");
    }
	}