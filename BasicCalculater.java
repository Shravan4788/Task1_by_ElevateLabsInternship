import java.util.Scanner;

public class BasicCalculater{
    public static void main(String args[]){


        Scanner sc =new Scanner(System.in);
        Calc obj=new Calc();
        int input=0;
        while(input>=0 && input<5){
        System.out.println("..Choose the operation.. ");
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Division");
        System.out.println("4.Multiplication");
        System.out.println("5.Exit");
        System.out.print("Your option:");
        input=sc.nextInt();

        switch(input){
            case 1-> System.out.println("Answer: "+obj.Addition());
            case 2-> System.out.println("Answer: "+obj.Subtraction()); 
            case 3-> System.out.println("Answer: "+obj.Division());
            case 4-> System.out.println("Answer: "+obj.Multiplication());
        }
    }
    }
    
}

class Calc{
    Scanner sc =new Scanner(System.in);

    public int Addition()
        {
        int result=0;
        System.out.print("How many numbers you want ADD:");
        int input=sc.nextInt();
        System.out.println("Enter the values you want to add:");
        for(int i=0;i<input;i++){
        result+=sc.nextInt();
        }
        return result;
    }

    public int Subtraction(){
        
        System.out.print("How many numbers you want SUBTRACT:");
        int input=sc.nextInt();
        System.out.println("Enter the values you want to SUBTRACT:");
        int result=sc.nextInt();
        for(int i=0;i<input-1;i++){
        result-=sc.nextInt();
        }
        return result;
    }

    public double Division(){
        int result=0;
        System.out.println("Enter the values which you want to perform DIVISION:");
        int input=sc.nextInt();
        int input1=sc.nextInt();
        result=input/input1;
        return result;
      
    }
    public int Multiplication(){
        int result=1;
        System.out.print("How many numbers you want MULTIPLY:");
        int input=sc.nextInt();
        System.out.println("Enter the values you want to MULTIPLY:");
        for(int i=0;i<input;i++){
        result*=sc.nextInt();
        }
        return result;
    }
    
}