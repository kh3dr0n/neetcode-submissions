class Deque {


    class Node(var value: Int){
        var next: Node? = null
        var prev: Node? = null
    }

    private val dummyHead: Node = Node(0)
    private val dummyTail: Node = Node(0)

    init {
        dummyHead.next = dummyTail
        dummyTail.prev = dummyHead
    }

    fun isEmpty(): Boolean {
        return dummyHead.next == dummyTail
    }

    fun append(value: Int) {
        val newNode = Node(value)
        newNode.prev = dummyTail.prev
        newNode.next = dummyTail
        dummyTail.prev?.next = newNode
        dummyTail.prev = newNode
    }

    fun appendleft(value: Int) {
        val newNode = Node(value)
        newNode.next = dummyHead.next
        newNode.prev = dummyHead
        dummyHead.next?.prev = newNode
        dummyHead.next = newNode
    }

    fun pop(): Int {
        if (isEmpty()) {
            return -1
        }
        val targetNode = dummyTail.prev!!
        val prevNode = targetNode.prev!!
        val value = targetNode.value

        dummyTail.prev = prevNode
        prevNode.next = dummyTail

        return value
    }

    fun popleft(): Int {
        if (isEmpty()) {
            return -1
        }
        val targetNode = dummyHead.next!!
        val nextNode = targetNode.next!!
        val value = targetNode.value

        dummyHead.next = nextNode
        nextNode.prev = dummyHead

        return value
    }
}
