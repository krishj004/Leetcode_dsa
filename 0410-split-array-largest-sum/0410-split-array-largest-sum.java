class Solution {
    public int splitArray(int[] nums, int k) {
        return findpages(nums,nums.length,k);
    }
    public int findpages(int[] nums,int n, int m){
        if(n<m) return -1;
        int max=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int sum=0;
        for(int a:nums){
            sum+=a;
        }
        int low=max;
        int high=sum;
        while(low<=high){
            int mid=low+(high-low)/2;
            int students=studentload(nums,mid);
            if(students>m)
            low=mid+1;
            else high=mid-1;
        }
        return low;
    }
    public int studentload(int[] nums,int page){
        int students=1;
        int load=0;
        for(int i=0;i<nums.length;i++){
            if(load+nums[i]<=page){
                load+=nums[i];
            }
            else{
                load=nums[i];
                students++;
            }
        }
        return students;
    }
}