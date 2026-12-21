class Solution {
    public int search(int[] nums, int target) {
       ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            list.add(nums[i]);
        }
        return list.indexOf(target);
    }
}
