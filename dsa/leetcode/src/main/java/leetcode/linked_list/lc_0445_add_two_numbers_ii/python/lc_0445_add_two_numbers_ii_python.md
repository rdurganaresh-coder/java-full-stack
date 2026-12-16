[← Back to Linked Lists](../../README.md)

# 🧩 #445 — Add Two Numbers II (Python)

## 📖 Problem Statement

You are given two **non-empty** linked lists representing two non-negative integers. The most significant digit comes first and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

**Example 1:**

![](../java/images/lc_0445_add_two_numbers_ii_img1.jpg)
    
    
    **Input:** l1 = [7,2,4,3], l2 = [5,6,4]
    **Output:** [7,8,0,7]
    

**Example 2:**
    
    
    **Input:** l1 = [2,4,3], l2 = [5,6,4]
    **Output:** [8,0,7]
    

**Example 3:**
    
    
    **Input:** l1 = [0], l2 = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in each linked list is in the range `[1, 100]`.
  * `0 <= Node.val <= 9`
  * It is guaranteed that the list represents a number that does not have leading zeros.



**Follow up:** Could you solve it without reversing the input lists?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0445_AddTwoNumbersIi_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0445_add_two_numbers_ii/Solution0445_AddTwoNumbersIi_Approach1_test.py) · [`Solution0445_AddTwoNumbersIi_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0445_add_two_numbers_ii/Solution0445_AddTwoNumbersIi_Approach2_test.py) · [`Solution0445_AddTwoNumbersIi_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0445_add_two_numbers_ii/Solution0445_AddTwoNumbersIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0445_AddTwoNumbersIi_Approach1.py`](./Solution0445_AddTwoNumbersIi_Approach1.py)

```python
class Solution0445_AddTwoNumbersIi_Approach1:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        prev = None
        temp = None
        while head:
            # Keep the next node
            temp = head.next
            # Reverse the link
            head.next = prev
            # Update the previous node and the current node.
            prev = head
            head = temp
        return prev

    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        r1 = self.reverseList(l1)
        r2 = self.reverseList(l2)

        total_sum = 0
        carry = 0
        ans = ListNode()
        while r1 or r2:
            if r1:
                total_sum += r1.val
                r1 = r1.next
            if r2:
                total_sum += r2.val
                r2 = r2.next

            ans.val = total_sum % 10
            carry = total_sum // 10
            head = ListNode(carry)
            head.next = ans
            ans = head
            total_sum = carry

        return ans.next if carry == 0 else ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0445_AddTwoNumbersIi_Approach2.py`](./Solution0445_AddTwoNumbersIi_Approach2.py)

```python
class Solution0445_AddTwoNumbersIi_Approach2:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        s1 = []
        s2 = []

        while l1:
            s1.append(l1.val)
            l1 = l1.next
        while l2:
            s2.append(l2.val)
            l2 = l2.next

        total_sum = 0
        carry = 0
        ans = ListNode()
        while s1 or s2:
            if s1:
                total_sum += s1.pop()
            if s2:
                total_sum += s2.pop()

            ans.val = total_sum % 10
            carry = total_sum // 10
            head = ListNode(carry)
            head.next = ans
            ans = head
            total_sum = carry

        return ans.next if carry == 0 else ans
```

### 🐍 Python 3: ✅ 🔥 0 ms Runtime Beats 100% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ | — [`Solution0445_AddTwoNumbersIi_Approach3.py`](./Solution0445_AddTwoNumbersIi_Approach3.py)

#### 📝 Explanation

**Intuition**

Instead of using stacks to reverse the order of digits for addition, we calculate the length of both lists and align their digits using recursion. This ensures the most significant digits are handled first, and the carry is propagated naturally through recursion.

---

**Approach**

1. **Recursive Digit Alignment**:
   - Calculate the lengths of both linked lists.
   - Recursively process the lists to align digits, starting from the most significant digit.
2. **Addition from Most Significant to Least Significant**:
   - Handle addition for the aligned digits.
   - Propagate the carry during the recursion's backtracking phase.
3. **Handle Carry After Recursion**:
   - If there’s a carry after all digits are processed, prepend a new node.

This approach avoids reversing the lists, making it unique and efficient while maintaining readability.

---

**Steps**

1. **Find Lengths**:
   - Traverse both linked lists to determine their lengths.
2. **Recursive Addition**:
   - Start from the most significant digits by aligning the longer list with the shorter one using padding.
   - Recursively add the corresponding nodes, propagating the carry during the return phase.
3. **Construct Result**:
   - Use recursion to construct the result in reverse order as recursion unwinds.
4. **Prepend Carry**:
   - If the final carry is non-zero, prepend it to the result.

---

**Time Complexity**

- **Time Complexity**: \(O(m + n)\), where \(m\) and \(n\) are the lengths of the two lists.
- **Space Complexity**: \(O(\max(m, n))\) for recursion stack.

---

**Code Implementations**

**Python Implementation**

---

**Java Implementation**

---

**C++ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/add-two-numbers-ii/solutions/6066144/)_

```python
class Solution0445_AddTwoNumbersIi_Approach3:
 def addTwoNumbers(self, l1: ListNode, l2: ListNode) -> ListNode:
  def get_length(node):
   length = 0
   while node:
    length += 1
    node = node.next
   return length
  def add_lists(node1, node2):
   if not node1:
    return None, 0
   next_node, carry = add_lists(node1.next, node2.next)
   total = node1.val + node2.val + carry
   return ListNode(total % 10, next_node), total // 10
  len1, len2 = get_length(l1), get_length(l2)
  while len1 < len2:
   l1 = ListNode(0, l1)
   len1 += 1
  while len2 < len1:
   l2 = ListNode(0, l2)
   len2 += 1
  result, carry = add_lists(l1, l2)
  if carry:
   result = ListNode(carry, result)
  return result
```
