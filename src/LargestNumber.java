public class LargestNumber {
    public static void main(String[] args){
        int a = 1;
        int b = -10;
        int c = 8;
        int d = 7;
        int largest = a;
        String var = "a";

    if(a > largest){
        largest = a;
        var ="a";
    }if(b>largest){
        largest = b;
        var = "b";
    }if(c>largest){
        largest = c;
        var = "c";

    }if(d>largest){
        largest = d;
        var = "d";
    }
    System.out.println("Largest Number is = " + largest);
    }
}
