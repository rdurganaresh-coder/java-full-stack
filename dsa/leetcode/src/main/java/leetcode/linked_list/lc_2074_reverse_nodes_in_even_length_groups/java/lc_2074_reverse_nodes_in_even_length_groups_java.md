<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2074 — Reverse Nodes in Even Length Groups

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2074** | 🟡 Medium | Linked List | [`Solution2074_ReverseNodesInEvenLengthGroups_Approach1.java`](./Solution2074_ReverseNodesInEvenLengthGroups_Approach1.java) · [`Solution2074_ReverseNodesInEvenLengthGroups_Approach2.java`](./Solution2074_ReverseNodesInEvenLengthGroups_Approach2.java) | [Open Problem](https://leetcode.com/problems/reverse-nodes-in-even-length-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list.

The nodes in the linked list are **sequentially** assigned to **non-empty** groups whose lengths form the sequence of the natural numbers (`1, 2, 3, 4, ...`). The **length** of a group is the number of nodes assigned to it. In other words,

  * The `1^st` node is assigned to the first group.
  * The `2^nd` and the `3^rd` nodes are assigned to the second group.
  * The `4^th`, `5^th`, and `6^th` nodes are assigned to the third group, and so on.



Note that the length of the last group may be less than or equal to `1 + the length of the second to last group`.

**Reverse** the nodes in each group with an **even** length, and return _the_ `head` _of the modified linked list_.

**Example 1:**

![](./images/lc_2074_reverse_nodes_in_even_length_groups_img1.png)
    
    
    **Input:** head = [5,2,6,3,9,1,7,3,8,4]
    **Output:** [5,6,2,3,9,1,4,8,3,7]
    **Explanation:**
    - The length of the first group is 1, which is odd, hence no reversal occurs.
    - The length of the second group is 2, which is even, hence the nodes are reversed.
    - The length of the third group is 3, which is odd, hence no reversal occurs.
    - The length of the last group is 4, which is even, hence the nodes are reversed.
    

**Example 2:**

![](./images/lc_2074_reverse_nodes_in_even_length_groups_img2.png)
    
    
    **Input:** head = [1,1,0,6]
    **Output:** [1,0,1,6]
    **Explanation:**
    - The length of the first group is 1. No reversal occurs.
    - The length of the second group is 2. The nodes are reversed.
    - The length of the last group is 1. No reversal occurs.
    

**Example 3:**

![](./images/lc_2074_reverse_nodes_in_even_length_groups_img3.png)
    
    
    **Input:** head = [1,1,0,6,5]
    **Output:** [1,0,1,5,6]
    **Explanation:**
    - The length of the first group is 1. No reversal occurs.
    - The length of the second group is 2. The nodes are reversed.
    - The length of the last group is 2. The nodes are reversed.
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 10^5]`.
  * `0 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Beginner Friendly: Simple Slow and Fast Pointer Approach — [`Solution2074_ReverseNodesInEvenLengthGroups_Approach1.java`](./Solution2074_ReverseNodesInEvenLengthGroups_Approach1.java)

#### 📝 Explanation

My approach is completely different then the exisiting ones. So it might be difficult to understand initially but this solution beats the existing solution 100% in memory and 97% in time complexity. Read completely and understand each component(This will take time, but its worth every second).

**Intuition**

Think of the linked list as a line of guests standing in groups of increasing size (first group has 1 guest, second group has 2, third has 3, and so on). Now, if a group has an even number of guests, we make them turn around (reverse the group). If the group size is odd, we let them stay as they are. At the end, the entire lineup reflects this “reverse-if-even” rule.

**Approach**

We start by using two pointers (slow and fast) to keep track of the beginning and end of each group, while grp keeps track of the current group size.
For each group, we move fast forward by the group size (grp) to identify the segment.
If fast reaches the end of the list early, we count how many nodes are left. If the remaining count is even, we reverse that part of the list.
For normal groups:
If the group size is even, we detach the segment and reverse it, then reconnect it to the list.
If the group size is odd, we leave it untouched.
Finally, we continue until the entire list is processed and return the modified head.

