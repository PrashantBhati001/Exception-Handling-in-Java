//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private void method1() {
        method2();
    }

    private void method2() {
        method3();
    }

    private void method3() {
        int a = 5 / 0;
    }

    public static void main(String[] args) {

        //String []s=new  String[999999*99999]; //Error of out of memory ,not exception
        //Main sample = new Main();
        //sample.method1();

        RuntimeExceptionHandlingClass e = new RuntimeExceptionHandlingClass();
        //e.ClassCastException();
        //e.ArithmeticException();
        //e.IndexOutOfBoundsExceptionArray();
        //e.IndexOutOfBoundsExceptionStrings();
        //e.NullPointerException();
        //e.IllegalArgumentException();


    }

}