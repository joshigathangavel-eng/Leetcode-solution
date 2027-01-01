class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int max=-1;
        int a[]=new int[n];
        if(n==0||n==1){
            a[0]=-1;
            return a;
        }
        for(int i=n-1;i>0;i--){
            if(arr[i]>max){
               max=arr[i];
            }
            a[i-1]=max;
            a[n-1]=-1;
        }
        return a;
    }
}