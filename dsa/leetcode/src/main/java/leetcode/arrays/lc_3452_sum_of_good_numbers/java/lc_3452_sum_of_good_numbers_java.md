<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3452 — Sum of Good Numbers

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3452** | 🟢 Easy | Array | [`Solution3452_SumOfGoodNumbers_Approach1.java`](./Solution3452_SumOfGoodNumbers_Approach1.java) · [`Solution3452_SumOfGoodNumbers_Approach2.java`](./Solution3452_SumOfGoodNumbers_Approach2.java) · [`Solution3452_SumOfGoodNumbers_Approach3.java`](./Solution3452_SumOfGoodNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-good-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`, an element `nums[i]` is considered **good** if it is **strictly** greater than the elements at indices `i - k` and `i + k` (if those indices exist). If neither of these indices _exists_ , `nums[i]` is still considered **good**.

Return the **sum** of all the **good** elements in the array.

**Example 1:**

**Input:** nums = [1,3,2,1,5,4], k = 2

**Output:** 12

**Explanation:**

The good numbers are `nums[1] = 3`, `nums[4] = 5`, and `nums[5] = 4` because they are strictly greater than the numbers at indices `i - k` and `i + k`.

**Example 2:**

**Input:** nums = [2,1], k = 1

**Output:** 2

**Explanation:**

The only good number is `nums[0] = 2` because it is strictly greater than `nums[1]`.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`
  * `1 <= k <= floor(nums.length / 2)`

---

## ☕ Java Solutions

### 💡 Approach 1: [Python, Java, C++] Elegant & Short | One Pass | O(n) — [`Solution3452_SumOfGoodNumbers_Approach1.java`](./Solution3452_SumOfGoodNumbers_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-numbers/solutions/6432909/)_

```java
import java.util.*;

public class Solution3452_SumOfGoodNumbers_Approach1 {
    public int sumOfGoodNumbers(int[] nums, int k) {
        int n = nums.length;
        int goodSum = 0;

        for (int i = 0; i < n; ++i) {
            if (i - k >= 0 && nums[i] <= nums[i - k])
                continue;
            if (i + k < n && nums[i] <= nums[i + k])
                continue;
            goodSum += nums[i];
        }

        return goodSum;
    }
}
```

### 💡 Approach 2: Java || Almost 100% Beats || Easy to Understand — [`Solution3452_SumOfGoodNumbers_Approach2.java`](./Solution3452_SumOfGoodNumbers_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-numbers/solutions/6466896/)_

```java
import java.util.*;

public class Solution3452_SumOfGoodNumbers_Approach2 {
    public int sumOfGoodNumbers(int[] nums, int k) {
        int sum = 0;

        for(int i = 0; i < nums.length; i++) {
            if(i - k >= 0 && nums[i - k] < nums[i]) {
                if(i + k < nums.length && nums[i + k] < nums[i]) {
                    sum += nums[i];
                }else if(i + k > nums.length - 1 && nums[i - k] < nums[i]) {
                    sum += nums[i];
                }
            }else if(i - k < 0 && nums[i + k] < nums[i]){
                sum += nums[i];
            }
        }

        return sum;
    }
}
```

### 💡 Approach 3: 👨🏻‍💻Super EASY CODE ✅✅ | C , C++ , JAVA , Python — [`Solution3452_SumOfGoodNumbers_Approach3.java`](./Solution3452_SumOfGoodNumbers_Approach3.java)

#### 📝 Explanation

**⬆️PLS UPVOTE IF U LIKED MY SOLUTION⬆️**

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-numbers/solutions/6454077/)_

```java
import java.util.*;

public class Solution3452_SumOfGoodNumbers_Approach3 {
    public int sumOfGoodNumbers(int[] nums, int k) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            boolean isGood=true;
            if(i-k>=0 && nums[i] <= nums[i-k]) isGood=false;
            if(i+k<nums.length && nums[i] <= nums[i+k]) isGood = false;
            if(isGood) sum += nums[i];
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3452_SumOfGoodNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3452_sum_of_good_numbers/java/Solution3452_SumOfGoodNumbers_Approach1Test.java)
- [`Solution3452_SumOfGoodNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3452_sum_of_good_numbers/java/Solution3452_SumOfGoodNumbers_Approach2Test.java)
- [`Solution3452_SumOfGoodNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3452_sum_of_good_numbers/java/Solution3452_SumOfGoodNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
