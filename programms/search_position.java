public class search_position {
    public int searchInsert(int[] nums, int target) {
        int index=0;
        for(int i=0; i>nums.length; i++) {
                System.out.println(nums[i]);
                index++;
            }
        return index; 
        }
    public static void main(String [] args) {
        int nums[]= {1,3,5,6};
        search_position sear =new search_position();
        sear.searchInsert(nums,5);

    }

    
}
