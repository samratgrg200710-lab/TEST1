import java.util.Scanner;
public class GradeEvaluator
{
   public static void main(String args[])
   {
       Scanner Sc=new Scanner(System.in);
       System.out.println("Enter your grade \n");
       int num=Sc.nextInt();
       String message=(num>=40)
       ?"Pass"
       :"Fail";
       System.out.println(message);
   }

}