<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3041 — Maximize Consecutive Elements in an Array After Modification

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3041** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1.java`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1.java) · [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2.java`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2.java) · [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3.java`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of **positive** integers.

Initially, you can increase the value of **any** element in the array by **at most** `1`.

After that, you need to select **one or more** elements from the final array such that those elements are **consecutive** when sorted in increasing order. For example, the elements `[3, 4, 5]` are consecutive while `[3, 4, 6]` and `[1, 1, 2, 3]` are not.

Return _the**maximum** number of elements that you can select_.

**Example 1:**
    
    
    **Input:** nums = [2,1,5,1,1]
    **Output:** 3
    **Explanation:** We can increase the elements at indices 0 and 3. The resulting array is nums = [3,1,5,2,1].
    We select the elements [_**3**_ ,_**1**_ ,5,_**2**_ ,1] and we sort them to obtain [1,2,3], which are consecutive.
    It can be shown that we cannot select more than 3 consecutive elements.

**Example 2:**
    
    
    **Input:** nums = [1,4,7,10]
    **Output:** 1
    **Explanation:** The maximum consecutive elements that we can select is 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1.java`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1.java)

```java
import java.util.*;

public class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1 {

    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> dp = new HashMap<>();
        int ans = 0;
        for (int x : nums) {
            dp.put(
                x + 1,
                Math.max(dp.getOrDefault(x + 1, 0), dp.getOrDefault(x, 0) + 1)
            );
            dp.put(
                x,
                Math.max(dp.getOrDefault(x, 0), dp.getOrDefault(x - 1, 0) + 1)
            );
            ans = Math.max(ans, Math.max(dp.get(x), dp.get(x + 1)));
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✅ Keep or Bump | Beats 100% — [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2.java`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2.java)

#### 📝 Explanation

**Sort, then grow runs.**
Every number ends up as  or , and we want the longest run of consecutive values. After sorting, a number can only extend a run that ends just below it.

Here's Example 1 sorted , each row one number with its two choices:

**The best run ending at each value.**
Let  be the longest run ending at . A number  either moves up and extends the run ending at , or stays and extends the run ending at :

**Bump first.**
The bump has to read  before this same number writes it, otherwise one number counts twice. Example 1, sorted:

But we can do better.

**Only two runs can still grow | Beats 100%**

Every later number is at least , so it can only build on the runs ending at  and . Keep just those two,  and , and update them by the gap to the next number:

_Explanation source: [original post](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/solutions/8618454/)_

```java
import java.util.*;

public class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2 {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int best = 1, keep = 1, bump = 1, last = -10;
        for (int x : nums) {
            switch (x - last) {
                case 0 -> bump = keep + 1;  // x repeat: bump it on top of keep
                case 1 -> { keep++; bump++; }  // x extends keep, x + 1 extends bump
                case 2 -> { keep = bump + 1; bump = 1; }  // x extends bump, x + 1 starts over
                default -> keep = bump = 1;
            }
            best = Math.max(best, Math.max(keep, bump));
            last = x;
        }
        return best;
    }
}
```

### 💡 Approach 3: 269ms | Beats 51.46% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3.java`](./Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. First, sort the array so we can process numbers in increasing order.

2. Use a map `dp` to store the longest consecutive sequence ending at each value.

3. For every number:
   - Increase it by 1: Extend the sequence ending at `num` and store the new length at `num + 1`.
   - Keep it unchanged: Extend the sequence ending at `num - 1` and store the new length at `num`.

4. Update `ans` with the maximum length after both operations.

5. Return `ans` as the longest consecutive sequence we can build.

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/solutions/8618544/)_

```java
import java.util.*;

public class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3 {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> dp = new HashMap<>();
        int ans = 0;
        for (int num : nums) {
            dp.put(num + 1, dp.getOrDefault(num, 0) + 1);
            dp.put(num, dp.getOrDefault(num - 1, 0) + 1);
            ans = Math.max(ans, Math.max(dp.get(num), dp.get(num + 1)));
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/java/Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1Test.java)
- [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/java/Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2Test.java)
- [`Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3041_maximize_consecutive_elements_in_an_array_after_modification/java/Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
