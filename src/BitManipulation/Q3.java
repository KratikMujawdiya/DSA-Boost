package BitManipulation;

public class Q3 {
    public static void swap(int a,int b){
        a=a^b;
        b=a^b;//(a^b)^b=a
        a=a^b;//(a^b)^a=b
        System.out.println("After sorting a="+a+" b="+b);
    }
    public static void main(String[] args) {
        int a=5,b=7;
        System.out.println("Before sorting a="+a+" b="+b);
        swap(a,b);
    }
}
