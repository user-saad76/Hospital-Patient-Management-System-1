import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

abstract class Person{
    String name;
     int age;
     String phoneNumber;
     String gender;
     int ID;


}
class Patient extends Person {
    private int PatientID;
    private String Disease;
    private String EmergencyStatus;
    private String AssignedDoctor;
    private int BedRow;
    private int BedColumn;


    Patient(String name,int age,String phoneNumber,String gender,int ID,int PatientID, String Disease,String EmergencyStatus,String AssignedDoctor, int BedRow,int BedColumn){
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.ID = ID;
        this.PatientID = PatientID;
        this.Disease = Disease;
        this.EmergencyStatus = EmergencyStatus;
        this.AssignedDoctor = AssignedDoctor;
        this.BedRow = BedRow;
        this.BedColumn = BedColumn;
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
        System.out.println("Bed row no       : " + BedRow);
        System.out.println("Bed column no       : " + BedColumn);


        System.out.println("-------------------------------------------");
    }

    String getAppointedDoctor(){
        return AssignedDoctor;
    }
    String getEmergencyStatus(){
        return EmergencyStatus;
    }
    String getName(){
        return name;
    }
    int getBedRow(){
        return BedRow;
    }
    int getBedColumn(){
        return BedColumn;
    }

}





public class main {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            Random random = new Random();
            ArrayList<Patient> patients = new ArrayList<>();
//            ArrayList<Integer>PatientAge= new ArrayList<>();
//            ArrayList<String>PatientDisease= new ArrayList<>();
//            ArrayList<String>PatientEmergency= new ArrayList<>();
            ArrayList<String>Doctors= new ArrayList<>();



            Doctors.add(0,"Dr Ali - Cardiologist");
            Doctors.add(1,"Dr Hassan - Neurologist");
            Doctors.add(2,"Dr Javed - Dermatologist");
            Doctors.add(3,"Dr Ahmed - Diabetologist");
            Doctors.add(4,"Dr Usman - Orthopedic");
            Doctors.add(5,"Dr Bilal - Gastroenterologist");
            Doctors.add(6,"Dr Hamza - Pulmonologist");
            Doctors.add(7,"Dr Salman - General Physician");
            Doctors.add(8,"Dr Fahad - Urologist");
            Doctors.add(9,"Dr Kamran - Oncologist");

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
            int wards = 2;
           int beds = 6;
            int[][] bed = {
                    {0, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 0}
            };
            int doctorCapacityCount1 = 0;
            int doctorCapacityCount2 = 0;
            int doctorCapacityCount3 = 0;
            int doctorCapacityCount4 = 0;
            int doctorCapacityCount5 = 0;
            int doctorCapacityCount6 = 0;
            int doctorCapacityCount7 = 0;
            int doctorCapacityCount8 = 0;
            int doctorCapacityCount9 = 0;
            int doctorCapacityCount10 = 0;






