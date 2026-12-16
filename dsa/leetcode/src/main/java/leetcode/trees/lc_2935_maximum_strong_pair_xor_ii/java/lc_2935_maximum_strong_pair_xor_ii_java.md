<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2935 — Maximum Strong Pair XOR II

### *Trees & Tries · Array, Hash Table, Bit Manipulation, Trie, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2935** | 🔴 Hard | Array, Hash Table, Bit Manipulation, Trie, Sliding Window | [`Solution2935_MaximumStrongPairXorIi.java`](./Solution2935_MaximumStrongPairXorIi.java) | [Open Problem](https://leetcode.com/problems/maximum-strong-pair-xor-ii/) |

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
    
    
    **Input:** nums = [500,520,2500,3000]
    **Output:** 1020
    **Explanation:** There are 6 strong pairs in the array nums: (500, 500), (500, 520), (520, 520), (2500, 2500), (2500, 3000) and (3000, 3000).
    The maximum XOR possible from these pairs is 500 XOR 520 = 1020 since the only other non-zero XOR value is 2500 XOR 3000 = 636.
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 2^20 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Trie and sliding window solution — [`Solution2935_MaximumStrongPairXorIi.java`](./Solution2935_MaximumStrongPairXorIi.java)

#### 📝 Explanation

**Solution**

The provided Java solution aims to find the maximum XOR of any pair of elements `x` and `y` from the array `nums`, where the element `x` must be greater than or equal to `y` and also `x` must be less than or equal to `2 * y`.

This is achieved using a Trie (prefix tree) structure to efficiently store and search the binary representations of the elements.

**Approach Overview**

1. **Trie Data Structure**:
    - A custom `Trie` class is implemented to store integers in their binary form.
    - Each node in the Trie holds:
        - `val`: The integer value at the leaf node.
        - `child`: An array of size 2 representing the binary digits (0 or 1).
        - `ct`: The count of elements passing through the node.
    - The root of the Trie is initialized before processing the array.

2. **Main Operations**:
    - **add(val)**: Adds a number to the Trie by iterating over its binary representation from the highest bit (31st bit, assuming 32-bit integers).
    - **remove(val)**: Removes a number from the Trie by iterating over its binary representation in a similar manner.
    - **getMax(val)**: Finds the maximum XOR of `val` with any number currently stored in the Trie by trying to pick the opposite bit at each level of the Trie, prioritizing maximum possible XOR.

3. **Core Algorithm**:
    - The algorithm uses a sliding window approach to dynamically adjust the valid set of elements satisfying the condition `x <= 2 * y`.
    - The `add` operation is used to insert new elements into the Trie as the right side of the window expands.
    - The `remove` operation is used to remove elements from the Trie as the left side of the window moves.
    - At each step, the maximum XOR for the current element is computed using the `getMax` function and the result is updated.

4. **Steps**:
    - **Sort the Input Array**: Sorting helps efficiently manage the window of elements, ensuring that all elements are considered in the correct order.
    - **Sliding Window with Two Pointers**: Use two pointers, `lo` and `hi`, to define the window. As `hi` expands and adds elements, and `lo` contracts, we maintain only those elements that satisfy the condition `x <= 2 * y`.
    - **XOR Calculation**: For each element `nums[i]`, compute the XOR with the best possible pair (using `getMax(nums[i])`).

**Time Complexity**

- Sorting the input array takes `O(n log n)`.
- For each element in the array, the `add`, `remove`, and `getMax` operations are each `O(32)`, which is constant given the fixed bit-length of integers.
- Therefore, the overall time complexity is `O(n log n)`.

**Space Complexity**

- The space complexity is primarily determined by the Trie structure. In the worst case, it stores all the elements, so it is `O(n)`, where `n` is the number of elements in the input array.

**Example**

Consider the array `[1, 3, 2, 4]`:
- The algorithm would dynamically build the Trie and compute the maximum XOR pair while adjusting the window of valid elements satisfying `x <= 2 * y`.

**Conclusion**

The solution uses an efficient Trie data structure combined with a sliding window approach to find the maximum XOR pair in an array under specific constraints, providing both optimal time and space complexity.

_Explanation source: [original post](https://leetcode.com/problems/maximum-strong-pair-xor-ii/solutions/6292704/)_

```java
import java.util.*;

public class Solution2935_MaximumStrongPairXorIi {
    class Trie{
        int val;
        Trie[] child;
        int ct;

        public Trie(){
            this.val = -1;
            this.child = new Trie[2];
            this.ct = 0;
        }
    }

    Trie root;

    private void add(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;

            if(node.child[bit] == null){
                node.child[bit] = new Trie();
            }
 
            node = node.child[bit];
            node.ct++;
        }

        node.val = val;
    }

    private void remove(int val){
        Trie node = root;
    
        for(int i = 31; i >= 0; i--){
            int bit = (val >> i) & 1;

            node.child[bit].ct--;

            if(node.child[bit].ct == 0){
                node.child[bit] = null;
                break;
            }
            
            node = node.child[bit];
        }
    }

    private int getMax(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;
            int invBit = (bit == 0) ? 1 : 0;

            if(node.child[invBit] != null){
                node = node.child[invBit];
            }
            else{
                node = node.child[bit];
            }
        }

        return node.val;
    }

    public int maximumStrongPairXor(int[] nums) {
        root = new Trie();
        Arrays.sort(nums);

        int ans = 0;

        int lo = 0, i = 0, hi = 0;

        while(i < nums.length){
            while(hi < nums.length && nums[hi] <= 2*nums[i]){
                add(nums[hi++]);
            }

            while(lo < nums.length && nums[i] > 2*nums[lo]){
                remove(nums[lo++]);
            }

            ans = Math.max(ans, nums[i] ^ getMax(nums[i]));
            i++;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2935_MaximumStrongPairXorIiTest.java`](../../../../../../test/java/leetcode/trees/lc_2935_maximum_strong_pair_xor_ii/java/Solution2935_MaximumStrongPairXorIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
