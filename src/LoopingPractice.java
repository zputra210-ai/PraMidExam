public class LoopingPractice {
    public static void main(String[] args) throws Exception{
        int a = 4;
        int result = 6;

        System.out.print("\n" + result + " ");
    for(int b = -5; b>= -9; b--){
            result += a;
            System.out.print(result + " ");
            result += b;
            System.out.print(result + " ");  
            a += 2;
            b -= 1;
        }
    }
}
