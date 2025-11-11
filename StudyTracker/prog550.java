
import java.time.LocalDate;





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

class prog550
{
    public static void main(String A[])
    {
        LocalDate lobj = LocalDate.now();

        System.out.println(lobj);

    }
}