**Time Complexity**

We traverse each node once while grouping and may reverse each group once. Both grouping and reversing are O(m), where m is the number of nodes in the linked list. Hence, the total time complexity is O(m).

**Space Complexity**

Reversals are done in-place using a few pointers. No extra data structures are needed. Therefore, the space complexity is O(1).

_Explanation source: [original post](https://leetcode.com/problems/reverse-nodes-in-even-length-groups/solutions/7244325/)_

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class Solution2074_ReverseNodesInEvenLengthGroups_Approach1 {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode dummy=new ListNode(0,head);
        ListNode slow=dummy;
        ListNode fast=dummy;
        int grp=1;
        while(fast!=null){
            int i=grp;
            while(fast!=null && i>0){
                fast=fast.next;
                i--;
            }
            if(fast==null && slow!=null){
                ListNode reverse_head=slow.next;
                ListNode before_reverse_head=slow;

                int count = 0;
                ListNode temp = reverse_head;
                while (temp != null) {
                    temp = temp.next;
                    count++;
                }
                
                if (count % 2 == 0) {
                    ListNode curr=reverse_head;
                    ListNode nt=null;
                    ListNode prev=null;
                    while(curr!=null){
                        nt=curr.next;
                        curr.next=prev;
                        prev=curr;
                        curr=nt;
                    }
                    before_reverse_head.next=prev;
                    // reverse_head.next = null;
                }
                break;
            }
            if( (slow.next!=fast && fast!=null) && grp%2==0){
                ListNode reverse_head=slow.next;
                ListNode reverse_tail=fast;
                
                ListNode before_reverse_head=slow;
                ListNode after_reverse_tail=fast.next;
                slow.next=null;
                fast.next=null;
                
                // reverse_node(reverse_head,reverse_tail);
                ListNode curr=reverse_head;
                ListNode nt=null;
                ListNode prev=null;
                while(curr!=null){
                    nt=curr.next;
                    curr.next=prev;
                    prev=curr;
                    curr=nt;
                }

                before_reverse_head.next=prev;
                reverse_head.next=after_reverse_tail;
                slow=reverse_head;
                fast=reverse_head;
            }
            else{
                slow=fast;
            }
            
            // fast=fast.next;
            grp++;
        }
        
        return dummy.next;
    }
}
```

### 💡 Approach 2: Even length — [`Solution2074_ReverseNodesInEvenLengthGroups_Approach2.java`](./Solution2074_ReverseNodesInEvenLengthGroups_Approach2.java)

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class Solution2074_ReverseNodesInEvenLengthGroups_Approach2 {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode dummy=new ListNode(0,head);
        ListNode prevgroupEnd=dummy;
        ListNode groupStart=dummy.next;
        int grouplen=1;
        while(groupStart!=null){
            int count=1;
            ListNode groupEnd=groupStart;
            while(count<grouplen && groupEnd.next!=null){
                count++;
                groupEnd=groupEnd.next;
            }
            if( count%2==0){
                ListNode nextGroupStart=groupEnd.next;
                prevgroupEnd.next=reverse(groupStart,groupEnd);
                groupStart.next=nextGroupStart;
                prevgroupEnd=groupStart;
                groupStart=nextGroupStart;
            }
            else{
                prevgroupEnd=groupEnd;
                groupStart=groupEnd.next;

            }
            grouplen++;
        }
          return dummy.next;
        
    }
    static ListNode reverse (ListNode start,ListNode end){
        ListNode prev=null;
        ListNode temp=start;
        while(prev!=end){
              ListNode t=temp.next;
              temp.next=prev;
              prev=temp;
              temp=t;
        }
        return prev;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2074_ReverseNodesInEvenLengthGroups_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2074_reverse_nodes_in_even_length_groups/java/Solution2074_ReverseNodesInEvenLengthGroups_Approach1Test.java)
- [`Solution2074_ReverseNodesInEvenLengthGroups_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2074_reverse_nodes_in_even_length_groups/java/Solution2074_ReverseNodesInEvenLengthGroups_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
