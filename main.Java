import java.util.Scanner;
class Main{
    //public methid
    public static void main (String[] args) {
        //create a scanner object
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("Enter 2 numbers");
            //vaiables to store for the user input
            int x=sc.nextln();
            int y=sc.nextInt();
            //perform division of the 2 numbers
            int z=x/y;
            //display the result
            System.out.println(x+"/"+y+"="+z);
        }catch (ArithmeticException e){
            System.out.println(e.toString());
        }finally{
            //this runs whether an error has occured or not
            System.out.println("Created by Ite");
            //close scanner object
            sc.close();
        }
    }
}