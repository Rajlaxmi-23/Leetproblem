class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n= weights.length;

        int low=0,high=0;
        for(int i=0;i<n;i++){
            low=Math.max(low,weights[i]);
            high+=weights[i];
        }
        while(low<=high){
            int mid=(low+high)/2;
            int requiredDays=FindDays(weights,mid);
            if(requiredDays <= days){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }

    public int FindDays(int weights[],int cap){
        int days=1;
        int load=0;
        for(int i=0;i<=weights.length-1;i++){
            if(load+weights[i] > cap){
                days=days+1;
                load=weights[i];
            }else{
                load+=weights[i];
            }
        }
        return days;
    }
}