[← Back to Linked Lists](../../README.md)

# 🧩 #86 — Partition List (Python)

## 📖 Problem Statement

Given the `head` of a linked list and a value `x`, partition it such that all nodes **less than** `x` come before nodes **greater than or equal** to `x`.

You should **preserve** the original relative order of the nodes in each of the two partitions.

**Example 1:**

![](../java/images/lc_0086_partition_list_img1.jpg)
    
    
    **Input:** head = [1,4,3,2,5,2], x = 3
    **Output:** [1,2,2,4,3,5]
    

**Example 2:**
    
    
    **Input:** head = [2,1], x = 2
    **Output:** [1,2]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 200]`.
  * `-100 <= Node.val <= 100`
  * `-200 <= x <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0086_PartitionList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0086_partition_list/Solution0086_PartitionList_Approach1_test.py) · [`Solution0086_PartitionList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0086_partition_list/Solution0086_PartitionList_Approach2_test.py) · [`Solution0086_PartitionList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0086_partition_list/Solution0086_PartitionList_Approach3_test.py)

### 🐍 Python 1: Video Solution — [`Solution0086_PartitionList_Approach1.py`](./Solution0086_PartitionList_Approach1.py)

#### 📝 Explanation

**Intuition**

Create a small list and a big list.

---

**Solution Video**

**Please upvote for this article.**

**Subscribe to my channel from here. I have 245 videos as of August 15th**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Initialization**:
   - Initialize two dummy nodes: `slist` and `blist`. These will serve as the heads of two separate lists, one for values less than `x` and the other for values greater than or equal to `x`.
   - Initialize two pointers `small` and `big` that initially point to the dummy nodes `slist` and `blist`, respectively.

2. **Traversing the Linked List**:
   - Start traversing the input linked list `head`.
   - In each iteration:
     - Check if the value of the current node `head.val` is less than `x`.
       - If true:
         - Connect the current node to the `small.next` and then move the `small` pointer to the newly added node. This effectively appends the current node to the smaller values list.
       - If false:
         - Connect the current node to the `big.next` and then move the `big` pointer to the newly added node. This effectively appends the current node to the larger values list.

3. **Finishing the Partition**:
   - Once the traversal is complete, the smaller values list ends with the last node appended to it (pointed to by the `small` pointer), and the larger values list ends with the last node appended to it (pointed to by the `big` pointer).

4. **Connecting Lists**:
   - Connect the tail of the smaller values list (`small.next`) to the head of the larger values list (`blist.next`), effectively merging the two lists.

5. **Finalizing the Larger Values List**:
   - Since the larger values list is now connected to the smaller values list, set the `next` pointer of the last node in the larger values list to `None` to prevent any potential circular references in the linked list.

6. **Returning the Result**:
   - Return the `next` node of the `slist` dummy node, which represents the head of the modified linked list where values less than `x` are on one side and values greater than or equal to `x` are on the other side.

The algorithm efficiently partitions the original linked list into two parts based on the given value `x`. Nodes with values less than `x` are placed on one side, and nodes with values greater than or equal to `x` are placed on the other side, maintaining the relative order of the nodes within each group. The algorithm uses two dummy nodes and two pointers to create and manage the partitioned lists.

**Complexity**

- Time complexity: O(n)
The code iterates through the entire linked list once to partition the nodes into two separate lists based on the value of x.

- Space complexity: O(1)
The code uses a constant amount of extra space for the two dummy nodes slist and blist, as well as for the small and big pointers. The additional space used does not scale with the input size (linked list length) but remains constant throughout the execution.

**Thank you for reading. Please upvote the article and don't forget to subscribe to my youtube channel!**

