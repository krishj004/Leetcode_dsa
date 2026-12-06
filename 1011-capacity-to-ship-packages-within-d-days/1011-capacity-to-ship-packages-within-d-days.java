class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=weights[i];
        }
        int max=weights[0];
        for(int i=1;i<n;i++){
            max=Math.max(max,weights[i]);
        }
        int low =max;
        int high=sum;
        while(low<=high){
            int mid=low+(high-low)/2;
            int dayreq=findday(weights,mid);
            if(dayreq<=days)
            high=mid-1;
            else
            low=mid+1;
        }
        return low;
    }
    int findday(int[] weights,int cap){
        int days=1; int load=0;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>cap){
                days++;
                load=weights[i];
            }
            else
            load+=weights[i];
        }
        return days;
    }
}