<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2294 — Partition Array Such That Maximum Difference Is K

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2294** | 🟡 Medium | Array, Greedy, Sorting | [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1.java`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1.java) · [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2.java`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2.java) · [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3.java`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You may partition `nums` into one or more **subsequences** such that each element in `nums` appears in **exactly** one of the subsequences.

Return _the**minimum** number of subsequences needed such that the difference between the maximum and minimum values in each subsequence is **at most** _`k` _._

A **subsequence** is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [3,6,1,2,5], k = 2
    **Output:** 2
    **Explanation:**
    We can partition nums into the two subsequences [3,1,2] and [6,5].
    The difference between the maximum and minimum value in the first subsequence is 3 - 1 = 2.
    The difference between the maximum and minimum value in the second subsequence is 6 - 5 = 1.
    Since two subsequences were created, we return 2. It can be shown that 2 is the minimum number of subsequences needed.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3], k = 1
    **Output:** 2
    **Explanation:**
    We can partition nums into the two subsequences [1,2] and [3].
    The difference between the maximum and minimum value in the first subsequence is 2 - 1 = 1.
    The difference between the maximum and minimum value in the second subsequence is 3 - 3 = 0.
    Since two subsequences were created, we return 2. Note that another optimal solution is to partition nums into the two subsequences [1] and [2,3].
    

**Example 3:**
    
    
    **Input:** nums = [2,2,4,5], k = 0
    **Output:** 3
    **Explanation:**
    We can partition nums into the three subsequences [2,2], [4], and [5].
    The difference between the maximum and minimum value in the first subsequences is 2 - 2 = 0.
    The difference between the maximum and minimum value in the second subsequences is 4 - 4 = 0.
    The difference between the maximum and minimum value in the third subsequences is 5 - 5 = 0.
    Since three subsequences were created, we return 3. It can be shown that 3 is the minimum number of subsequences needed.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `0 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1.java`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1.java)

```java
import java.util.*;

public class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1 {

    public int partitionArray(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = 1;
        int rec = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] - rec > k) {
                ans++;
                rec = nums[i];
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: 3 Approach || Very Easy Example to Understand Question|| English + Bhai Lang + dry runs/illustration — [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2.java`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2.java)

#### 📝 Explanation

**Video Explanation**

<details>
	<summary>Note</summary>

We will use the same concept as yesterday's POTD problem [2966](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/description)
If You had read mine [yesterday's solution post](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/6855832/very-very-easy-with-a-little-bit-comedic-example-scenario-additional-diagram-illustration), this question will be more easily understood

</details>

**Thinking Analogy**

> I recommend you to check out the example i forged to get a better grasp over question [ in lecture Notes Section ]

<details>
<summary>English (Click to view)</summary>

Okay we need to create minimum possible groups such that the `biggest number` - `smallest number` <= `k`

**First to Minimize the groups, we need as much as possible elements in a same group, but...
How do we choose those elements ?**
Simple Just put together similar or close/near elements together
i.e. sort the elements and you can find the closest element possible to group smallest you choosed

**How to measure if a element is close to another ?**
Just Check difference between `current element to smallest element` in the group you are trying to fit `cur_element`, if difference between them is lesser than `k` put the element in that group

Or in Maths terms we can say the numbers we can put with smallest will be under the range of `smallest number + maximum allowed difference` = `nums[i] + k`

e.g. let say we have an `arr[] = {1,3,4,6,10,11,12,13,14,15}` `k = 4`

now what would be the elements we can put if we create a group with `1` as minimum in it,
Max Range where that group can hold is `1 + k` => `1 + 4` = `5`
means Grp-1 `range = [1, 5]`
so remove those from arr and put in `Grp-1 = {1,3,4}`

now current `arr = {6,10,11,12,13,14,15}`

Now Search for next smallest elements to start next group i.e. `6` Max Range will be `6+k` = `6  + 4` = `10`
Means Grp-2 range = `[6, 10]`
so remove ranged element from arr and put in `Grp-2 = {6,10}`

now current `arr = {11,12,13,14,15}`
for Grp-3 smallest starting element will be `11`
Max Range = `[11, 11+k]` => `[11, 15]`
so remove ranged element from arr and put in `Grp-3 = {11,12,13,14,15}`

`arr = {}` so minimum possible group came to be `3`

</details>

>

<details>
<summary>Hinglish Bhai Style (Click to view)</summary>

Accha sun, humein kya karna hai — **minimum possible groups banani hai** aise ki `biggest number` - `smallest number` <= `k` ho

**Ab agar groups ko minimum rakhna hai, toh obviously humein ek group mein jitne jyada possible ho utne elements bharne padenge...
Lekin ye elements chune kaise?**
Simple bhai — **jo elements similar ya close hai unko ek hi group mein daalo**
Isliye sabse pehle kya karna hai? **Sort kar le array**
Phir dekhte jao ki kis element ko kis group mein daala jaa sakta hai.

**Ab ye check kaise kare ki koi element close hai ya nahi kisi group ke?**
Easy — bas difference check karo `current element` aur **us group ke smallest element** ke beech.
Agar difference <= `k` hai toh daal do bhai usi group mein. Easy logic.

Maths mein bole toh, hum keh sakte hain:
Kisi number ke saath hum max `nums[i] + k` tak ke numbers daal sakte hain.

---

**Example le ke dekhte hain bhai:**

`arr[] = {1,3,4,6,10,11,12,13,14,15}`, `k = 4`

Ab maan lete hain humne `1` ko le ke ek group banana start kiya
Toh max range ho sakta hai: `1 + k` => `1 + 4` = `5`
Matlab Grp-1 ka range = `[1, 5]`

Toh bhai jo is range mein fit ho jaayein unko daal do:
`Grp-1 = {1, 3, 4}`

Ab bacha kya?
`arr = {6, 10, 11, 12, 13, 14, 15}`

Ab next smallest lete hain i.e. `6`
Uske liye max range = `6 + 4` = `10`
Toh `Grp-2 = [6,10]`
Final group: `Grp-2 = {6, 10}`

Ab bacha: `arr = {11,12,13,14,15}`
Next smallest hai `11`, uska max range = `11 + 4` = `15`
Toh `Grp-3 = {11, 12, 13, 14, 15}`

Bhai ab array khali ho gaya —
Toh **minimum possible groups = 3**

🔥🔥 Logic clear hai bhai. Bas sort kar, range pakad aur group bana daal — masti mein kaam ho jaayega!

</details>

**Lecture Notes**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

Question Understanding
<details>
<summary>Click to view</summary>

</details>

>

**Beatifully crafted** easy example to solve this question + **dry Run**
<details>
<summary>Click to view</summary>

</details>

>

**How to Optimize it further ?** (*traverse on number line*)
<details>
<summary>Click to view</summary>

</details>

_Explanation source: [original post](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859814/)_

```java
import java.util.*;

public class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2 {
    public int partitionArray(int[] power, int k) {
        Arrays.sort(power);
        int count = 0;
        int i = 0;

        while (i < power.length) {
            int start = power[i];
            // group range: [start, start + k]
            while (i < power.length && power[i] <= start + k) {
                i++;
            }
            count++;
        }

        return count;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3.java`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3.java)

#### 📝 Explanation

---
----

**💡 Intuition**

To group elements such that the maximum difference within any group is at most `k`, sort the array and use a greedy approach. Start a new group when the difference between the current element and the first element of the group exceeds `k`.

---

**🧠 Approach**

1. **Sort the array** to ensure elements are in increasing order.
2. Use two pointers:

   * `l` marks the start of the current group.
   * Iterate through the array; if `nums[i] - nums[l] > k`, increment the group count and reset `l = i`.
3. Return the count of groups.

---

**⏱️ Complexity**

* **Time complexity:** $O(n \log n)$ for sorting.
* **Space complexity:** $O(1)$ (in-place sorting and constant extra space).

---

**✅ Code**

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6861444/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3 {
  public int partitionArray(int[] nums, int k) {
    Arrays.sort(nums);
    int ans = 1, l = 0;
    for (int i = 1; i < nums.length; i++) {
      if (nums[i] - nums[l] > k) {
        ans++;
        l = i;
      }
    }
    return ans;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/java/Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1Test.java)
- [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/java/Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2Test.java)
- [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/java/Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
