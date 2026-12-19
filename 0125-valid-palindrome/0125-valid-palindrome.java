class Solution {
    public boolean isPalindrome(String s) {
         s= s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();

         int len= s.length();
         int left=0;
         int right=len-1;
         boolean res=true;

         while( left<=right){
            if(s.charAt(right)!=s.charAt(left)){
                res=false;
                break;
            }
            right--;
            left++;
         }

         return res;
        
    }
}