public class Main {
    public static void main(String[]args) {
        try{
            int a = 10;
            int b= 2000 ;
            int result = a/b;
            System.out.println(result);
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by zero!");
        }finally{
            System.out.println("This always runs, no matter what");
        }
    }
}