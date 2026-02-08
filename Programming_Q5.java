class Functions {

    public int addNumbers(int num1, int num2) {
        return num1 + num2;
    }

    public int multiplyNumbers(int num1, int num2) {
        return num1 * num2;
    }

    public int squareNumber (int num1) {
        return num1 * num1;
    }

}

public class Programming_Q5 {
    public static void main(String[] args) {

        Functions work =  new Functions();

        int multiply1 = work.multiplyNumbers(3, 4);
        int multiply2 = work.multiplyNumbers(5, 7);
        int sum1 = work.addNumbers(multiply1, multiply2);
        int result1 = work.squareNumber(sum1);

        System.out.println("The final result is: " + result1);

        int add1 = work.addNumbers(4,7);
        int  square1 = work.squareNumber(add1);
        int add2= work.addNumbers(8,3);
        int result2 = work.addNumbers(square1, add2);
        
        System.out.println("The final result is: " + result2);
    

    }
}
