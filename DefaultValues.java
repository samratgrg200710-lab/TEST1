public class DefaultValues {
    byte Byte;
    short Short;
    int Int;
    long Long;
    float Float;
    double Double;
    char Char;
    boolean Boolean;
    public static void main(String[] args) { 
        System.out.println("--- Default Value Checker ---");
        DefaultValues check = new DefaultValues();
        System.out.println("Default Value for byte:"+check.Byte);
        System.out.println("Default Value for short:"+check.Short);
        System.out.println("Default Value for int:"+check.Int);
        System.out.println("Default Value for long:"+check.Long);
        System.out.println("Default Value for float:"+check.Float);
        System.out.println("Default Value for double:"+check.Double);
        System.out.println("Default Value for char:    [" + check.Char + "]"); 
        System.out.println("Default Value for boolean: " + check.Boolean);
        
        /* * This default initialization behavior ONLY applies to member variables (fields).
         * * Local variables (variables declared inside a method like main()) 
         * are NOT automatically initialized by the JVM.
         * * If we tried to declare an int 'x' inside main() and print it without 
         * assigning a value (e.g., 'int x; System.out.println(x);'), the Java 
         * compiler would issue a 'variable not initialized' error.
         */
    }
}