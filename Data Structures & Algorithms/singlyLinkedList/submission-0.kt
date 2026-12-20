class ListNode(var value: Int, var next: ListNode? = null)

class LinkedList {
    private val head: ListNode = ListNode(-1) // dummy
    private var tail: ListNode = head

    fun get(index: Int): Int {
        var curr = head.next
        var i = 0
        while (curr != null){
            if(i == index){
                return curr.value
            }
            i++
            curr = curr.next
        }
        return -1

    }

    fun insertHead(value: Int) {
        val newNode = ListNode(value)
        newNode.next = head.next
        head.next = newNode
        if( newNode.next == null){
            tail = newNode
        }
    }

    fun insertTail(value: Int) {
        tail.next = ListNode(value)
        tail = tail.next!!
    }

    fun remove(index: Int): Boolean {
        var i = 0
        var curr: ListNode? = head
        while( i < index && curr != null){
            i++
            curr = curr.next
        }

        if(curr != null && curr.next != null){
            if(curr.next == tail){
                tail = curr
            }
            curr.next = curr.next?.next
            return true
        }
        return false
    }

    fun getValues(): List<Int> {
        val result = mutableListOf<Int>()
        var curr = head.next

        while (curr != null){
            result.add(curr.value)
            curr = curr.next
        }
        return result
    }
}
