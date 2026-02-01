import java.util.Scanner;
public class calculategrade{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the marks=");
        int a=sc.nextInt();
        if(a>100){
            System.out.println("O");
        }
        if(a>=75){
            System.out.println("A+");
        }
        else{
            System.out.println("D");
        }

    }

} 
    
