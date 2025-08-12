package String;

public class Q11 {
    public static String addStrings(String num1, String num2) {
        StringBuilder ans=new StringBuilder();
        int i=num1.length()-1,j=num2.length()-1;
        int sum,carry=0;
        while(i>=0||j>=0){
            sum=carry;
            if(i>=0){
                sum=sum+num1.charAt(i)-48;
                i--;
            }
            if(j>=0){
                sum=sum+num2.charAt(j)-48;
                j--;
            }
            ans.append(sum%10);
            carry=sum/10;
        }
        if(carry!=0){
            ans.append(carry);
        }
        return ans.reverse().toString();

        //Time Complexity:O(max(m,n)) where m=num1.length(), n=num2.length()
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        String num1 = "456", num2 = "77";
        String ans=addStrings(num1,num2);
        System.out.println(ans);
    }
}
