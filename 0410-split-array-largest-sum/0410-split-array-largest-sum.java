class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            low=Math.max(low,nums[i]);
        }
       int  high=sum;
       int ans = sum;

       while(low<=high){
        int mid = (low+high)/2;

        int count =countOfStudents(nums,mid);
        if(count <= k){
            ans=mid;
            high=mid-1;

       }else{
        low=mid+1;
       }
       }
       return low;
    }
    public int countOfStudents(int nums[],int pages){
        int students=1;
        int pagesStudent=0;
        for(int i=0;i<nums.length;i++){
            if(pagesStudent + nums[i] <=pages){
                pagesStudent += nums[i];
            }
            else{
                students++;
                pagesStudent=nums[i];
            }
           
        }
         return students;
    }
}