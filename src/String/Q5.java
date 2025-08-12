package String;

public class Q5 {
    public static String compressString(String s){

        //--------------->Brute force approach

        /* int count;
        String str="";
        for(int i=0; i<s.length(); i++){
            count=0;
            for(int j=0; j<s.length(); j++){
               if(s.charAt(i)==s.charAt(j)){
                   count++;
               }
            }
            if(!str.contains(s.charAt(i)+"")){
                str=str+s.charAt(i)+count;
            }
        }
        return str;*/

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

        //---------------->Optimized approach

        int freq[]=new int[26];
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }
        s="";
        for(int i=0; i<freq.length; i++){
            if(freq[i]>0){
                s=s+(char)(i+'a')+freq[i];
            }
        }
        return s;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        String s="aaabbcccdd";
        String ans=compressString(s);
        System.out.println(ans);
    }
}
