class Solution {
    public boolean isPalindrome(String s) {
       int i=0;
       int l=s.length()-1;
       s=s.toLowerCase();
       while(i<l){
        char ch1=s.charAt(i);
        char ch2=s.charAt(l);
        if(!(ch1>='a'&& ch1<='z' || ch1>='0' && ch1<='9'))
        i++;
        else if(!(ch2>='a'&& ch2<='z' || ch2>='0' && ch2<='9'))
        l--;
        else if(ch1!=ch2)
        return false;
        else{
            i++;
            l--;
        }
       }
       return true;
    }
}