
package Lecture2;

public class Exercise2 {
    public static void main(String[]args)
    {
        //exercise 21
       int x=1;
       int y=x + ++x - x-- - x++ + x - x--;
       System.out.println("x = "+x);
       System.out.println("y = "+y);
       //exercise 22
        int z=x - x-- - x++ + --x - x + x-- + x;
         System.out.println("x = "+x);
         System.out.println("z = "+z);
    }
            
}
