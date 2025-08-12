package String;

public class Q8 {
    public static String reverseWords(String s) {

        //------------->Optimized approach

        String arr[]=s.trim().split(" ");
        StringBuilder sb=new StringBuilder();
        for(int i=arr.length-1; i>=0; i--){
            if(arr[i].length()>0){
                sb.append(arr[i]+" ");
            }
        }
        //sb.deleteCharAt(sb.length()-1);
        return sb.substring(0,sb.length()-1).toString();
        //Time Complexity:O(N):-trim()->O(N)+split()->O(N)+Iterate->O(k) because k words+append->o(N)+substring()->O(N)
        //Space Complexity:O(N):-arr->O(N) in worst case+sb->O(N)+output string->O(N)
    }
    public static void main(String[] args) {
        String s = "a good   example";
        String ans=reverseWords(s);
        System.out.println(ans);
    }
}
