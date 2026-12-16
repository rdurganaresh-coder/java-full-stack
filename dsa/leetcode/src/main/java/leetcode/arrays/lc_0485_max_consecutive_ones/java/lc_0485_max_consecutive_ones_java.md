<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #485 — Max Consecutive Ones

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#485** | 🟢 Easy | Array | [`Solution0485_MaxConsecutiveOnes_Approach1.java`](./Solution0485_MaxConsecutiveOnes_Approach1.java) · [`Solution0485_MaxConsecutiveOnes_Approach2.java`](./Solution0485_MaxConsecutiveOnes_Approach2.java) · [`Solution0485_MaxConsecutiveOnes_Approach3.java`](./Solution0485_MaxConsecutiveOnes_Approach3.java) | [Open Problem](https://leetcode.com/problems/max-consecutive-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary array `nums`, return _the maximum number of consecutive_`1` _'s in the array_.

**Example 1:**
    
    
    **Input:** nums = [1,1,0,1,1,1]
    **Output:** 3
    **Explanation:** The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
    

**Example 2:**
    
    
    **Input:** nums = [1,0,1,1,0,1]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 98% .... Easier than you can imagine — [`Solution0485_MaxConsecutiveOnes_Approach1.java`](./Solution0485_MaxConsecutiveOnes_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

This is a very easy solution

Will be taking the max count and a current cnt initialising them to 0

For every consecutive 1 we increase the count

When our enemy 0 enters u gotta break it to pieces by making the current count to 0

And by storing the maximum of cnt and maxcnt in maxcnt we will be having our required answer

**Complexity**

- Time complexity:
        O(N)

- Space complexity:
        O(1)

_Explanation source: [original post](https://leetcode.com/problems/max-consecutive-ones/solutions/8381732/)_

```java
import java.util.*;

public class Solution0485_MaxConsecutiveOnes_Approach1 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCnt = 0;
        int curCnt = 0;
        for(int n : nums){
            if(n == 1)
                curCnt++;
            else{
                maxCnt = Math.max(maxCnt, curCnt);
                curCnt = 0;
            }
        }
        return maxCnt>curCnt ? maxCnt : curCnt;
    }
}
```

### 💡 Approach 2: 【Video】Simple counting and Sliding Window - 2 solutions — [`Solution0485_MaxConsecutiveOnes_Approach2.java`](./Solution0485_MaxConsecutiveOnes_Approach2.java)

#### 📝 Explanation

**Intuition**

Just counting 1

---

**Solution Video**

If you don't understand my language, please click the gear icon in the bottom-right corner, select Audio Track, and choose English. (I usually create videos in English)

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

I'll show you two ways to solve this question.

**Solution 1**

Simply, if we count `1` from index `0` until we find `0`, we will find max consecutive ones.

We have two variables.

`res` is return value
`count` is current consecutive ones

**At index 0, we found `1`. Add `1` to `count`, then update `res` if `count` is larger than `res`.**

Next

At index `3`, we found `0`. In that case, we should stop counting ones. From next `1`, it will be a new start to count, so we reset `count` to `0`.

Next, I'll speed up.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Solution 2**

Actually, it's almost the same idea of solution 1. We will apply sliding window concept to this question.

When right pointer found `1`, just update `res` with

At index `0`.

Now, right pointer found `0`. In that case, we can't count consecutive ones. That's why we move left pointer to the position of `right + 1`.

Next

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/max-consecutive-ones/solutions/6841744/)_

```java
import java.util.*;

public class Solution0485_MaxConsecutiveOnes_Approach2 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int count = 0;

        for (int n : nums) {
            if (n == 0) {
                count = 0;
            } else {
                count++;
            }

            if (res < count) {
                res = count;
            }
        }

        return res;        
    }
}
```

### 💡 Approach 3: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution0485_MaxConsecutiveOnes_Approach3.java`](./Solution0485_MaxConsecutiveOnes_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a binary array:

We need to find the **maximum number of consecutive 1s**.

---

**Example**

Answer:

---

**Another Example**

---

**⚙️ Approach: Counting Streak**

**🔥 Key Idea**

Keep counting consecutive 1s.

If we see:

Track maximum count.

---

**🔄 Algorithm**

1️⃣ Initialize:

2️⃣ Traverse array:

3️⃣ Return ans

---

**📌 Step-by-Step Example**

Process:

Final:

---

**⏱️ Complexity Analysis**

**Time Complexity**

Single traversal.

---

**Space Complexity**

No extra space.

---

**💻 Code**

---

**✅ Key Idea**

Efficient **O(n) time and O(1) space solution**.

---

_Explanation source: [original post](https://leetcode.com/problems/max-consecutive-ones/solutions/7860640/)_

```java
import java.util.*;

public class Solution0485_MaxConsecutiveOnes_Approach3 {
    public int findMaxConsecutiveOnes(int[] nums) {

        int count = 0, ans = 0;

        for (int num : nums) {
            if (num == 1) {
                count++;
            } else {
                count = 0;
            }
            ans = Math.max(count, ans);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0485_MaxConsecutiveOnes_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0485_max_consecutive_ones/java/Solution0485_MaxConsecutiveOnes_Approach1Test.java)
- [`Solution0485_MaxConsecutiveOnes_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0485_max_consecutive_ones/java/Solution0485_MaxConsecutiveOnes_Approach2Test.java)
- [`Solution0485_MaxConsecutiveOnes_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0485_max_consecutive_ones/java/Solution0485_MaxConsecutiveOnes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
