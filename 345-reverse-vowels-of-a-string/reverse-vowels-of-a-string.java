class Solution {
    public String reverseVowels(String s) {
       char[] arr=s.toCharArray();
       int i=0;
       int j=arr.length-1;
       String isvowel="aeiouAEIOU";
       while(i<j){
        while(i<j){
            char ch=arr[i];
            if(isvowel.indexOf(ch)!=-1)
             break;
            i++;
        }
        while(i<j){
            char ch=arr[j];
            if(isvowel.indexOf(ch)!=-1)
             break;
            j--;
        }
        if(i<j){
        char tem=arr[i];
        arr[i]=arr[j];
        arr[j]=tem;
        i++;
        j--;
        }
       }
       return new String(arr); 
    }
}