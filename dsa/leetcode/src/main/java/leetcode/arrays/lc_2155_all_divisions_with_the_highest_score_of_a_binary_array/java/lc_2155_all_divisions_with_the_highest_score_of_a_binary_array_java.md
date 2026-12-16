<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2155 — All Divisions With the Highest Score of a Binary Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2155** | 🟡 Medium | Array | [`Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1.java`](./Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1.java) · [`Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2.java`](./Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/all-divisions-with-the-highest-score-of-a-binary-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary array `nums` of length `n`. `nums` can be divided at index `i` (where `0 <= i <= n)` into two arrays (possibly empty) `nums_left` and `nums_right`:

  * `nums_left` has all the elements of `nums` between index `0` and `i - 1` **(inclusive)** , while `nums_right` has all the elements of nums between index `i` and `n - 1` **(inclusive)**.
  * If `i == 0`, `nums_left` is **empty** , while `nums_right` has all the elements of `nums`.
  * If `i == n`, `nums_left` has all the elements of nums, while `nums_right` is **empty**.



The **division score** of an index `i` is the **sum** of the number of `0`'s in `nums_left` and the number of `1`'s in `nums_right`.

Return _**all distinct indices** that have the **highest** possible **division score**_. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [0,0,1,0]
    **Output:** [2,4]
    **Explanation:** Division at index
    - 0: nums_left is []. nums_right is [0,0,_**1**_ ,0]. The score is 0 + 1 = 1.
    - 1: nums_left is [_**0**_]. nums_right is [0,_**1**_ ,0]. The score is 1 + 1 = 2.
    - 2: nums_left is [_**0**_ ,_**0**_]. nums_right is [_**1**_ ,0]. The score is 2 + 1 = 3.
    - 3: nums_left is [_**0**_ ,_**0**_ ,1]. nums_right is [0]. The score is 2 + 0 = 2.
    - 4: nums_left is [_**0**_ ,_**0**_ ,1,_**0**_]. nums_right is []. The score is 3 + 0 = 3.
    Indices 2 and 4 both have the highest possible division score 3.
    Note the answer [4,2] would also be accepted.

**Example 2:**
    
    
    **Input:** nums = [0,0,0]
    **Output:** [3]
    **Explanation:** Division at index
    - 0: nums_left is []. nums_right is [0,0,0]. The score is 0 + 0 = 0.
    - 1: nums_left is [_**0**_]. nums_right is [0,0]. The score is 1 + 0 = 1.
    - 2: nums_left is [_**0**_ ,_**0**_]. nums_right is [0]. The score is 2 + 0 = 2.
    - 3: nums_left is [_**0**_ ,_**0**_ ,_**0**_]. nums_right is []. The score is 3 + 0 = 3.
    Only index 3 has the highest possible division score 3.
    

**Example 3:**
    
    
    **Input:** nums = [1,1]
    **Output:** [0]
    **Explanation:** Division at index
    - 0: nums_left is []. nums_right is [_**1**_ ,_**1**_]. The score is 0 + 2 = 2.
    - 1: nums_left is [1]. nums_right is [_**1**_]. The score is 0 + 1 = 1.
    - 2: nums_left is [1,1]. nums_right is []. The score is 0 + 0 = 0.
    Only index 0 has the highest possible division score 2.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Prefix Zeros + Suffix Ones | O(n) Time, O(n) Space — [`Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1.java`](./Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For every possible division index i, the score is:

Number of 0s in nums[0...i-1] (left part)
Plus number of 1s in nums[i...n-1] (right part)

Instead of recomputing these counts for every division, we precompute:

left[i] = number of zeros to the left of index i
right[i] = number of ones to the right of (and including) index i

Then the score at division i is simply:

left[i] + right[i]

We compute the maximum score and collect all indices that achieve it.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a left array where left[i] stores the count of zeros in the prefix before index i.
1. Create a right array where right[i] stores the count of ones in the suffix starting from index i.
1. For every division index i from 0 to n:
    - Compute score = left[i] + right[i].
    - Track the maximum score.

1. Traverse the scores again and add all indices whose score equals the maximum score to the result list.
1. Return the result.
**Complexity**

- Time complexity: O(n)
     We traverse the array a constant number of times.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
    Extra arrays left, right, and div of size n + 1 are used.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/all-divisions-with-the-highest-score-of-a-binary-array/solutions/8322677/)_

```java
import java.util.*;

public class Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1 {
    public List<Integer> maxScoreIndices(int[] nums) {
        int n = nums.length;
        int[] left = new int[n + 1];
        int[] right = new int[n + 1];
        int[] div = new int[n + 1];
        int max = -1;
        ArrayList<Integer> result = new ArrayList<>();
        int cnt = 0;
        int curr = 0;
        int idx = 0;
        for (int num : nums){
            left[idx++] = cnt;
            if (num == 0) cnt++;
        }
        if (nums[n - 1] == 0){
            left[n] = cnt;
        }
        else{
            left[n] = left[n - 1];
        }
        cnt = 0;
        // System.out.println(Arrays.toString(left));
        for (int i = n;i > 0;i--){
            right[i] = cnt;
            if (nums[i - 1] == 1) cnt++;
        }
        if (nums[0] == 1){
            right[0] = cnt;
        }
        else{
            right[0] = right[1];
        }
        // System.out.println(Arrays.toString(right));
        for (int i = 0; i <= n;i++){
            curr = left[i] + right[i];
            div[i] = curr;
            max = Math.max(max,curr);
        }
        // System.out.println(Arrays.toString(div));
        // System.out.println(max);
        for (int i = 0; i <= n;i++){
            if (div[i] == max) result.add(i);
        }
        return result;
    }
}
```

### 💡 Approach 2: Easy Approach and Easy to Understand (Beat 100%) 😊😊 — [`Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2.java`](./Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2.java)

#### 📝 Explanation

**💡 Intuition (What are we maximizing?)**

For any split index i:
* Left side → nums[0 ... i-1]
* Right side → nums[i ... n-1]

👉 Score is:

---
**🧠 Key Observation**

Instead of recalculating for every split:

👉 Maintain counts dynamically while scanning.

---
**⚙️ Your Strategy**

Step 1: Count total ones

This means initially (at index i = 0):
* Left side = empty → zero = 0
* Right side = full → one = total ones

👉 Initial score = zero + one

---
Step 2: Move split from left → right
As you increase i, one element moves:

* If element is 0 → it goes to left → zero++
* If element is 1 → it leaves right → one--

👉 So at every step:

---

**🔥 Core Idea**

Instead of recomputing:

❌ Count zeros in left every time
❌ Count ones in right every time

You do:
✅ Maintain zero and one in O(1) per step

---
**🧮 Loop Logic Explained**

Why <= len?

👉 Because split can be:
* Before first element (i = 0)
* After last element (i = n)
---
**Inside loop**

👉 Found better score:
* Update max
* Clear old indices
* Add current index

👉 Same best score → add index

---
**Then update counts**

👉 This simulates moving split forward

---
**🚀 Why This Works**

At every index i:

* zero = zeros in [0, i-1]
* one = ones in [i, n-1]

So:

---
**⏱️ Complexity**

* One pass for counting ones → O(n)
* One pass for checking splits → O(n)

👉 Final: O(n) time, O(1) extra space

---

_Explanation source: [original post](https://leetcode.com/problems/all-divisions-with-the-highest-score-of-a-binary-array/solutions/7735939/)_

```java
import java.util.*;

public class Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2 {
    public List<Integer> maxScoreIndices(int[] nums) {
        int len = nums.length;
        List<Integer> res = new ArrayList<>();
        
        int one = 0;
        for(int ele: nums) if(ele == 1) one++;
        
        int zero = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i <= len;i++){
            if(max < one+zero){
                max = one+zero;
                res.clear();
                res.add(i);
            }
            else if(max == one+zero) res.add(i);
            if(i == len) break;
            
            if(nums[i] == 0) zero++;
            else one--;
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2155_all_divisions_with_the_highest_score_of_a_binary_array/java/Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1Test.java)
- [`Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2155_all_divisions_with_the_highest_score_of_a_binary_array/java/Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
