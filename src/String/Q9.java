package String;

public class Q9 {
    public static void longestCommonPrefix(String strs[]){

        //prefix length<=shortest string length of given array

       int length=0;
       String s=strs[0];
       for(int i=1; i<strs.length; i++){
           if(strs[i].length()<s.length()){
               s=strs[i];
           }
       }
       StringBuilder sb=new StringBuilder();
       boolean ans=false;
       for(int i=0; i<s.length(); i++){
           sb.append(s.charAt(i));
           for(int j=0; j<strs.length; j++){
              if(!strs[j].startsWith(sb.toString())) {
                  ans=true;
              }
           }
           if(ans){
               sb.deleteCharAt(sb.length()-1);
           }
       }
        System.out.println(sb);

       /*Time Complexity:O(N*M2)=O(N)-inner for loop+O(M*M)->suppose M is shortest string in string's arr
         then outer loop take O(M) time and startWith also take O(M) in worst case when whole shortest string is prefix
         it's tc will be O(M2)
        */
       //Space Complexity:O(1)
    }
    public static void main(String[] args) {
       String strs[] = {"flower","flow","flight"};
       longestCommonPrefix(strs);
    }
}
