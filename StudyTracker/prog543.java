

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

    public void Display()
    {
        System.out.println(Subject+" | "+Duration+" | "+Decription+" | ");
    }
}

class prog543
{
    public static void main(String A[])
    {
        StudyLog sobj1 = new StudyLog("c",2.5,"Pointer And Array");
        StudyLog sobj2 = new StudyLog("c++",2.0,"Polymorphism");
        StudyLog sobj3 = new StudyLog("c",3.0,"Inheritance");

        sobj1.Display();
        sobj2.Display();
        sobj3.Display();

    }
}