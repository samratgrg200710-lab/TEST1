
public class default_values
{
    byte a;
    short b;
    int c;
    long d;
    double e;
    float f;
    char g;
    boolean h;
    public static void main(String args [])
    {
    default_values def=new default_values();
    System.out.println("The default values are");    
    System.out.println(def.a);
    System.out.println(def.b);
    System.out.println(def.c);
    System.out.println(def.d);
    System.out.println(def.e);
    System.out.println(def.f);
    System.out.println(def.g);
    System.out.println(def.h);
    //This would not work if local variables was used without initialization because the java compiler requires an assigned value to the variable before reading.
}
}