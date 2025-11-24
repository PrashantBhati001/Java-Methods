public class StaticClass {
    int a=10;
    static int b=100;

    static void printNumber()
    {
        //System.out.println("a: "+a);  --not allowed
        System.out.println("b: "+b);
        //printString(); --not allowed
        StaticClass c=new StaticClass();  //Need to create an object to access the non static varibles and methods
        System.out.println(c.a);
        c.printString();
    }

    void printString()
    {
        System.out.println("Prashant");
    }
}


//static methods cannot be overridden,they belong to the class and can access only static methods and variables.
