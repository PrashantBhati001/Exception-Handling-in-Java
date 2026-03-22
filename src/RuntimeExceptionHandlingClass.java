public class RuntimeExceptionHandlingClass {
    //Compile time exceptions

    public void ClassCastException() {
        //ClassCastException
        Object o = 0;
        System.out.println((String) o);

    }

    public void ArithmeticException() {
        int c=10/0;
        System.out.println(c);
    }

    public void IndexOutOfBoundsExceptionArray() {
        Integer [] i=new Integer[10];
        System.out.println(i[11]);
    }

    public void IndexOutOfBoundsExceptionStrings() {
        String s="Hi";
        System.out.println(s.charAt(2));
    }

    public void NullPointerException() {
        String s=null;
        System.out.println(s.charAt(0));
    }

    public void IllegalArgumentException() {
        Integer i= Integer.parseInt("abc");
        System.out.println(i);
    }

}
