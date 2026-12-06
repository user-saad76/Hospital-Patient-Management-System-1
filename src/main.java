import java.util.ArrayList;
import java.util.Scanner;

abstract class Person{
    String name;
     int age;
     String phoneNumber;
     String gender;
     int ID;


}
class Patient extends Person {
    private String PatientID;
    private String Disease;
    private String EmergencyStatus;
    private String AssignedDoctor;
    private String BedNumber;
    private String AdmissionStatus;

    Patient(String name,int age,String phoneNumber,String gender,int ID,String PatientID, String Disease,String EmergencyStatus,String AssignedDoctor,String BedNumber, String AdmissionStatus){
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.ID = ID;
        this.PatientID = PatientID;
        this.Disease = Disease;
        this.EmergencyStatus = EmergencyStatus;
        this.AssignedDoctor = AssignedDoctor;
        this.BedNumber = BedNumber;
        this.AdmissionStatus = AdmissionStatus;
    }
    void displayPatientInformation(){
        System.out.println("-----------Patient Information-------------");

        System.out.println("Name             : " + name);
        System.out.println("Age              : " + age);
        System.out.println("Phone Number     : " + phoneNumber);
        System.out.println("Gender           : " + gender);
        System.out.println("ID               : " + ID);
        System.out.println("Patient ID       : " + PatientID);
        System.out.println("Disease          : " + Disease);
        System.out.println("Emergency Status : " + EmergencyStatus);
        System.out.println("Assigned Doctor  : " + AssignedDoctor);
        System.out.println("Bed Number       : " + BedNumber);
        System.out.println("Admission Status : " + AdmissionStatus);

        System.out.println("-------------------------------------------");
    }


}
class Doctor{
    private int DoctorID;
    private String name;
    private String Specialization;
    private int MaximumPatientCapacity;
    private int CurrentlyAssignedPatients;

}
class Bed{
    private int BedID;
    private int WardNumber;
    private int BedNumber;
    private int AvailabilityStatus;
}
class Admission{
    private int AdmissionID;
    private String Patient;
    private String AssignedDoctor;
    private int WardNumber;
    private int BedNumber;
    private String AdmissionDate;
    private String DischargeStatus;
}




public class main {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            ArrayList<String>PatientName= new ArrayList<>();
            ArrayList<Integer>PatientAge= new ArrayList<>();
            ArrayList<String>PatientDisease= new ArrayList<>();
            ArrayList<String>PatientEmergency= new ArrayList<>();
            ArrayList<String>Doctors= new ArrayList<>();


            System.out.println("-------------Hospital Patient Management System----------------------");
            System.out.println();

            System.out.println("1. Register New Patient");
            System.out.println("2. Register New Doctor");
            System.out.println("3. Assign Doctor to Patient");
            System.out.println("4. Admit Patient");
            System.out.println("5. Show All Patients");
            System.out.println("6. Show All Doctors");
            System.out.println("7. Show Emergency Patients");
            System.out.println("8. Show Available Beds");
            System.out.println("9. Search Patient");
            System.out.println("10. Show Doctor's Patients");
            System.out.println("11. Discharge Patient");
            System.out.println("12. Show Admission History");
            System.out.println("13. Exit");
            System.out.println();

