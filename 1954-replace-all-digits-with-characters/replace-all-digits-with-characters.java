class Solution {
    public String replaceDigits(String s) {
          String j=""+s.charAt(0);
          int l=s.length()-1;
          for(int i=1;i<=l;i++){
            if(i%2==0)
                j+=s.charAt(i);
                else
                j+=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
          }
          return j;
    }
}