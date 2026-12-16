<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2932 — Maximum Strong Pair XOR I

### *Trees & Tries · Array, Hash Table, Bit Manipulation, Trie, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2932** | 🟢 Easy | Array, Hash Table, Bit Manipulation, Trie, Sliding Window | [`Solution2932_MaximumStrongPairXorI_Approach1.java`](./Solution2932_MaximumStrongPairXorI_Approach1.java) · [`Solution2932_MaximumStrongPairXorI_Approach2.java`](./Solution2932_MaximumStrongPairXorI_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-strong-pair-xor-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A pair of integers `x` and `y` is called a **strong** pair if it satisfies the condition:

  * `|x - y| <= min(x, y)`



You need to select two integers from `nums` such that they form a strong pair and their bitwise `XOR` is the **maximum** among all strong pairs in the array.

Return _the**maximum** _`XOR` _value out of all possible strong pairs in the array_ `nums`.

**Note** that you can pick the same integer twice to form a pair.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 7
    **Explanation:** There are 11 strong pairs in the array nums: (1, 1), (1, 2), (2, 2), (2, 3), (2, 4), (3, 3), (3, 4), (3, 5), (4, 4), (4, 5) and (5, 5).
    The maximum XOR possible from these pairs is 3 XOR 4 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [10,100]
    **Output:** 0
    **Explanation:** There are 2 strong pairs in the array nums: (10, 10) and (100, 100).
    The maximum XOR possible from these pairs is 10 XOR 10 = 0 since the pair (100, 100) also gives 100 XOR 100 = 0.
    

**Example 3:**
    
    
    **Input:** nums = [5,6,25,30]
    **Output:** 7
    **Explanation:** There are 6 strong pairs in the array nums: (5, 5), (5, 6), (6, 6), (25, 25), (25, 30) and (30, 30).
    The maximum XOR possible from these pairs is 25 XOR 30 = 7 since the only other non-zero XOR value is 5 XOR 6 = 3.
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Sliding window | Trie | Bit Manipulation |O(nlogn) — [`Solution2932_MaximumStrongPairXorI_Approach1.java`](./Solution2932_MaximumStrongPairXorI_Approach1.java)

#### 📝 Explanation

**Intuition**

We are asked to choose two numbers that form a strong pair and maximize their bitwise XOR.

    From the condition

    ∣ 𝑥 − 𝑦 ∣ <= min( 𝑥 , 𝑦 )

    if we assume
    𝑥 <= 𝑦
    it simplifies to:
    y <= 2x

So after sorting the array, valid strong pairs must lie within a continuous range where:

    x <= y <= 2x

This immediately suggests a **sliding window** to maintain only valid strong pairs.

However, among all valid pairs inside this window, the pair that gives the maximum XOR is not necessarily the smallest or largest values. **XOR depends on bit differences, not numeric distance.**

To efficiently find the best XOR partner inside the current window, we use a binary Trie.

---

**Approach**

1. Sort the array

   Sorting allows us to apply the strong pair condition (y <= 2x) using two pointers.

2. Sliding Window

- Maintain two pointers l and r.

- For every nums[r], shrink the window from the left while
nums[r] > 2 * nums[l], since those elements can no longer form a strong pair.

- The window [l, r] always contains only valid strong pair candidates.

3. Binary Trie for Maximum XOR

- Insert each number entering the window into the Trie.

- Remove numbers that leave the window.

- For each nums[r], query the Trie to find the number that gives the maximum XOR with it.
- The Trie works bit by bit, always trying to choose the opposite bit to maximize XOR.

4. Track the maximum XOR across all valid windows.

---

**Complexity**

- Time complexity: O(nlogn)
**Sorting**: O(nlogn)
**Sliding window traversal**: O(n)
**Trie insert / remove / query**: O(32)≈O(1) per element

- Space complexity:
O(n)
Trie can store up to 32 * n nodes in the worst case.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-strong-pair-xor-i/solutions/7412661/)_

