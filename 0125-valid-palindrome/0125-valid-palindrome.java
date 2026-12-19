class Solution {
    public boolean Check(int i, int j,String s){

        int len = j-i+1;
        if(len==1||len==0){
          return true;
        }

        boolean pres= false;
        if(s.charAt(i)==s.charAt(j)){
            pres=true;
        }

        return pres && Check(i+1, j-1,s);
    }
    public boolean isPalindrome(String s) {
          s=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
           int i=0;
            int j=s.length();
           return  Check(i,j-1,s);
        
    }
}