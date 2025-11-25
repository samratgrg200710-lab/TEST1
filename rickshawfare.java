
/**
 * Write a description of class rickshaw here.
 *
 * @author (Samrat Gurung)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class rickshawfare
{
    public static void main(String args[])
    {
     Scanner fc=new Scanner(System.in);   
     double fare=20.0;
     System.out.println("**********BirajRickshaw**********");
     System.out.println("");
     System.out.println("---------------------------------");
     System.out.println("");
     System.out.println("Enter the distance you travelled(in km): ");
     double dis=fc.nextDouble();
     System.out.println("Enter the time taken(in minutes): ");
     double tim=fc.nextDouble();
     System.out.println("The distance you travelled is:"+dis+" and the time taken is:"+tim);
     System.out.println("Are you a local resident?");
     System.out.println("Type Yes if you are a local,Type No if you are not a local resident.");
     String local=fc.next();
     String message=local.equalsIgnoreCase("yes")
     ? "Is a local resident."
     : "Is not a local resident";
     
}
}