```java
import java.util.*;

public class Solution2932_MaximumStrongPairXorI_Approach1 {
    // Sliding window + bit manipulation + Trie
    static class TrieNode{
        TrieNode[] child = new TrieNode[2];
        int count = 0;
    }

    TrieNode root = new TrieNode();

    // O(32)
    void insert(int num) {
        TrieNode node = root;

        for(int i=31; i>=0; i--) {
            // which direction
            int bit = (num >> i) & 1; // last bit

            if(node.child[bit] == null) {
                node.child[bit] = new TrieNode();
            }

            node = node.child[bit];
            node.count++;
        }
    }

    // O(32)
    void remove(int num) {
        TrieNode node = root;
        for(int i=31; i>=0; i--) {
            int bit = (num >> i) & 1;
            node = node.child[bit];
            node.count--;
        }
    }

    int getMaxXor(int num) {
        TrieNode node = root;
        int ans = 0;

        for(int i=31; i>=0; i--) {
            int bit = (num >> i) & 1;
            int want = bit ^ 1;

            // if opposite want exist
            if(node.child[want] != null && node.child[want].count > 0) {
                ans = ans | (1 << i); // value at the ith level
                node = node.child[want];
            } else {
                node = node.child[bit];
            }
        }
        return ans;
    }
    public int maximumStrongPairXor(int[] nums) {
        Arrays.sort(nums); // O(nlogn)
        int maxXor = 0;

        // condition x <= y <= 2x

        int l = 0;
        for(int r = 0; r<nums.length; r++) { // O(n)
            insert(nums[r]);
            // if condition invalidate -> can't make a pair. move & remove from trie.
            while(nums[r] > 2L * nums[l]) {
                remove(nums[l]);
                l++;
            }

            // valid window [l, r] O(n)
            maxXor = Math.max(maxXor, getMaxXor(nums[r]));
        }

        return maxXor;
    }
}
```

### 💡 Approach 2: True Trie Solution For This Problem — [`Solution2932_MaximumStrongPairXorI_Approach2.java`](./Solution2932_MaximumStrongPairXorI_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-strong-pair-xor-i/solutions/6486402/)_

```java
import java.util.*;

class Node {
    Node[] children;
    Node() {
        children = new Node[2];
    }
}

class Trie {
    public Node root;
    Trie() {
        root = new Node();
    }

    public void insert(int num) {
        Node node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null)
                node.children[bit] = new Node();
            node = node.children[bit];
        }
    }

    public int findMaxXor(int num) {
        Node node = root;
        int xor = 0;
        int chosenNum = 0;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int oppositeBit = 1 - bit;
            if (node.children[oppositeBit] != null) {
                xor |= (1 << i);
                chosenNum |= (oppositeBit << i);
                node = node.children[oppositeBit];
            } else {
                chosenNum |= (bit << i);
                node = node.children[bit];
            }
        }
        if (Math.abs(num - chosenNum) <= Math.min(num, chosenNum))
            return xor;
        return 0;
    }
}

public class Solution2932_MaximumStrongPairXorI_Approach2 {
    public int maximumStrongPairXor(int[] nums) {
        // Sort the array
        Arrays.sort(nums);
        
        int maxXor = 0;
        int left = 0;
        
        // For each right pointer
        for (int right = 0; right < nums.length; right++) {
            // Initialize a new Trie for each right value
            Trie trie = new Trie();
            
            // Move left pointer if needed to maintain strong pair property: |x - y| <= min(x, y)
            // Since array is sorted, we know nums[left] <= nums[right]
            // So we need to ensure: nums[right] - nums[left] <= nums[left]
            // Or: nums[right] <= 2 * nums[left]
            while (left < right && nums[right] > 2 * nums[left]) {
                left++;
            }
            
            // Insert all valid left elements into the Trie
            for (int i = left; i <= right; i++) {
                trie.insert(nums[i]);
            }
            
            // Find maximum XOR with current right element
            if (left <= right) { // Make sure there is at least one valid pair
                maxXor = Math.max(maxXor, trie.findMaxXor(nums[right]));
            }
        }
        
        return maxXor;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2932_MaximumStrongPairXorI_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2932_maximum_strong_pair_xor_i/java/Solution2932_MaximumStrongPairXorI_Approach1Test.java)
- [`Solution2932_MaximumStrongPairXorI_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2932_maximum_strong_pair_xor_i/java/Solution2932_MaximumStrongPairXorI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
