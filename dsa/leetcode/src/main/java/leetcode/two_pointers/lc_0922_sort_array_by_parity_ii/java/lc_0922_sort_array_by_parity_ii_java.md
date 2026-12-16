<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #922 — Sort Array By Parity II

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#922** | 🟢 Easy | Array, Two Pointers, Sorting | [`Solution0922_SortArrayByParityIi_Approach1.java`](./Solution0922_SortArrayByParityIi_Approach1.java) · [`Solution0922_SortArrayByParityIi_Approach2.java`](./Solution0922_SortArrayByParityIi_Approach2.java) · [`Solution0922_SortArrayByParityIi_Approach3.java`](./Solution0922_SortArrayByParityIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-array-by-parity-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, half of the integers in `nums` are **odd** , and the other half are **even**.

Sort the array so that whenever `nums[i]` is odd, `i` is **odd** , and whenever `nums[i]` is even, `i` is **even**.

Return _any answer array that satisfies this condition_.

**Example 1:**
    
    
    **Input:** nums = [4,2,5,7]
    **Output:** [4,5,2,7]
    **Explanation:** [4,7,2,5], [2,5,4,7], [2,7,4,5] would also have been accepted.
    

**Example 2:**
    
    
    **Input:** nums = [2,3]
    **Output:** [2,3]
    

**Constraints:**

  * `2 <= nums.length <= 2 * 10^4`
  * `nums.length` is even.
  * Half of the integers in `nums` are even.
  * `0 <= nums[i] <= 1000`



**Follow Up:** Could you solve it in-place?

---

## ☕ Java Solutions

### 💡 Approach 1: ✅EASIEST EXPLANATION EVER || TC- O(n), SC - O(1) || BEGINNER-FRIENDLY 💡💡 — [`Solution0922_SortArrayByParityIi_Approach1.java`](./Solution0922_SortArrayByParityIi_Approach1.java)

#### 📝 Explanation

**Intuition**

We are given **an array `nums`, half of its elements are odd, and the other half is even.**
We have to **return an array that has even numbers on even indices, and odd ones on odd indices**.
In my approach, **I am going to rearrange the elements in-place in the array** given in question.
**I will use a two-pointers approach for this** with the pointers being `i` and `j`, where each of them track even and odd indices respectively.
To achieve this task, **we will first check if the element at an odd index is odd, if it is, we leave it as it is.** We will **do the same for an even number at an even index.**
**If the two prior conditions are not true, we will simply swap the places of elements at `i` and `j`.** *As both `i` and `j` always remain adjacent to each other.*
> Let's understand this with an example:
**nums = [2 ,3 ,5 ,6]**
> 1. Now, at **`nums[0]`, we have 2**, which **is an even number, so we leave it as it is.**
> 2. At **`nums[1]`, we have 3,** which is an **odd number at an odd index so we also leave it as it is.**
> 3. At **`nums[2]`, we have 5, which is an odd number**. So we **switch its places with its next adjacent element**, which is at pointer `j` (*as `j` is iterating through odd indices*).

> Now the resulting **nums = [2 ,3 ,6 ,5]**

> 4. In the final iteration, **`nums[3]` will have 5**, so **we leave it as it is.**
**Approach**

1. **Initialize both the pointers:**
-**`i` to 0,** *this track even indices.*
- **`j` to 1**, *this tracks odd indices.*
2. We will check the following conditions **while both `i` and `j` are respectively smaller than nums.size()**:
- **If `nums[i]` is even, we simply increment `i` by 2 and not touch its position.** *Why increment by 2? Because we have to keep tracking only the even indices that occur with an interval of 2.*
- Else **if `nums[j]` is odd**, we just **increment j by 2.**
- **Else** if both prior conditions are not true, we **swap the place of nums[i] and nums[j]** to make them true, and **increment both `i` and `j` by 2.**
- Finally, we will **return `nums`**.
**Complexity**

- Time complexity:
$$O(n)$$
Only one loop.

- Space complexity:
$$O(1)$$
Only using a few variables.

_Explanation source: [original post](https://leetcode.com/problems/sort-array-by-parity-ii/solutions/7518179/)_

```java
import java.util.*;

public class Solution0922_SortArrayByParityIi_Approach1 {
    public int[] sortArrayByParityII(int[] nums) {
        int i = 0, j = 1, n = nums.length;
        while (i < n && j < n) {
            if(nums[i] % 2 == 0) i+=2;
            else if (nums[j] % 2 == 1) j+=2;
            else {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i += 2;
                j += 2;
            }
        }
        return nums;
    }
}
```

### 💡 Approach 2: BIT MASKING made easy with VISUALS | Real In-place | Beats 100% — [`Solution0922_SortArrayByParityIi_Approach2.java`](./Solution0922_SortArrayByParityIi_Approach2.java)

#### 📝 Explanation

---
**Approach**

Given that `0 <= nums[i] <= 1000`,
We can take advantage of this by using $16$ bits for the value and another $16$ bits for the extra swap space, within the same value.

THUS, we don't need to use external memory!

---

---

---

---

**RESULT: $[4,5,2,7,8,3]$**

---
**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/sort-array-by-parity-ii/solutions/7221316/)_

```java
import java.util.*;

public class Solution0922_SortArrayByParityIi_Approach2 {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] << 16;
        }

        int odd = 1;
        int even = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i] >> 16;
            if ((val & 1) == 1) {
                nums[odd] |= val;
                odd += 2;
            } else {
                nums[even] |= val;
                even += 2;
            }
        }

        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] & 0xFFFF;
        }

        return nums;
    }
}
```

### 💡 Approach 3: Really good solution....(100% submission) — [`Solution0922_SortArrayByParityIi_Approach3.java`](./Solution0922_SortArrayByParityIi_Approach3.java)

#### 📝 Explanation

**Intuition**

I like doing simple stuffs in complex way.So if you are someone who also knows to complicate life or somehow complicate it for no reason.. You know bro we are the SAMEE hehhe
Go ahead and read it
**APPROACH**

My thought was to make a new vector ans and then seperate the numbefr in num array into odd and even. And then in another for loop I use another pointer K. id k is even i add the number from even array.or else i add the number from odd array.
**Complexity**

- Time complexity:
O(n) as we are iterating the entire array once

- Space complexity:
O(n) we use a vector ans to store the result

**Approach**

I use two pointers, i for even indices and j for odd indices. I traverse the array, and whenever I find an odd number at an even index and an even number at an odd index, I swap them. I continue this process, moving both pointers by 2 each time, until all numbers are in their correct parity positions

Didnt strike this at first and later i thought in follow up.

_Explanation source: [original post](https://leetcode.com/problems/sort-array-by-parity-ii/solutions/7431490/)_

```java
import java.util.*;

public class Solution0922_SortArrayByParityIi_Approach3 {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        int i = 0, j = 1;
        while (i < n && j < n) {
            if (nums[i] % 2 == 0) i += 2;
            else if (nums[j] % 2 == 1) j += 2;
            else {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i += 2;
                j += 2;
            }
        }
        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0922_SortArrayByParityIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0922_sort_array_by_parity_ii/java/Solution0922_SortArrayByParityIi_Approach1Test.java)
- [`Solution0922_SortArrayByParityIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0922_sort_array_by_parity_ii/java/Solution0922_SortArrayByParityIi_Approach2Test.java)
- [`Solution0922_SortArrayByParityIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0922_sort_array_by_parity_ii/java/Solution0922_SortArrayByParityIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
