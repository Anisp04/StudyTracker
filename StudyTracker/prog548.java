
import java.util.ArrayList;



class StudyLog
{
    public String Subject;
    public Double Duration;
    public String Decription;

    public StudyLog(String A,Double B,String C)
    {
        this.Subject = A;
        this.Duration = B;
        this.Decription = C;
    }

    public String toString()
    {
        return Subject+" | "+Duration+" | "+Decription;
    }
}

class prog548
{
    public static void main(String A[])
    {
        StudyLog sobj1 = new StudyLog("c",2.5,"Pointer And Array");
        StudyLog sobj2 = new StudyLog("c++",2.0,"Polymorphism");
        StudyLog sobj3 = new StudyLog("JAVA",3.0,"Inheritance");
        StudyLog sobj4 = new StudyLog("c",1.5,"Pointer And Array");
        StudyLog sobj5 = new StudyLog("c",1.0,"Pointer And Array");

        ArrayList <StudyLog> aobj = new ArrayList <StudyLog> ();

        aobj.add(sobj1);
        aobj.add(sobj2);
        aobj.add(sobj3);
        aobj.add(sobj4);
        aobj.add(sobj5);

        for(StudyLog sobj : aobj)
        {
            if((sobj.Subject).equals("c"))
            {
                System.out.println(sobj);
            }
            
        }

    }
}