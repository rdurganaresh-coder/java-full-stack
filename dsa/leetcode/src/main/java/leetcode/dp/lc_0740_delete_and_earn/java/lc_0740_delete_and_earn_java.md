<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #740 — Delete and Earn

### *Dynamic Programming · Array, Hash Table, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#740** | 🟡 Medium | Array, Hash Table, Dynamic Programming | [`Solution0740_DeleteAndEarn.java`](./Solution0740_DeleteAndEarn.java) | [Open Problem](https://leetcode.com/problems/delete-and-earn/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. You want to maximize the number of points you get by performing the following operation any number of times:

  * Pick any `nums[i]` and delete it to earn `nums[i]` points. Afterwards, you must delete **every** element equal to `nums[i] - 1` and **every** element equal to `nums[i] + 1`.



Return _the**maximum number of points** you can earn by applying the above operation some number of times_.

**Example 1:**
    
    
    **Input:** nums = [3,4,2]
    **Output:** 6
    **Explanation:** You can perform the following operations:
    - Delete 4 to earn 4 points. Consequently, 3 is also deleted. nums = [2].
    - Delete 2 to earn 2 points. nums = [].
    You earn a total of 6 points.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,3,3,3,4]
    **Output:** 9
    **Explanation:** You can perform the following operations:
    - Delete a 3 to earn 3 points. All 2's and 4's are also deleted. nums = [3,3].
    - Delete a 3 again to earn 3 points. nums = [3].
    - Delete a 3 once more to earn 3 points. nums = [].
    You earn a total of 9 points.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0740_DeleteAndEarn.java`](./Solution0740_DeleteAndEarn.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I\'m adding my top down approach cause it seems that all solutions are going bottom up,

_Explanation source: [original post](https://leetcode.com/problems/delete-and-earn/solutions/284609/)_

```java
import java.util.*;

public class Solution0740_DeleteAndEarn {
    public int deleteAndEarn(int[] nums) {
        Map<Integer, Integer> counter = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            counter.put(nums[i], counter.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer> numsList = new ArrayList<>(counter.keySet());
        Collections.sort(numsList);

        int earnOne = 0;
        int earnTwo = 0;
        for (int i = 0; i < numsList.size(); i++) {
            int curEarn = numsList.get(i) * counter.get(numsList.get(i));
            if (i > 0 && numsList.get(i) == numsList.get(i - 1) + 1) {
                int temp = earnTwo;
                earnTwo = Math.max(earnOne + curEarn, earnTwo);
                earnOne = temp;
            } else {
                earnOne = earnTwo;
                earnTwo += curEarn;
            }
        }
        return earnTwo;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0740_DeleteAndEarnTest.java`](../../../../../../test/java/leetcode/dp/lc_0740_delete_and_earn/java/Solution0740_DeleteAndEarnTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
