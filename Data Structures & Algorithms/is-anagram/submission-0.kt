class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if(s.length != t.length) return false

        val map = HashMap<Char, Int>()
        s.forEach{ c ->
            map[c] = map.getOrDefault(c, 0) + 1
        }
        t.forEach{ c ->
            val occurency = map.getOrDefault(c, 0)
            if( occurency < 1) return false
            map[c] = occurency - 1
        }
        return true
    }
}