             int doctorCapacity = 0;
            while(true){
                System.out.print("Enter choice : ");
                int choice = input.nextInt();

                switch (choice){
                    case 1 :
                        input.nextLine();
                        System.out.print("Enter patient name : ");
                        String PName = input.nextLine();
                        PatientName.add(PName);
                        System.out.print("Enter age : ");
                        int PAge = input.nextInt();
                        PatientAge.add(PAge);
                        input.nextLine();
                        System.out.println();
                        System.out.println("You have write your health issue according to this : ");
                        System.out.println(".Heart diseases");
                        System.out.println(".Brain & nervous system");
                        System.out.println(".Skin diseases");
                        System.out.println(".Diabetes");
                        System.out.println(".Bones & joints");
                        System.out.println(".Stomach & digestive system");
                        System.out.println(".Lungs & respiratory diseases");
                        System.out.println(".General illnesses");
                        System.out.println(".Urinary system");
                        System.out.println(".Cancer");
                        System.out.println();
                        System.out.print("Enter Disease : ");
                        String PDisease = input.nextLine();
                        PatientDisease.add(PDisease);
                        System.out.print("Enter Emergency status : ");
                        String PEmergency = input.nextLine();
                        PatientEmergency.add(PEmergency);

                        Doctors.add("Dr Ali - Cardiologist");
                        Doctors.add("Dr Hassan - Neurologist");
                        Doctors.add("Dr Javed - Dermatologist");
                        Doctors.add("Dr Ahmed - Diabetologist");
                        Doctors.add("Dr Usman - Orthopedic");
                        Doctors.add("Dr Bilal - Gastroenterologist");
                        Doctors.add("Dr Hamza - Pulmonologist");
                        Doctors.add("Dr Salman - General Physician");
                        Doctors.add("Dr Fahad - Urologist");
                        Doctors.add("Dr Kamran - Oncologist");

                        if(PEmergency.equalsIgnoreCase("Emergency")){
                            PatientName.set(0,PName);
                            if(PDisease.equalsIgnoreCase("Heart diseases")){
                                  Doctors.get(0);
                                System.out.println("You have appointed to " + Doctors.get(0));

                            }
                            else if(PDisease.equalsIgnoreCase("Brain & nervous system")){
                                   Doctors.get(1);
                                System.out.println("You have appointed to " + Doctors.get(1));
                            }
                            else if(PDisease.equalsIgnoreCase("Skin diseases")){
                                Doctors.get(2);
                                System.out.println("You have appointed to " + Doctors.get(2));
                            }
                            else if(PDisease.equalsIgnoreCase("Diabetes")){
                                Doctors.get(3);
                                System.out.println("You have appointed to " + Doctors.get(3));
                            }
                            else if(PDisease.equalsIgnoreCase("Bones & joints")){
                                Doctors.get(4);
                                System.out.println("You have appointed to " + Doctors.get(4));
                            }
                            else if(PDisease.equalsIgnoreCase("Stomach & digestive system")){
                                Doctors.get(5);
                                System.out.println("You have appointed to " + Doctors.get(5));
                            }
                            else if(PDisease.equalsIgnoreCase("Lungs & respiratory diseases")){
                                Doctors.get(6);
                                System.out.println("You have appointed to " + Doctors.get(6));
                            }
                            else if(PDisease.equalsIgnoreCase("General illnesses")){
                                Doctors.get(7);
                                System.out.println("You have appointed to " + Doctors.get(7));
                            }
                            else if(PDisease.equalsIgnoreCase("Urinary system")){
                                Doctors.get(8);
                                System.out.println("You have appointed to " + Doctors.get(8));
                            }
                            else if(PDisease.equalsIgnoreCase("Cancer")){
                                Doctors.get(9);
                                System.out.println("You have appointed to " + Doctors.get(9));
                            }
                            else{
                                System.out.println("Invaild choice");
                            }

                        }
                        else{
                            if(PDisease.equalsIgnoreCase("Heart diseases")){
                                Doctors.get(0);
                                System.out.println("You have appointed to " + Doctors.get(0));

                            }
                            else if(PDisease.equalsIgnoreCase("Brain & nervous system")){
                                Doctors.get(1);
                                System.out.println("You have appointed to " + Doctors.get(1));
                            }
                            else if(PDisease.equalsIgnoreCase("Skin diseases")){
                                Doctors.get(2);
                                System.out.println("You have appointed to " + Doctors.get(2));
                            }
                            else if(PDisease.equalsIgnoreCase("Diabetes")){
                                Doctors.get(3);
                                System.out.println("You have appointed to " + Doctors.get(3));
                            }
                            else if(PDisease.equalsIgnoreCase("Bones & joints")){
                                Doctors.get(4);
                                System.out.println("You have appointed to " + Doctors.get(4));
                            }
                            else if(PDisease.equalsIgnoreCase("Stomach & digestive system")){
                                Doctors.get(5);
                                System.out.println("You have appointed to " + Doctors.get(5));
                            }
                            else if(PDisease.equalsIgnoreCase("Lungs & respiratory diseases")){
                                Doctors.get(6);
                                System.out.println("You have appointed to " + Doctors.get(6));
                            }
                            else if(PDisease.equalsIgnoreCase("General illnesses")){
                                Doctors.get(7);
                                System.out.println("You have appointed to " + Doctors.get(7));
                            }
                            else if(PDisease.equalsIgnoreCase("Urinary system")){
                                Doctors.get(8);
                                System.out.println("You have appointed to " + Doctors.get(8));
                            }
                            else if(PDisease.equalsIgnoreCase("Cancer")){
                                Doctors.get(9);
                                System.out.println("You have appointed to " + Doctors.get(9));
                            }
                            else{
                                System.out.println("Invaild choice");
                            }
                        }








                }
            }

        }
}
