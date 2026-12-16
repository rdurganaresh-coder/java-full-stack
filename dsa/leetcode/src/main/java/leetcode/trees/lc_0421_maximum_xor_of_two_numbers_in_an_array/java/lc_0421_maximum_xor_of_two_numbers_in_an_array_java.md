<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #421 — Maximum XOR of Two Numbers in an Array

### *Trees & Tries · Array, Hash Table, Bit Manipulation, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#421** | 🟡 Medium | Array, Hash Table, Bit Manipulation, Trie | [`Solution0421_MaximumXorOfTwoNumbersInAnArray.java`](./Solution0421_MaximumXorOfTwoNumbersInAnArray.java) | [Open Problem](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the maximum result of_`nums[i] XOR nums[j]`, where `0 <= i <= j < n`.

**Example 1:**
    
    
    **Input:** nums = [3,10,5,25,2,8]
    **Output:** 28
    **Explanation:** The maximum result is 5 XOR 25 = 28.
    

**Example 2:**
    
    
    **Input:** nums = [14,70,53,83,49,91,36,80,92,51,66,70]
    **Output:** 127
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^5`
  * `0 <= nums[i] <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 94% Beats | Easy & Simple JAVA Solution — [`Solution0421_MaximumXorOfTwoNumbersInAnArray.java`](./Solution0421_MaximumXorOfTwoNumbersInAnArray.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/solutions/7570702/)_

```java
import java.util.*;

public class Solution0421_MaximumXorOfTwoNumbersInAnArray {
    public int findMaximumXOR(int[] nums) {
        Trie t = new Trie();
		for(int i : nums) {
			t.add(i);
		}
		
		int ans = 0;
		
		for(int i : nums) {
			ans =Math.max(ans, t.getMaxXor(i));
		}

        return ans;
    }

    static class Trie{
		class Node{
			Node one;
			Node zero;
		}
		
		private Node root = new Node();
		
		public void add(int val) {
			Node curr=root;
			for(int i=31;i>=0;i--) {
				int mask = (1<<i);
				int bit = val & mask;
				if(bit!=0) {
					if(curr.one!=null) {
						curr=curr.one;
					}
					else {
						Node nn = new Node();
						curr.one=nn;
						curr=nn;
					}
				}
				else{
					if(curr.zero!=null) {
						curr=curr.zero;
					}
					else {
						Node nn = new Node();
						curr.zero=nn;
						curr=nn;
					}
				}
			}
		}
		
		public int getMaxXor(int x) {
			Node curr = root;
			int ans=0;
			for(int i=31;i>=0;i--) {
				int mask = (1<<i);
				int bit = x & mask;
				if(bit==0) {
					if(curr.one!=null) {
						ans = ans|(1<<i);
						curr = curr.one;
					}
					else {
						curr=curr.zero;
					}
				}
				else {
					if(curr.zero!=null) {
						ans = ans|(1<<i);
						curr = curr.zero;
					}
					else {
						curr = curr.one;
					}	
				}	
			}
			return ans;
		}
	}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0421_MaximumXorOfTwoNumbersInAnArrayTest.java`](../../../../../../test/java/leetcode/trees/lc_0421_maximum_xor_of_two_numbers_in_an_array/java/Solution0421_MaximumXorOfTwoNumbersInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
