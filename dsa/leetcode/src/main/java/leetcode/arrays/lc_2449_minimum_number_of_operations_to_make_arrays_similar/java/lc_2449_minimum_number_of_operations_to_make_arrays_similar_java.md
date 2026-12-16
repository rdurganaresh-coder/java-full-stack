<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2449 — Minimum Number of Operations to Make Arrays Similar

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2449** | 🔴 Hard | Array, Greedy, Sorting | [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.java`](./Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-arrays-similar/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integer arrays `nums` and `target`, of the same length.

In one operation, you can choose any two **distinct** indices `i` and `j` where `0 <= i, j < nums.length` and:

  * set `nums[i] = nums[i] + 2` and
  * set `nums[j] = nums[j] - 2`.



Two arrays are considered to be **similar** if the frequency of each element is the same.

Return _the minimum number of operations required to make_`nums` _similar to_`target`. The test cases are generated such that `nums` can always be similar to `target`.

**Example 1:**
    
    
    **Input:** nums = [8,12,6], target = [2,14,10]
    **Output:** 2
    **Explanation:** It is possible to make nums similar to target in two operations:
    - Choose i = 0 and j = 2, nums = [10,12,4].
    - Choose i = 1 and j = 2, nums = [10,14,2].
    It can be shown that 2 is the minimum number of operations needed.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,5], target = [4,1,3]
    **Output:** 1
    **Explanation:** We can make nums similar to target in one operation:
    - Choose i = 1 and j = 2, nums = [1,4,3].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,1,1,1], target = [1,1,1,1,1]
    **Output:** 0
    **Explanation:** The array nums is already similiar to target.
    

**Constraints:**

  * `n == nums.length == target.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i], target[i] <= 10^6`
  * It is possible to make `nums` similar to `target`.

---

## ☕ Java Solutions

### 💡 Approach 1: SLOVE THIS USING ARRAYLIST - EASY SIMPLE JAVA! — [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.java`](./Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.java)

#### 📝 Explanation

**Intuition**

To make two arrays similar using the given operation, we need to ensure that all elements match eventually. Since we can add or subtract 2 from any element in a pair, we must match the elements by even and odd parity because adding/subtracting 2 does not change parity.

---

**Approach**

Sort both nums and target arrays.

Separate each into even and odd lists.

Match corresponding elements in even and odd lists by calculating the absolute difference between the numbers and summing half of the difference (as each operation changes 2 units).

Divide the total count by 2, because every operation changes two values (one increases, one decreases), so we've double-counted.

---

**Complexity**

- Time complexity: O(N LOGN)

- Space complexity: O(N)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-arrays-similar/solutions/6682421/)_

```java
import java.util.*;

public class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar {
    public static long makeSimilar(int[] nums, int[] target) {
        
    	Arrays.sort(nums);
    	Arrays.sort(target);
    	
    	ArrayList<Integer> evenNums =  new ArrayList<Integer>();
    	ArrayList<Integer> oddNums =  new ArrayList<Integer>();
    	ArrayList<Integer> evenTarget =  new ArrayList<Integer>();
    	ArrayList<Integer> oddTarget =  new ArrayList<Integer>();

    	
    	for (int i = 0; i < nums.length; i++) {
			
    		if(nums[i] % 2 == 0) {
    			evenNums.add(nums[i]);
    		}else {
    			oddNums.add(nums[i]);
    		}
    		
		}
    	
    	
    	for (int i = 0; i < target.length; i++) {
			
    		if(target[i] % 2 == 0) {
    			evenTarget.add(target[i]);
    		}else {
    			oddTarget.add(target[i]);
    		}
    		
		}
    	
        long count = 0;
    	
    	for (int i = 0; i < evenNums.size(); i++) {
			count += Math.abs(evenNums.get(i) - evenTarget.get(i)) / 2;
		}
    	
    	for (int i = 0; i < oddNums.size(); i++) {
			count += Math.abs(oddNums.get(i) - oddTarget.get(i)) / 2;
		}
    	
    	
    	return count / 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2449_MinimumNumberOfOperationsToMakeArraysSimilarTest.java`](../../../../../../test/java/leetcode/arrays/lc_2449_minimum_number_of_operations_to_make_arrays_similar/java/Solution2449_MinimumNumberOfOperationsToMakeArraysSimilarTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
