class Solution {
    public int hammingWeight(int n) {
        String res="";
        int count=0;
        while(n>0){
            if(n%2==1){
                res =res+1;
                count++;
            }
            else{
                res = res+0;
            }
            n=n/2;

        }
    //    String reversed = new StringBuilder(res).reverse().toString();
    //      for(int i=0;i<reversed.length();i++){
    //         if(reversed.charAt(1)){
    //             count++;
    //         }
    //      }
       return count;
    }
}