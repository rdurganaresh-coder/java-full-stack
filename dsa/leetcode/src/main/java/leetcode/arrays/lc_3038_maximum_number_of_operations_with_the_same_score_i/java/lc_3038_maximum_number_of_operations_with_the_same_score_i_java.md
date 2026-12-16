<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3038 — Maximum Number of Operations With the Same Score I

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3038** | 🟢 Easy | Array, Simulation | [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1.java`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1.java) · [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2.java`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2.java) · [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.java`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`. Consider the following operation:

  * Delete the first two elements `nums` and define the _score_ of the operation as the sum of these two elements.



You can perform this operation until `nums` contains fewer than two elements. Additionally, the **same** _score_ must be achieved in **all** operations.

Return the **maximum** number of operations you can perform.

**Example 1:**

**Input:** nums = [3,2,1,4,5]

**Output:** 2

**Explanation:**

  * We can perform the first operation with the score `3 + 2 = 5`. After this operation, `nums = [1,4,5]`.
  * We can perform the second operation as its score is `4 + 1 = 5`, the same as the previous operation. After this operation, `nums = [5]`.
  * As there are fewer than two elements, we can't perform more operations.



**Example 2:**

**Input:** nums = [1,5,3,3,4,1,3,2,2,3]

**Output:** 2

**Explanation:**

  * We can perform the first operation with the score `1 + 5 = 6`. After this operation, `nums = [3,3,4,1,3,2,2,3]`.
  * We can perform the second operation as its score is `3 + 3 = 6`, the same as the previous operation. After this operation, `nums = [4,1,3,2,2,3]`.
  * We cannot perform the next operation as its score is `4 + 1 = 5`, which is different from the previous scores.



**Example 3:**

**Input:** nums = [5,3]

**Output:** 1

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution  — [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1.java`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1.java)

#### 📝 Explanation

Beats 100%
**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/solutions/8548799/)_

```java
import java.util.*;

public class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1 {
    public int maxOperations(int[] nums) {
        int score=nums[0]+nums[1];
        int ans=1;
        for(int i=2;i<nums.length-1;i=i+2){
            if(nums[i]+nums[i+1]==score) ans++;
            else break;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Easy | Beats 100% | Java — [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2.java`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2.java)

#### 📝 Explanation

**Approach**

- Initialize `operations` to `1` since the first pair always counts
- Calculate `score` as the sum of `nums[0]` and `nums[1]`
- Iterate through the array starting from index `2` moving by `2` each time
	- If the sum of `nums[i]` and `nums[i + 1]` equals `score` increment `operations`
	- Otherwise, break out of the loop since the pattern is broken
- Return the final value of `operations`

**Complexity**

- Time complexity:
O(n) - We traverse the array once, checking pairs of elements

- Space complexity:
O(1) - No additional data structures are used, only a few variables

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/solutions/8361362/)_

```java
import java.util.*;

public class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2 {
    public int maxOperations(int[] nums) {

        int operations = 1;
        int score = nums[0] + nums[1];

        for (int i = 2; i < nums.length - 1; i += 2) {

            if (nums[i] + nums[i + 1] == score) {
                operations++;
            } else {
                break;
            }
        }

        return operations;
    }
}
```

### 💡 Approach 3: EASY JAVA - LEARN FROM HERE  — [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.java`](./Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks how many times we can perform a specific operation — removing the first two numbers from the array — such that the sum of each removed pair (the “score”) stays the same each time.
So the idea is simple:

Calculate the score of the first pair.

Keep checking the next pairs in order.

Stop once a pair’s sum is different from the first score.

---

**Approach**

If the array has fewer than 2 numbers, return 0 (no operation possible).

Calculate the first score as nums[0] + nums[1].

Loop through the array in steps of 2 (since each operation takes two numbers).

For each pair:

If the sum equals the first score → increment the count.

Otherwise, break out of the loop (since the sequence breaks).

Return the total count of successful operations.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/solutions/7292074/)_

```java
import java.util.*;

public class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3 {
    public static int maxOperations(int[] nums) {
        
    	int n = nums.length;
    	int count = 0;
    	
    	if(n < 2) {
    		return 0;
    	}
    	
    	int ans =   nums[0] + nums[1];
    	 
    	for (int i = 0; i < n-1; i+=2) {
			
    		int sum = nums[i] + nums[i+1];
    		
    		if(sum == ans) {
    			count++;
    		}
    		else {
    			break;
    		}
    		
    		
		}
    	return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3038_maximum_number_of_operations_with_the_same_score_i/java/Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach1Test.java)
- [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3038_maximum_number_of_operations_with_the_same_score_i/java/Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2Test.java)
- [`Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3038_maximum_number_of_operations_with_the_same_score_i/java/Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
