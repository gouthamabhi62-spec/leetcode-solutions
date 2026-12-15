class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;
    }
    public void mergesort(int[] nums,int low,int high){
        int mid=low+(high-low)/2;
        if(low>=high){
            return;
        }
        mergesort(nums,low,mid);
        mergesort(nums,mid+1,high);
        merge(nums,low,mid,high);

    }
    public void merge(int [] nums,int low,int mid,int high){
        int temp[]=new int[high-low+1];
        int i=low;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=high){
            if(nums[i]<=nums[j]){
                temp[k]=nums[i];
                i++;

            }
            else{
                temp[k]=nums[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
temp[k]=nums[i];
                i++;
                k++;
        }
        while(j<=high){
            temp[k]=nums[j];
            j++;
            k++;
        }
        for(i=low,k=0;i<=high;i++,k++ ){
            nums[i]=temp[k];
        }
    }
}