import java.util.Scanner;
public class AgeGroup{
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Input Age: ");
    int InputAge = scanner.nextInt();

    if(InputAge > 60){
        System.out.print("Old");
    }else if(InputAge >= 20 && InputAge<= 59){
        System.out.print("Adult");
    }else if(InputAge >= 13 && InputAge<= 19){
        System.out.print("Teen");
    }else if(InputAge >= 0 && InputAge <= 12){
        System.out.print("Child");}
    else{System.out.print("Never Born");}

    scanner.close();
    } 
}