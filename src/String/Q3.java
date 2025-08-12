package String;

import java.util.Arrays;

public class Q3 {
    public static boolean isAnagram(String s, String t){

        //-------------->Brute force approach

        /* char ch1[]=s.toCharArray();//O(N) tc
        char ch2[]=t.toCharArray();//O(N) tc
        Arrays.sort(ch1);//O(NlogN) tc
        Arrays.sort(ch2);//O(NlogN) tc
        for(int i=0; i<ch1.length; i++){//O(N) tc
            if(ch1[i]!=ch2[i]){
                return false;
            }
        }
        return true;*/

        //Time Complexity:O(NlogN);=o(N)+O(N)+O(NlogN)+O(NlogN)+O(N)
        //Space Complexity:O(N);ch1->O(N)+ch2->O(N)

        //-------------->Optimized approach

        if(s.length()!=t.length()){
            return false;
        }
        int freq1[]=new int[26];
        for(int i=0; i<s.length(); i++){
            freq1[s.charAt(i)-'a']++;
            freq1[t.charAt(i)-'a']--;
        }
        for(int i=0; i<freq1.length; i++){
           if(freq1[i]!=0){
               return false;
           }
        }
        return true;

        //Time Complexity:O(N);
        //Space Complexity:O(1);
    }
    public static void main(String[] args) {
        String s="anagram", t="nagaram";
        boolean ans=isAnagram(s,t);
        System.out.println(ans);
    }
}
