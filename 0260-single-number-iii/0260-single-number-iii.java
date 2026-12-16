class Solution {
    public int[] singleNumber(int[] nums) {
        int num;
        int[] arr=new int[2];
        int count=0;
        int countIndex = 0;
        for(int i=0;i<nums.length;i++){
            num=nums[i];
            for(int j=0;j<nums.length;j++){
                if(nums[j]==num){
                    count++;
                }
            }
            if(count==1){
                arr[countIndex++]=num;
            }
            count=0;
        }
        return arr;
    }
}