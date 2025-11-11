
import java.time.LocalDate;
import java.util.ArrayList;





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

class prog552
{
    public static void main(String A[])
    {
       

        StudyLog sobj1 = new StudyLog(LocalDate.now(),"c",2.5,"Pointer And Array");
        StudyLog sobj2 = new StudyLog(LocalDate.now(),"c++",2.0,"Polymorphism");
        StudyLog sobj3 = new StudyLog(LocalDate.now(),"JAVA",3.0,"Inheritance");
        StudyLog sobj4 = new StudyLog(LocalDate.now(),"c",1.5,"Pointer And Array");
        StudyLog sobj5 = new StudyLog(LocalDate.now(),"c",1.0,"Pointer And Array");

        ArrayList <StudyLog> aobj = new ArrayList <StudyLog> ();

        aobj.add(sobj1);
        aobj.add(sobj2);
        aobj.add(sobj3);
        aobj.add(sobj4);
        aobj.add(sobj5);

        for(StudyLog sobj : aobj)
        {
            
            System.out.println(sobj.getSubject());
            System.out.println(sobj.getDuration()  );
            
            
        }

    }
}