_Explanation source: [original post](https://leetcode.com/problems/partition-list/solutions/6750680/)_

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution0086_PartitionList_Approach1:
    def partition(self, head: Optional[ListNode], x: int) -> Optional[ListNode]:

        slist, blist = ListNode(), ListNode()
        small, big = slist, blist # dummy lists

        while head:
            if head.val < x:
                small.next = head
                small = small.next
            else:
                big.next = head
                big = big.next

            head = head.next

        small.next = blist.next
        big.next = None # prevent linked list circle

        return slist.next
```

### 🐍 Python 2: [Beats 100%🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0086_PartitionList_Approach2.py`](./Solution0086_PartitionList_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks us to rearrange a linked list such that all nodes with values less than `x` come before nodes with values greater than or equal to `x`, while preserving the original **relative order** of the nodes.

The most intuitive way to solve this is to think of it as sorting items into two separate bins:

1. **Bin A (Less):** For all nodes with `val < x`.
2. **Bin B (Greater/Equal):** For all nodes with `val >= x`.

By traversing the original list once and attaching each node to its respective bin, we can simply stitch the two bins together at the end.

---

**🚀 Approach**

1. **Dummy Nodes:** Create two dummy nodes, `lessDummy` and `greaterDummy`. These act as placeholders to make it easier to append nodes without checking if the lists are empty.
2. **Pointers:** Initialize `less` and `greater` pointers to track the current tail of each list.
3. **Traverse and Split:** * Iterate through the original list.
* If `head.val < x`, attach the node to the `less` list.
* Otherwise, attach it to the `greater` list.
* Move the corresponding tail pointer forward.

4. **Terminate & Connect:**
* **Crucial Step:** Set `greater.next = null`. This prevents potential cycles in the linked list, as the last node of the greater list might still be pointing to a node that was moved to the "less" list.
* Connect the end of the `less` list to the start of the `greater` list (`greaterDummy.next`).

5. **Return:** Return `lessDummy.next`.

---

**📈 Complexity**

* **Time complexity:** *`O(N)`* — We perform a single pass through the linked list where  is the number of nodes.
* **Space complexity:** *`O(1)`* — We are not creating new nodes (the original nodes are just re-linked), and we only use a constant amount of extra pointer variables.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/partition-list/solutions/7578214/)_

```python
class Solution0086_PartitionList_Approach2:
    def partition(self, head: Optional[ListNode], x: int) -> Optional[ListNode]:
        less_dummy = ListNode(0)
        greater_dummy = ListNode(0)

        less = less_dummy
        greater = greater_dummy

        while head:
            if head.val < x:
                less.next = head
                less = less.next
            else:
                greater.next = head
                greater = greater.next
            head = head.next

        greater.next = None
        less.next = greater_dummy.next

        return less_dummy.next
```

### 🐍 Python 3: Python3    ||   14 lines, w/ explanation     ||     T/S: 93% / 99% — [`Solution0086_PartitionList_Approach3.py`](./Solution0086_PartitionList_Approach3.py)

#### 📝 Explanation

Here's a linked list with k for the sake of example:

Here's the plan:
1. We initialize two linked lists, one for each node for which `node.val` is less than `k` and another for each node for which `node.val` is not less than `k`.

1. We traverse the given linked list, and append each node to its appropriate  `more` or `less` list. In our example,

3. We attach more to less. In our example,

4. We return joined list

[https://leetcode.com/problems/partition-list/submissions/1021575874/](https://leetcode.com/problems/partition-list/submissions/1021575874/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ the number of nodes in the list`.
'''

_Explanation source: [original post](https://leetcode.com/problems/partition-list/solutions/2315339/)_

```python
class Solution0086_PartitionList_Approach3:    
    def partition(self, head: ListNode, k: int) -> ListNode:

        if not head: return None           
        less, more = ListNode(), ListNode()         # <-- 1
        lNode, mNode = less, more

        while head :                                # <-- 2                 
            if head.val < k :
                lNode.next = head
                lNode = lNode.next
            else:
                mNode.next = head
                mNode = mNode.next
            head=head.next

        lNode.next, mNode.next = more.next, None    # <-- 3

        return less.next                            # <-- 4
```
