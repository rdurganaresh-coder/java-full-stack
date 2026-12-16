<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2903 — Find Indices With Index and Value Difference I

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2903** | 🟢 Easy | Array, Two Pointers | [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1.java`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1.java) · [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2.java`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2.java) · [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3.java`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` having length `n`, an integer `indexDifference`, and an integer `valueDifference`.

Your task is to find **two** indices `i` and `j`, both in the range `[0, n - 1]`, that satisfy the following conditions:

  * `abs(i - j) >= indexDifference`, and
  * `abs(nums[i] - nums[j]) >= valueDifference`



Return _an integer array_ `answer`, _where_ `answer = [i, j]` _if there are two such indices_ , _and_ `answer = [-1, -1]` _otherwise_. If there are multiple choices for the two indices, return _any of them_.

**Note:** `i` and `j` may be **equal**.

**Example 1:**
    
    
    **Input:** nums = [5,1,4,1], indexDifference = 2, valueDifference = 4
    **Output:** [0,3]
    **Explanation:** In this example, i = 0 and j = 3 can be selected.
    abs(0 - 3) >= 2 and abs(nums[0] - nums[3]) >= 4.
    Hence, a valid answer is [0,3].
    [3,0] is also a valid answer.
    

**Example 2:**
    
    
    **Input:** nums = [2,1], indexDifference = 0, valueDifference = 0
    **Output:** [0,0]
    **Explanation:** In this example, i = 0 and j = 0 can be selected.
    abs(0 - 0) >= 0 and abs(nums[0] - nums[0]) >= 0.
    Hence, a valid answer is [0,0].
    Other valid answers are [0,1], [1,0], and [1,1].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], indexDifference = 2, valueDifference = 4
    **Output:** [-1,-1]
    **Explanation:** In this example, it can be shown that it is impossible to find two indices that satisfy both conditions.
    Hence, [-1,-1] is returned.

**Constraints:**

  * `1 <= n == nums.length <= 100`
  * `0 <= nums[i] <= 50`
  * `0 <= indexDifference <= 100`
  * `0 <= valueDifference <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 O(n) Brute Force vs Linear Pass — [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1.java`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1.java)

#### 📝 Explanation

**Brute Force**

- Time complexity: $O(n^2)$
- Space complexity: $O(1)$

**Drag Behind**

```
class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int n = nums.length;
        int minIndex = 0;
        int maxIndex = 0;
        // We "drag" the minimum tracking behind us
        for(int i = indexDifference; i < n; i++) {
            if(nums[i - indexDifference] > nums[maxIndex]) {
                maxIndex = i - indexDifference;
            }
            if(nums[i - indexDifference] < nums[minIndex]) {
                minIndex = i - indexDifference;
            }
            if(nums[maxIndex] - nums[i] >= valueDifference) {
                return new int[]{maxIndex,i};
            }
            if(nums[i] - nums[minIndex] >= valueDifference) {
                return new int[]{minIndex,i};
            }
        }
        return new int[]{-1,-1};
    }
}

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/solutions/8475102/)_

```java
import java.util.*;

public class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1 {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int[] r = new int[]{-1,-1};
        // Intuition: Bruteforce
        for(int i = 0; i < nums.length; i++) {
            for(int j = i+indexDifference; j < nums.length; j++) {
                if(Math.abs(nums[i] - nums[j]) >= valueDifference) {
                    return new int[]{i,j};
                }
            }
        }
        return r;
    }
}
```

### 💡 Approach 2: 🔍 Brute Force Search for Valid Index Pair — [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2.java`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2.java)

#### 📝 Explanation

**Intuition**

Check every valid far-enough pair and stop as soon as a correct one is found.
**Approach**

Use two loops. Fix index i, then check all j ≥ i + indexDifference. If
|nums[i] − nums[j]| ≥ valueDifference, return {i, j}.
**Complexity**

- Time complexity:
O(n²) - two loops.
- Space complexity:
O(1) - constant space

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/solutions/7499159/)_

```java
import java.util.*;

public class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2 {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) 
    {
        int n=nums.length;
        boolean flag=false;
        int val1=-1;
        int val2=-1;
        for(int i=0;i<n-indexDifference;i++)
        {
            for(int j=i+indexDifference;j<n;j++)
            {
                if(Math.abs(nums[i]-nums[j])>=valueDifference)
                {
                    val1=i;
                    val2=j;
                    flag=true;
                    break;
                }
                if (flag==true) break;
            }
        }
        return new int[]{val1,val2};
    }
}
```

### 💡 Approach 3: Beginner-Friendly Simple solution in Java. Beats 99.65 % — [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3.java`](./Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/solutions/6597053/)_

```java
import java.util.*;

public class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3 {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int[] ans=new int[2];
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if((Math.abs(i-j)>=indexDifference)&&(Math.abs(nums[i]-nums[j])>=valueDifference)){
                    ans[0]=i;
                    ans[1]=j;
                    return ans;
                }
            }
        }
        ans[0]=-1;
        ans[1]=-1;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/java/Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1Test.java)
- [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/java/Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach2Test.java)
- [`Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2903_find_indices_with_index_and_value_difference_i/java/Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
