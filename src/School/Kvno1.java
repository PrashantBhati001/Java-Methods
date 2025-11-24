package School;

public class Kvno1 {
    public void getSchoolName()
    {
        System.out.println("Kv NO 1 AFS Pune");
        getStudentName();
    }

    private void getStudentName(){
        System.out.println("Prashant");
    }

    protected int getScore()
    {
        return 100;
    }
    String getSubject()
    {
        return "Maths";
    }
}
