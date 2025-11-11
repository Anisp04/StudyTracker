
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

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

    public void ExportCSV()
    {
         if(Database.isEmpty())
        {
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("Nothing to Export as databse is empty");
            System.out.println("--------------------------------------------------------------------------------");

            return;
        }

        String FileName = "MarvellousStudy.csv";
        //create new csv file
        try(FileWriter fwobj = new FileWriter(FileName))
        {
            //write CSV header
            fwobj.write("Date , Subject , Duration , Description\n");

            for(StudyLog sobj : Database)
            {
                fwobj.write(sobj.getdate()+","
                +sobj.getSubject().replace(",", " ")+
                ","+sobj.getDuration()+","
                +sobj.getDecription().replace(",", " "));
            }

            System.out.println("Export CSV file succefully");
        }
        catch(Exception eobj)
        {
            System.out.println("Exception accepted while creating CSV.");
            System.out.println("Report this issue to Marvellous Infosystems");

        }
    }

    public void SummaryByDate()
    {
        System.out.println("--------------------------------------------------------------------------------");
        if(Database.isEmpty())
        {
            System.out.println("Nothing to Display as databse is empty");
            System.out.println("--------------------------------------------------------------------------------");

            return;
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("----------------Summary By Date From Marvellous Study Tracker-------------------");
        System.out.println("--------------------------------------------------------------------------------");

        TreeMap <LocalDate ,Double> tobj = new TreeMap<LocalDate,Double>();

        LocalDate lobj = null;
        double d , old;


        for(StudyLog sobj : Database)
        {
           lobj = sobj.getdate();
           d = sobj.getDuration();

           if(tobj.containsKey(lobj))
           {
                old = tobj.get(lobj);
                tobj.put(lobj,d+old);
           }
           else
           {
                tobj.put(lobj,d);
           }
        }
        //Display the Details as per date

        for(LocalDate ldobj: tobj.keySet())
        {
            System.out.println("Date : "+ldobj+" Total study "+tobj.get(lobj));
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void SummaryBySubject()
    {
        System.out.println("--------------------------------------------------------------------------------");
        if(Database.isEmpty())
        {
            System.out.println("Nothing to Display as databse is empty");
            System.out.println("--------------------------------------------------------------------------------");

            return;
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("--------------Summary By Subject From Marvellous Study Tracker------------------");
        System.out.println("--------------------------------------------------------------------------------");

        TreeMap <String ,Double> tobj = new TreeMap<String,Double>();

        String s = null;
        double d , old;


        for(StudyLog sobj : Database)
        {
           s = sobj.getSubject();
           d = sobj.getDuration();

           if(tobj.containsKey(s))
           {
                old = tobj.get(s);
                tobj.put(s,d+old);
           }
           else
           {
                tobj.put(s,d);
           }
        }
        //Display the Details as per subject

        for(String str: tobj.keySet())
        {
            System.out.println("Date : "+str+" Total study "+tobj.get(str));
        }
        System.out.println("--------------------------------------------------------------------------------");
    }


}

class prog557 //Name : StudyTrackerStarter
{
    public static void main(String A[])
    {
       StudyTracker stobj = new StudyTracker();
       Scanner ScannerObj = new Scanner(System.in);

       int iChoice = 0;

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("--------------Welcome to Marvellous Study Tracker Application-------------------");
        System.out.println("--------------------------------------------------------------------------------");

        do
        {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Insert new log into database");
            System.out.println("2 : View All study log");
            System.out.println("3 : Summary of study log by date");
            System.out.println("4 : Summary of study log by subject");
            System.out.println("5 : Export the study log to CSV file");
            System.out.println("6 : Exit the Application");

            iChoice = ScannerObj.nextInt();

            switch (iChoice)
             {
                case 1: //Insert new log into database
                    stobj.InsertLog();
                    break;

                case 2: //View All study log
                    stobj.Displaylog();
                    break;

                case 3: //Summary of study log by date
                    stobj.SummaryByDate();
                    break;

                case 4: //Summary of study log by subject
                    stobj.SummaryBySubject();
                    break;

                case 5: //Export the study log to CSV file
                    stobj.ExportCSV();
                    break;

                case 6: //Exit the Application
                    System.out.println("--------------------------------------------------------------------------------");
                    System.out.println("Thank you for using marvellous study log Application");
                    System.out.println("--------------------------------------------------------------------------------");

                    break;

                default:
                System.out.println("Please enter valid option");
                
            }
        }while(iChoice != 6);
       

    }
}