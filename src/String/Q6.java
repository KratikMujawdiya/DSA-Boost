package String;

import java.util.Arrays;
import java.util.HashSet;

public class Q6 {
    public static void findFrequency(String s){

        //------------->Brute force approach

        /* int count;
        HashSet<Character>set=new HashSet<>();
        for(int i=0; i<s.length(); i++){
            count=0;
            for(int j=0; j<s.length(); j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                }
            }
            if(set.add(s.charAt(i))){
                System.out.println("Frequency of "+s.charAt(i)+"="+count);
            }
        } */

        //Time Complexity:O(N2)
        //Space Complexity:O(N)

        //----------------->Optimized approach

        int freq1[]=new int[26];
        int freq2[]=new int[26];
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z'){
                freq1[s.charAt(i)-'a']++;
            }
            else if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
                freq2[s.charAt(i)-'A']++;
            }
        }
        for(int i=0; i<freq1.length; i++){
            if(freq1[i]>0){
                System.out.println("Frequency of "+(char)(i+'a')+"="+freq1[i]);
            }
            if(freq2[i]>0){
                System.out.println("Frequency of "+(char)(i+'A')+"="+freq2[i]);
            }
        }
        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
       String s="communicationHABBA";
       findFrequency(s);
    }
}
