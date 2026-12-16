[← Back to Linked Lists](../../README.md)

# 🧩 #1290 — Convert Binary Number in a Linked List to Integer (Python)

## 📖 Problem Statement

Given `head` which is a reference node to a singly-linked list. The value of each node in the linked list is either `0` or `1`. The linked list holds the binary representation of a number.

Return the _decimal value_ of the number in the linked list.

The **most significant bit** is at the head of the linked list.

**Example 1:**

![](../java/images/lc_1290_convert_binary_number_in_a_linked_list_to_integer_img1.png)
    
    
    **Input:** head = [1,0,1]
    **Output:** 5
    **Explanation:** (101) in base 2 = (5) in base 10
    

**Example 2:**
    
    
    **Input:** head = [0]
    **Output:** 0
    

**Constraints:**

  * The Linked List is not empty.
  * Number of nodes will not exceed `30`.
  * Each node's value is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1290_convert_binary_number_in_a_linked_list_to_integer/Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1_test.py) · [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1290_convert_binary_number_in_a_linked_list_to_integer/Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2_test.py)

### 🐍 Python 1: Linked List with MSBF->1-liner|beats 100% — [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1.py`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very easy.
1st approach is iterative which is standard.
2nd approach is recursive which is written in 1-line.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use  a single loop to solve

2. the recursive version adds an extra parameter `int ans=0` for default to make a 1-line C++/Python codes.
3. Python codes are also made.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
recursion: $O(n)$
**Code|C++, Py3 0ms**

**recursive 1-liner|C++ Py3 0ms**

**Linked List is very standard for the learn stuff in Data Structure**

Although the most languages provide the corresponding libary for single linked list, one should learn it from scatch by self like in LC custom class(struct). I learnt this stuff with C implementation.
[[86. Partition List](https://leetcode.com/problems/partition-list/solutions/3910854/c-c-linked-lists-with-explanation/) Please turn on the english subtitles]

_Explanation source: [original post](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/solutions/6955202/)_

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1:
    def getDecimalValue(self, head: Optional[ListNode]) -> int:
        ans, curr=0, head
        while curr:
            ans=(ans<<1)+curr.val
            curr=curr.next
        return ans
```

### 🐍 Python 2: Your Normal Intuitive Code || Binary Basics + Diagram Dry Run, Beats 100% — [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2.py`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2.py)

#### 📝 Explanation

**Video Explanation**

[ Video is in Hindi, But English Audio will be available from setting in few hours ]

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

>
<details>
<summary><b>Question Explanation</b> (click)</summary>

</details>

>
<details>
<summary><b>Basics</b> (click)</summary>

</details>

>

<details>
<summary><b>What we Will Do ? Algorithm</b> (click)</summary>

</details>

>

<details>
<summary><b>Dry Run</b> (click)</summary>

</details>

>

**Visualizing...**

> Time complexity: `O( 32 * 2 ) = O( 1 )` Space complexity: `O( 1 )`

>
<details>
<summary><b>Optimizing + Dry Run</b> (click)</summary>

</details>

>

> Time complexity: `O( 32 ) = O( 1 )` Space complexity: `O( 1 )`

_Explanation source: [original post](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/solutions/6955544/)_

```python
class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2:
    def getDecimalValue(self, head: ListNode) -> int:
        num = 0
        length = 0

        tmp = head
        while tmp:
            length += 1
            tmp = tmp.next

        tmp = head
        while tmp:
            length -= 1
            if tmp.val == 1:
                num += (1 << length)
            tmp = tmp.next

        return num
```
