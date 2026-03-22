package CustomExceptionHandling;

public class Main {

    public static void main(String[] args) {
        try{
            method1();
        }catch(CustomException c)
        {
            System.out.println(c.getMessage());
        }
    }

    public static void method1() throws CustomException {
        throw  new CustomException("Calling from method1 with Custom Exception");
    }
}
