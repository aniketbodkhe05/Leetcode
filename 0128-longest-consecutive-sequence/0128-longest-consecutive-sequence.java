class Solution {

    // public boolean ls(int[] nums,int n){
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]==n){
    //             return true;
    //         }
    //     }
    //     return false;
    // }
    public int longestConsecutive(int[] nums) {
        //  int max=0;
        // for(int i=0;i<nums.length;i++){
        //   int n=nums[i];
        //     int count = 1;
        //    while(ls(nums,n+1)){
        //     n=n+1;
        //     count++;
        //    }
        //    max=Math.max(count,max);
        // }
        // return max;
        // if (nums.length == 0) {
        //     return 0;
        // }
        // Arrays.sort(nums);
        // int count = 0;
        // int smallest = Integer.MIN_VALUE;
        // int longest = 1;

        // for (int i = 0; i < nums.length; i++) {
        //     if (nums[i]-1 == smallest) {
        //         count++;
        //         smallest = nums[i];
        //     } else if (nums[i] != smallest) {
        //         count = 1;
        //         smallest = nums[i];
        //     }
        //     longest = Math.max(longest, count);
        // }
        // return longest;

        int n= nums.length;
        if(n==0){
            return 0;
        }

        int longest=1;

        HashSet<Integer> s1= new HashSet<>();
        for(int i=0;i<n;i++){
            s1.add(nums[i]);
        }

        for(int x: s1){
            if(!s1.contains(x-1)){
                int cnt=1;
                int c=x;

                while(s1.contains(c+1)){
                    c=c+1;
                    cnt=cnt+1;
                }

                longest=Math.max(longest,cnt);
            }
        }
        return longest;
    }
}