             int x = 0;
            while(true){
                System.out.print("Enter choice : ");
                int choice = input.nextInt();

                switch (choice){
                    case 1 :
                        input.nextLine();
                        System.out.print("Enter patient name : ");
                        String PName = input.nextLine();
                        System.out.print("Enter age : ");
                        int PAge = input.nextInt();
                        input.nextLine();
                        System.out.print("Enter phone number : ");
                        String PNumber = input.nextLine();
                        System.out.print("Enter your gender (Male/Female) : ");
                        String Pgender = input.nextLine();
                        int FirstID = random.nextInt(10);
                        System.out.println("ID : " + FirstID);
                        int PID = random.nextInt(10);
                        System.out.println("Patient ID : " + PID);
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
                        System.out.print("Enter Emergency status (low/Medium/High) : ");
                        String PEmergency = input.nextLine();

                            if(PDisease.equalsIgnoreCase("Heart diseases")){
                                   int DoctorCapacity = 3;
                                   if(doctorCapacityCount1<DoctorCapacity){
                                       String confirmDoctor =  Doctors.get(0);
                                       System.out.println("You have appointed to " +  confirmDoctor);
                                       for(int i = 0;i<wards;i++){
                                           System.out.print("Row - " + i  + "  ");
                                           for(int j = 0;j<beds;j++){
                                               if(bed[i][j]==0){
                                                   System.out.print("Available "  + "  ");
                                               }
                                               else{
                                                   System.out.print("Occupied " + "  ");
                                               }
                                           }
                                           System.out.println();
                                       }

                                     while(true){
                                         System.out.print("Enter the no of row where which bed you want to occupied: ");
                                         int row = input.nextInt();
                                         if(row>1){
                                             System.out.println("Enter the no of row again because you have enter invalid no of row ,Please enter according to availability");
                                             break;
                                         }
                                         System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                         int column = input.nextInt();
                                         if(column>6){
                                             System.out.println("Enter the no of column again because you have enter invalid no of column ,Please enter according to availability");
                                             break;
                                         }
                                         if(bed[row][column]==0){
                                             bed[row][column] = 1;
                                             doctorCapacityCount1++;
                                             x++;
                                             Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                             patients.add(p1);
                                             System.out.println("You have successfully register");
                                             break;
                                         }
                                         else if(bed[row][column]==1){
                                             System.out.println("thats bed already occupied");
                                         }
                                         else{
                                             System.out.println("You have enter invalid row or column ,try again");
                                         }
                                     }

                                       System.out.println();



                                   }
                                   else{
                                       System.out.println("Please try later already patients appointed");
                                   }
                            }
                            else if(PDisease.equalsIgnoreCase("Brain & nervous system")){
                                int DoctorCapacity = 3;
                                if(doctorCapacityCount2<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(1);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                            System.out.println();
                                        }

                                    }
//                                    System.out.println("You have successfully register");
//                                    doctorCapacityCount2++;
//                                    x++;
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row>1){
                                            System.out.println("Enter the no of row again because you have enter invalid no of row ,Please enter according to availability");
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column>6){
                                            System.out.println("Enter the no of column again because you have enter invalid no of column ,Please enter according to availability");
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount2++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }
                            }
                            else if(PDisease.equalsIgnoreCase("Skin diseases")){
                                int DoctorCapacity = 5;
                                if(doctorCapacityCount3<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(2);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row>1){
                                            System.out.println("Enter the no of row again because you have enter invalid no of row ,Please enter according to availability");
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column>6){
                                            System.out.println("Enter the no of column again because you have enter invalid no of column ,Please enter according to availability");
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount3++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }

                            }
                            else if(PDisease.equalsIgnoreCase("Diabetes")){
                                int DoctorCapacity = 4;
                                if(doctorCapacityCount4<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(3);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row>1){
                                            System.out.println("Enter the no of row again because you have enter invalid no of row ,Please enter according to availability");
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column>6){
                                            System.out.println("Enter the no of column again because you have enter invalid no of column ,Please enter according to availability");
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount4++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }

                            }
                            else if(PDisease.equalsIgnoreCase("Bones & joints")){
                                int DoctorCapacity = 4;

                                if(doctorCapacityCount5<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(4);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row>1){
                                            System.out.println("Enter the no of row again because you have enter invalid no of row ,Please enter according to availability");
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column>6){
                                            System.out.println("Enter the no of column again because you have enter invalid no of column ,Please enter according to availability");
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount5++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }

                            }
                            else if(PDisease.equalsIgnoreCase("Stomach & digestive system")){
                                int DoctorCapacity = 5;
                                if(doctorCapacityCount6<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(5);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row>1){
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column>6){
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount6++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }
                            }
                            else if(PDisease.equalsIgnoreCase("Lungs & respiratory diseases")){
                                int DoctorCapacity = 3;
                                if(doctorCapacityCount7<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(6);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row<1){
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column<6){
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount7++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }
                            }
                            else if(PDisease.equalsIgnoreCase("General illnesses")){
                                int DoctorCapacity = 5;
                                if(doctorCapacityCount8<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(7);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount8++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }
                            }
                            else if(PDisease.equalsIgnoreCase("Urinary system")){
                                int DoctorCapacity = 4;
                                if(doctorCapacityCount9<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(8);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount9++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }
                            }
                            else if(PDisease.equalsIgnoreCase("Cancer")){
                                int DoctorCapacity = 3;
                                if(doctorCapacityCount10<DoctorCapacity){
                                    String confirmDoctor = Doctors.get(9);
                                    System.out.println("You have appointed to " + confirmDoctor);
                                    for(int i = 0;i<wards;i++){
                                        System.out.print("Row - " + i  + "  ");
                                        for(int j = 0;j<beds;j++){
                                            if(bed[i][j]==0){
                                                System.out.print("Available "  + "  ");
                                            }
                                            else{
                                                System.out.print("Occupied " + "  ");
                                            }
                                        }
                                        System.out.println();
                                    }
                                    while(true){
                                        System.out.print("Enter the no of row where which bed you want to occupied: ");
                                        int row = input.nextInt();
                                        if(row>1){
                                            break;
                                        }
                                        System.out.print("Enter the no of column where which bed you want to occupied (start with 0) :");
                                        int column = input.nextInt();
                                        if(column>6){
                                            break;
                                        }
                                        if(bed[row][column]==0){
                                            bed[row][column] = 1;
                                            doctorCapacityCount10++;
                                            x++;
                                            Patient p1 = new Patient(PName,PAge,PNumber,Pgender,FirstID,PID,PDisease,PEmergency,confirmDoctor,row,column);
                                            patients.add(p1);
                                            System.out.println("You have successfully register");
                                            break;
                                        }
                                        else if(bed[row][column]==1){
                                            System.out.println("thats bed already occupied");
                                        }
                                        else{
                                            System.out.println("You have enter invalid row or column ,try again");
                                        }
                                    }

                                    System.out.println();
                                }
                                else{
                                    System.out.println("Please try later already patients appointed");
                                }
                            }
                            else{
                                System.out.println("Invaild choice");
                            }
                            break;
                    case 5:
                        for(int i = 0;i<patients.size();i++){
                            Patient p = patients.get(i);
                            p.displayPatientInformation();
                        }
                        break;

