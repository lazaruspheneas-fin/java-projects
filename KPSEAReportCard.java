import java.util.Scanner;
public class KPSEAReportCard{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        int[] marks = new int[7];
        String[] levels = new String[7];
        String[] subjects = {"English",  "Kiswahili",  "Mathematics",  "Intergrated Science", "Social Studies",  "Creative Arts",  "Religious Education"};
        String overallGrade = "";
        String teacherRemark = "";
        System.out.print("Enter the total number of students to process:  ");
        int numStudents = keyboard.nextInt();
        keyboard.nextLine();
        String[] candidateNames = new String[numStudents];
        String[] assessmentNos = new String[numStudents];
        String school = "Nyeri Primary";
        int grade = 6;
        String county = "Nyeri";
        for(int s = 0; s<numStudents; s++){
            System.out.println("\n--- Enter details for student " +(s + 1) + "---");
            System.out.print("Enter Candidate Name; ");
            candidateNames[s] = keyboard.nextLine();
            System.out.print("Enter Assessment No; ");
            assessmentNos[s] = keyboard.nextLine();
            for (int i=0; i <subjects.length; i++) {
                System.out.print("Enter " + subjects[i] + " marks:  ");
                marks[i] = keyboard.nextInt();
            }
            keyboard.nextLine();
            for(int i = 0; i < marks.length; i++) {
                if(marks[i] >= 78){
                    levels[i] = "Exceeding Expectations";
                }else if(marks[i] >= 50){
                    levels[i] = "Meeting Expectations";
                }else if (marks[i] >= 25){
                    levels[i] = "Approaching Expectation";
                }else{
                    levels[i] = "Below Expectations";
                }
            }
            System.out.print("====================");
            System.out.println("======================"+"===========================");
            System.out.println("\t\t\tKPSEA EXAM REPORT CARD");
            System.out.println("=====================================================================");
            System.out.println("Name\t\t\t: \t" + candidateNames[s]);
            System.out.println("Assessment No\t: \t" + assessmentNos[s]);
            System.out.println("School\t\t\t: \t" + school);
            System.out.println("Grade\t\t\t: \t" + grade);
            System.out.println("County\t\t\t: \t" + county);
            System.out.println("--------------------------------------------------------------------");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("SUBJECT\t\t\t\t\tSCORE\t\t\tLEVEL");
            for (int i = 0; i < subjects.length; i++) {
                System.out.println(subjects[i] + ": \t\t\t" + marks[i] + "\t" + levels[i]);
            }
            System.out.println("-----------------------------------------------------------------------");
            int total = marks[0] + marks[1] + marks[2] + marks[3] + marks[4] + marks[5] + marks[6];
            double average = total/7.0;
            if(average >= 70){
                overallGrade = "Exceeding Expectations";
            }else{
                overallGrade = "Below Expectations";
            }
            System.out.println("TOTAL SCORE\t\t\t\t" + total);
            System.out.printf("AVERAGE SCORE\t\t\t%.1f", average);
            System.out.println("\nPOSITION\t\t\t\t12/96");
            System.out.println("OVERALL GRADE\t\t\t" + overallGrade);
            System.out.println("---------------------------------------------------------------------");
            if(overallGrade.equals("Exceeding Expectations")){
                teacherRemark = "Excellent Performance. Keep it up!";
            }else{
                teacherRemark = "Additional learning support is recommended";
            }
            System.out.println("Class Teacher Remark\t: \t" + teacherRemark);
            System.out.println("Head Teacher Sign\t\t:  ______________________________________ ");
            System.out.println("===========================================================================");
        }
    }
}
