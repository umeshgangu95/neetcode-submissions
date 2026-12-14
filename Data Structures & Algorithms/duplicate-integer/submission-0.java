class Solution {
    public boolean hasDuplicate(int[] nums) {
		Set<Integer> intSet = new HashSet<Integer>();
		for(int x : nums) {
			intSet.add(x);
		}
		
		if(nums.length != intSet.size()) {
			return true;
		}
		
		return false;
    }
}