

public class test {
    private static  int x=1;
    private static  int y=2;
    private static int sum=0;
    public static void fuckme(){
        sum=x*y;
        
    }
    public static int mfuckme(int i, int j){
        return i*j;    
    }
    public static void main(String [] args){
        System.out.println("hello world");
        System.out.println("1*2: " + mfuckme(1,2));
        System.out.println("sum="+sum);
        fuckme();
        System.out.println("sum after fuckme="+sum);
    }
}