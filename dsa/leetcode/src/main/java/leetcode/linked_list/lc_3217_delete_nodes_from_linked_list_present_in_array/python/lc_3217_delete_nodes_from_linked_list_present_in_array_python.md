[← Back to Linked Lists](../../README.md)

# 🧩 #3217 — Delete Nodes From Linked List Present in Array (Python)

## 📖 Problem Statement

You are given an array of integers `nums` and the `head` of a linked list. Return the `head` of the modified linked list after **removing** all nodes from the linked list that have a value that exists in `nums`.

**Example 1:**

**Input:** nums = [1,2,3], head = [1,2,3,4,5]

**Output:** [4,5]

**Explanation:**

**![](../java/images/lc_3217_delete_nodes_from_linked_list_present_in_array_img1.png)**

Remove the nodes with values 1, 2, and 3.

**Example 2:**

**Input:** nums = [1], head = [1,2,1,2,1,2]

**Output:** [2,2,2]

**Explanation:**

![](../java/images/lc_3217_delete_nodes_from_linked_list_present_in_array_img2.png)

Remove the nodes with value 1.

**Example 3:**

**Input:** nums = [5], head = [1,2,3,4]

**Output:** [1,2,3,4]

**Explanation:**

**![](../java/images/lc_3217_delete_nodes_from_linked_list_present_in_array_img3.png)**

No node has value 5.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * All elements in `nums` are unique.
  * The number of nodes in the given list is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`
  * The input is generated such that there is at least one node in the linked list that has a value not present in `nums`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1_test.py`](../../../../../../test/python/linked_list/lc_3217_delete_nodes_from_linked_list_present_in_array/Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1_test.py) · [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2_test.py`](../../../../../../test/python/linked_list/lc_3217_delete_nodes_from_linked_list_present_in_array/Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1.py`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1.py)

```python
class Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1:
    def modifiedList(
        self, nums: List[int], head: Optional[ListNode]
    ) -> Optional[ListNode]:
        # Create a set for efficient lookup of values in nums
        values_to_remove = set(nums)

        # Handle the case where the head node needs to be removed
        while head and head.val in values_to_remove:
            head = head.next

        # If the list is empty after removing head nodes, return None
        if not head:
            return None

        # Iterate through the list, removing nodes with values in the set
        current = head
        while current.next:
            if current.next.val in values_to_remove:
                # Skip the next node by updating the pointer
                current.next = current.next.next
            else:
                # Move to the next node
                current = current.next

        return head
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 BEATS 100% 🔥 | 🌟 0 MS 🌟 | 🔥 POINTER 🔥 — [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2.py`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

The **idea is to remove all** nodes from the **linked list** whose values are present in the given nums `list`. Since searching in a `list` takes `O(n)` time, we **first convert nums into a set for** `O(1)` lookup. To handle **edge cases like removing the head node**, we use a `dummy` node pointing to the `head`. Then, we **traverse the** **linked list using a pointer and check if the next node’s value exists** in the `set`; if yes, we skip **that node by changing** `pointers`, otherwise we move ahead. **This ensures that we remove all unwanted nodes in one traversal** with `O(n)` time complexity.

**📜🔢 Approach**

`Step 1` **Convert the given list nums into a set named num_set for constant-time lookup.**

`Step 2` **Create a dummy node (dummy) pointing to the head of the linked list to simplify handling deletions at the head.**

`Step 3` **Initialize a pointer curr to dummy for traversal.**

`Step 4` **While curr.next exists**
- If `curr.next.val` is in `num_set`
    - skip **that node by updating**
    - `curr.next = curr.next.next`.
- Otherwise, **move** `curr` one step forward `curr = curr.next`.

`Step 5` **Return dummy.next, which represents the new head of the modified linked list.**

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

The **idea yeh hai ki remove karne hain saare** nodes from the **linked list** jinke values given nums `list` mein present hain. Kyuki searching `list` mein `O(n)` time leti hai, hum **pehle nums ko ek set mein convert karte hain** taaki lookup `O(1)` mein ho jaye. Edge cases jaise **head node remove karne ke liye**, hum ek `dummy` node use karte hain jo `head` ko point karti hai. Phir hum **linked list ko ek pointer se traverse karte hain aur check karte hain agar next node ka value exist karta hai** `set` mein; agar haan toh hum **us node ko skip kar dete hain pointers change karke**, warna aage badhte hain. **Yeh ensure karta hai ki hum saare unwanted nodes ek traversal mein remove kar lein** with `O(n)` time complexity.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Given list nums ko ek set mein convert karo jiska naam num_set hai, taaki constant-time lookup ho sake.**

`Step 2` **Ek dummy node (dummy) banao jo linked list ke head ko point kare, taaki head deletion ko handle karna easy ho jaye.**

`Step 3` **Ek pointer curr ko dummy par initialize karo traversal ke liye.**

`Step 4` **Jab tak curr.next exist karta hai**
- Agar `curr.next.val` `num_set` mein hai
    - toh **us node ko skip karo by updating**
    - `curr.next = curr.next.next`.
- Warna, **curr ko ek step aage badhao** `curr = curr.next`.

`Step 5` **Return karo dummy.next, jo modified linked list ka new head represent karta hai.**
**⏳📊 Complexity**

- **Time Complexity** : $$O(N + M)$$
- **Space Complexity** : $$O(M)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/solutions/7317654/)_

```python
# Definition for singly-linked list.
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2:
    def modifiedList(self, nums: list[int], head: ListNode) -> ListNode:
        # Step 1: Convert nums to a set for O(1) lookup
        num_set = set(nums)

        # Step 2: Create a dummy node pointing to head
        dummy = ListNode(0)
        dummy.next = head

        # Step 3: Use a pointer curr to traverse the list
        curr = dummy

        # Step 4: Traverse and remove nodes whose values are in num_set
        while curr.next:
            if curr.next.val in num_set:
                # Delete the node by skipping it
                curr.next = curr.next.next
            else:
                # Move to the next node
                curr = curr.next

        # Step 5: Return the modified list (skipping dummy node)
        return dummy.next
```
