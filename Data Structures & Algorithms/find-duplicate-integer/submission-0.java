class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int result = 0;
        for(int i : nums) {
            if(set.contains(i)) {
                result = i;
                break;
            };
            set.add(i);
        }
        return result;
    }
}
