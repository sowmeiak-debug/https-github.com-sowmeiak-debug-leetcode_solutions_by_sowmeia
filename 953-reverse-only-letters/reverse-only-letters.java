class Solution {
    public String reverseOnlyLetters(String s) {
       char [] arr=s.toCharArray();
       int l=arr.length-1;
       int n=0;
       while(n<l){
        if (!(arr[n]>='a' && arr[n]<='z' || arr[n]>='A' && arr[n]<='Z')){
            n++;
        }
       else  if(!(arr[l]>='a' && arr[l]<='z' || arr[l]>='A' && arr[l]<='Z')){
            l--;
        }
        else{
            char t=arr[n];
            arr[n]=arr[l];
            arr[l]=t;
            l--;
            n++;
        }
       }
       return new String(arr);
    }
}