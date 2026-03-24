class HospitalExecutor {

public static void main(String[] fortis) {

Hospital hospital = new Hospital();
hospital.hospitalId=1;

Doctor doctor = new Doctor();
doctor.doctorId = 1;


hospital.doctor = doctor;
hospital.getHospitalDetails();

//hospital ramaiah

Hospital ramaiah = new Hospital();
ramaiah.hospitalId=2;

Doctor Ram= new Doctor();
Ram.doctorId=2;

ramaiah.doctor=Ram;
ramaiah.getHospitalDetails();

//
Hospital apollo = new Hospital();
apollo.hospitalId=2;

Doctor sharma= new Doctor();
sharma.doctorId=2;

apollo.doctor=sharma;
apollo.getHospitalDetails();

//
Hospital ESI = new Hospital();
ESI.hospitalId=2;

Doctor Raj= new Doctor();
Raj.doctorId=2;

ESI.doctor=Raj;
ESI.getHospitalDetails();

//
Hospital Narayana= new Hospital();
Narayana.hospitalId=2;

Doctor Raksh= new Doctor();
Raksh.doctorId=2;

Narayana.doctor=Raksh;
Narayana.getHospitalDetails();




}

}
