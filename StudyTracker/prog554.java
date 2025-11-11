
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

//Done
class StudyLog
{
    public LocalDate date;
    public String Subject;
    public Double Duration;
    public String Decription;
    

    public StudyLog(LocalDate A,String B,Double C,String D)
    {
        this.date = A;
        this.Subject = B;
        this.Duration = C;
        this.Decription = D;
    }

    public String toString()
    {
        return date+" | "+Subject+" | "+Duration+" | "+Decription;
    }

    public LocalDate getdate()
    {
        return date;
    }

    public String getSubject()
    {
        return Subject;
    }

    public Double getDuration()
    {
        return Duration;
    }

    public String getDecription()
    {
        return Decription;
    }
}

class StudyTracker
{
    //DataStructure to hold the data about study
    private  ArrayList <StudyLog> Database = new ArrayList<StudyLog>();

    public void InsertLog()
    {
        Scanner ScannerObj = new Scanner(System.in);

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("----------------Please enter valid details of your study------------------------");
        System.out.println("--------------------------------------------------------------------------------");

        LocalDate DateObj = LocalDate.now();

        System.out.println("Please Provide the name of subject like C/C++/Java/OS/DS");
        String sub = ScannerObj.nextLine();

        System.out.println("Enter the Time period of your Study in hours");
        Double dur = ScannerObj.nextDouble();
        ScannerObj.nextLine();

        System.out.println("Please provide the description about the study for future reference");
        String desc = ScannerObj.nextLine();

        StudyLog StudyObj = new StudyLog(DateObj, sub, dur, desc);

        Database.add(StudyObj);

        System.out.println("StudyLog get store succesfully");
        System.out.println("--------------------------------------------------------------------------------");

    }

    public void Displaylog()
    {
        System.out.println("--------------------------------------------------------------------------------");
        if(Database.isEmpty())
        {
            System.out.println("Nothing to Display as databse is empty");
            System.out.println("--------------------------------------------------------------------------------");

            return;
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("-----------------Log report from Marvellous Study Tracker-----------------------");
        System.out.println("--------------------------------------------------------------------------------");


        for(StudyLog sobj : Database)
        {
            System.out.println(sobj);
        }
        System.out.println("--------------------------------------------------------------------------------");

    }


}

class prog554 //Name : StudyTrackerStarter
{
    public static void main(String A[])
    {
       StudyTracker stobj = new StudyTracker();

       stobj.Displaylog();
       
       stobj.InsertLog();
       stobj.InsertLog();
       stobj.InsertLog();

       stobj.Displaylog();

    }
}