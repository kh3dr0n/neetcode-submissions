class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val seen = HashSet<Int>()
        for(i in nums){
            if(!seen.add(i)){
                return true
            }
        }
        return false
    }
}