                    case 10:
                       for(int i = 0;i<Doctors.size();i++){
                           for(int j = 0;j<patients.size();j++){
                               if(Doctors.get(i).equalsIgnoreCase(patients.get(j).getAppointedDoctor())){
                                   if(patients.get(j).getEmergencyStatus().equalsIgnoreCase("High")){
                                       System.out.println(" Doctor's Name : " + Doctors.get(i) );
                                       System.out.println();
                                       patients.get(j).displayPatientInformation();
                                   }

                               }
                           }
                       }
                        System.out.println();
                        for(int i = 0;i<Doctors.size();i++){
                            for(int j = 0;j<patients.size();j++){
                                if(Doctors.get(i).equalsIgnoreCase(patients.get(j).getAppointedDoctor())){
                                    if(patients.get(j).getEmergencyStatus().equalsIgnoreCase("Medium")){
                                        System.out.println(" Doctor's Name : " + Doctors.get(i) );
                                        System.out.println();
                                        patients.get(j).displayPatientInformation();
                                    }

                                }
                            }
                        }
                        System.out.println();
                        for(int i = 0;i<Doctors.size();i++){
                            for(int j = 0;j<patients.size();j++){
                                if(Doctors.get(i).equalsIgnoreCase(patients.get(j).getAppointedDoctor())){
                                    if(patients.get(j).getEmergencyStatus().equalsIgnoreCase("Low")){
                                        System.out.println(" Doctor's Name : " + Doctors.get(i) );
                                        System.out.println();
                                        patients.get(j).displayPatientInformation();
                                    }

                                }
                            }
                        }
                       break;

                    case 11:
                        input.nextLine();
                        System.out.print("Enter the name you want to discharge : ");
                        String dischargeName = input.nextLine();
                        for(int j = 0;j<patients.size();j++){
                            if(dischargeName.equalsIgnoreCase(patients.get(j).getName())){
                               int setRow =  patients.get(j).getBedRow();
                               int setColumn = patients.get(j).getBedColumn();
                               bed[setRow][setColumn] = 0;
                               patients.remove(j);
                               System.out.println("You have discharge the patient.");


                            }
                        }
                        break;

                }

            }

        }
}
