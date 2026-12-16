<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3427 — Sum of Variable Length Subarrays

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3427** | 🟢 Easy | Array, Prefix Sum | [`Solution3427_SumOfVariableLengthSubarrays_Approach1.java`](./Solution3427_SumOfVariableLengthSubarrays_Approach1.java) · [`Solution3427_SumOfVariableLengthSubarrays_Approach2.java`](./Solution3427_SumOfVariableLengthSubarrays_Approach2.java) · [`Solution3427_SumOfVariableLengthSubarrays_Approach3.java`](./Solution3427_SumOfVariableLengthSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-variable-length-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of size `n`. For **each** index `i` where `0 <= i < n`, define a subarray `nums[start ... i]` where `start = max(0, i - nums[i])`.

Return the total sum of all elements from the subarray defined for each index in the array.

**Example 1:**

**Input:** nums = [2,3,1]

**Output:** 11

**Explanation:**

i | Subarray | Sum  
---|---|---  
0 | `nums[0] = [2]` | 2  
1 | `nums[0 ... 1] = [2, 3]` | 5  
2 | `nums[1 ... 2] = [3, 1]` | 4  
**Total Sum** |  | 11  
  
The total sum is 11. Hence, 11 is the output.

**Example 2:**

**Input:** nums = [3,1,1,2]

**Output:** 13

**Explanation:**

i | Subarray | Sum  
---|---|---  
0 | `nums[0] = [3]` | 3  
1 | `nums[0 ... 1] = [3, 1]` | 4  
2 | `nums[1 ... 2] = [1, 1]` | 2  
3 | `nums[1 ... 3] = [1, 1, 2]` | 4  
**Total Sum** |  | 13  
  
The total sum is 13. Hence, 13 is the output.

**Constraints:**

  * `1 <= n == nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Prefix Sum with Input Array - O(1) Extra Space | C++, Python, Java — [`Solution3427_SumOfVariableLengthSubarrays_Approach1.java`](./Solution3427_SumOfVariableLengthSubarrays_Approach1.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is similar to [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/description/) where we use the prefix sum of `nums` to compute the sum of the range from some indices `nums[j]..nums[i]` where $$j < i$$. At each step we add the previous value in the array which names `nums[i]` equal to the sum of the array up to index $$i$$.

When we need to exclude a range, for example if we need the sum of `nums[j..i]` where `j = max(0, i - nums[i])`, then we subtract `nums[j - 1]` if $$j > 0$$. If for every index $$i$$ `nums[i] == sum(nums[..i])` then `sum(nums[j..i] == nums[i] - nums[j - 1] if j > 0 else 0)`. Note that if $$j = 0$$ then we want `sum(nums[..i])`.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-variable-length-subarrays/solutions/6302934/)_

```java
import java.util.*;

public class Solution3427_SumOfVariableLengthSubarrays_Approach1 {
    public int subarraySum(int[] nums) {
        int res = nums[0];
        for (int i = 1; i < nums.length; i++){
            int j = i - nums[i] - 1;
            nums[i] += nums[i - 1];
            res += nums[i] - (j < 0 ? 0 : nums[j]);
        }
        return res;
    }
}
```

### 💡 Approach 2: Java | Easy  — [`Solution3427_SumOfVariableLengthSubarrays_Approach2.java`](./Solution3427_SumOfVariableLengthSubarrays_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-variable-length-subarrays/solutions/6300813/)_

```java
import java.util.*;

public class Solution3427_SumOfVariableLengthSubarrays_Approach2 {
    public int subarraySum(int[] nums) {
        int total = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            int start = Math.max(0,i-nums[i]);
           while(start<=i){
               total += nums[start];
               start++;
           }
        }
        return total;
    }
}
```

### 💡 Approach 3: ✅ Beats 100% | Step-by-Step Breakdown|Java,Python,Javascript,Ruby — [`Solution3427_SumOfVariableLengthSubarrays_Approach3.java`](./Solution3427_SumOfVariableLengthSubarrays_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1)The problem requires calculating the sum of elements in subarrays for each index i.

2)The subarray starts from **start = max(0, i - nums[i])** and ends at i.
We iterate from start to i and sum the elements.

**Approach**

<!-- Describe your approach to solving the problem. -->
1)Initialize sum = 0 to store the final result.
2)Loop through each index i (0 to n-1):
Compute start = max(0, i - nums[i]), which determines where
the subarraystarts.
Iterate through the range [start, i] and accumulate the sum of elements.
3)Return sum as the final output

**Complexity**

- Time complexity:
- The outer loop runs O(N) times.
  The inner loop runs for a variable length subarray from start to i.
  In the worst case, it runs O(N²) times.
  Overall complexity: O(N²)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
- Only a few integer variables are used.
  No extra space is allocated, so the space complexity is O(1).

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-variable-length-subarrays/solutions/6465193/)_

```java
import java.util.*;

public class Solution3427_SumOfVariableLengthSubarrays_Approach3 {
    public int subarraySum(int[] nums) {
        
        int sum =0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            int start = Math.max(0,i-nums[i]);
          for(int j=start; j<=i; j++){
            sum = sum+nums[j];

          }
        }
        return sum;


            
        

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3427_SumOfVariableLengthSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3427_sum_of_variable_length_subarrays/java/Solution3427_SumOfVariableLengthSubarrays_Approach1Test.java)
- [`Solution3427_SumOfVariableLengthSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3427_sum_of_variable_length_subarrays/java/Solution3427_SumOfVariableLengthSubarrays_Approach2Test.java)
- [`Solution3427_SumOfVariableLengthSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3427_sum_of_variable_length_subarrays/java/Solution3427_SumOfVariableLengthSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
