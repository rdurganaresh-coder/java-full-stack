<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1262 — Greatest Sum Divisible by Three

### *Dynamic Programming · Array, Dynamic Programming, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1262** | 🟡 Medium | Array, Dynamic Programming, Greedy, Sorting | [`Solution1262_GreatestSumDivisibleByThree_Approach1.java`](./Solution1262_GreatestSumDivisibleByThree_Approach1.java) · [`Solution1262_GreatestSumDivisibleByThree_Approach2.java`](./Solution1262_GreatestSumDivisibleByThree_Approach2.java) · [`Solution1262_GreatestSumDivisibleByThree_Approach3.java`](./Solution1262_GreatestSumDivisibleByThree_Approach3.java) | [Open Problem](https://leetcode.com/problems/greatest-sum-divisible-by-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the**maximum possible sum** of elements of the array such that it is divisible by three_.

**Example 1:**
    
    
    **Input:** nums = [3,6,5,1,8]
    **Output:** 18
    **Explanation:** Pick numbers 3, 6, 1 and 8 their sum is 18 (maximum sum divisible by 3).

**Example 2:**
    
    
    **Input:** nums = [4]
    **Output:** 0
    **Explanation:** Since 4 is not divisible by 3, do not pick any number.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,4]
    **Output:** 12
    **Explanation:** Pick numbers 1, 3, 4 and 4 their sum is 12 (maximum sum divisible by 3).
    

**Constraints:**

  * `1 <= nums.length <= 4 * 10^4`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1262_GreatestSumDivisibleByThree_Approach1.java`](./Solution1262_GreatestSumDivisibleByThree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to find the maximum possible sum from an array of numbers where that sum must be divisible by 3. The challenge is that we can't just take all numbers - we need to strategically exclude some numbers to make the sum divisible by 3 while losing as little total value as possible.

**Key Insight:** Instead of trying all possible combinations (which would be too slow), we track the best possible sums for each remainder when divided by 3.

---

The trick is to realize that every number falls into one of three categories when divided by 3: remainder 0, 1, or 2. Numbers with remainder 0 are always good to take, but with remainders 1 and 2, we need to be careful about how we combine them.

We maintain three values representing the maximum sum we can achieve for each possible remainder (0, 1, 2). For each new number, we update these values by considering what happens when we add this number to our existing best sums.
> We keep track of dp[0], dp[1], dp[2] where dp[i] stores the maximum sum that gives remainder i when divided by 3. For each new number, we update all three values by considering adding this number to each of our current best sums.

We don't need to remember which specific numbers we took - we only care about the remainder and the total sum. This reduces a seemingly complex selection problem to simple state transitions.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- All numbers: 3, 6, 5, 1, 8
- Total sum = 23 (remainder 2 when divided by 3)
- Remove 5 (remainder 2) to get sum 18 (3+6+1+8)
- **Answer:** 18

**💠 **Example 2**

**Analysis:**
- Only number 4 gives remainder 1
- To make sum divisible by 3, we must take no numbers
- **Answer:** 0

**💠 **Example 3**

**Analysis:**
- All numbers: 1, 2, 3, 4, 4
- Total sum = 14 (remainder 2)
- Remove 2 (remainder 2) to get sum 12 (1+3+4+4)
- **Answer:** 12

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZING THE DP ARRAY</span>**

**What this means:**
- **dp[0]** = maximum sum that gives remainder 0 when divided by 3
- **dp[1]** = maximum sum that gives remainder 1 when divided by 3
- **dp[2]** = maximum sum that gives remainder 2 when divided by 3

**Initially:** All values are 0, meaning we start with an empty selection (sum = 0, remainder = 0)

**Simply put:** We're tracking the best possible outcome for each "remainder category" as we process each number.

---

**<span style="color:#1E90FF">STEP 2: PROCESSING EACH NUMBER</span>**

**Why we clone:**
- We need to process all combinations based on the state BEFORE considering the current number
- If we update dp directly, we might use a value that was already updated in the same iteration
- This ensures we consider adding the current number to each of the previous best sums, not to sums that already include it

**Think of it like:** Making a copy of your current progress before trying to improve it with the new number.

---

**<span style="color:#1E90FF">STEP 3: UPDATING ALL POSSIBLE COMBINATIONS</span>**

**Example of how it works:**
Suppose current state: dp = [9, 7, 5] (best sums for remainders 0,1,2)
We process number 4 (remainder 1):

- Add to sum=9 (remainder 0): newSum=13, remainder=1 → update dp[1] to max(7,13)=13
- Add to sum=7 (remainder 1): newSum=11, remainder=2 → update dp[2] to max(5,11)=11
- Add to sum=5 (remainder 2): newSum=9, remainder=0 → update dp[0] to max(9,9)=9

**The logic:** For every possible "starting remainder", we calculate what happens when we add the current number, then update the appropriate remainder bucket if we found a better sum.

---

**<span style="color:#1E90FF">STEP 4: RETURNING THE RESULT</span>**

**Why dp[0]:** Because we want the maximum sum divisible by 3, which by definition has remainder 0 when divided by 3.

**What we've achieved:** After processing all numbers, dp[0] contains the best possible sum that meets our divisibility requirement.

---

**Let's trace through a simple example `[3, 1, 2]`**

**Initial:** dp = [0, 0, 0]

**Process 3 (remainder 0):**
- Add to 0: newSum=3, remainder=0 → dp[0]=3
- dp becomes [3, 0, 0]

**Process 1 (remainder 1):**
- Add to 3: newSum=4, remainder=1 → dp[1]=4
- Add to 0: newSum=1, remainder=1 → dp[1]=max(4,1)=4
- Add to 0: newSum=1, remainder=1 → no change
- dp becomes [3, 4, 0]

**Process 2 (remainder 2):**
- Add to 3: newSum=5, remainder=2 → dp[2]=5
- Add to 4: newSum=6, remainder=0 → dp[0]=max(3,6)=6
- Add to 0: newSum=2, remainder=2 → dp[2]=max(5,2)=5
- dp becomes [6, 4, 5]

**Final answer:** 6 (from 3+1+2)

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/greatest-sum-divisible-by-three/solutions/7369450/)_

```java
import java.util.*;

public class Solution1262_GreatestSumDivisibleByThree_Approach1 {

    public int maxSumDivThree(int[] nums) {
        // Use v[0], v[1], v[2] to represent a, b, c respectively.
        List<Integer>[] v = new List[3];
        for (int i = 0; i < 3; ++i) {
            v[i] = new ArrayList<Integer>();
        }
        for (int num : nums) {
            v[num % 3].add(num);
        }
        Collections.sort(v[1], (a, b) -> b - a);
        Collections.sort(v[2], (a, b) -> b - a);

        int ans = 0;
        int lb = v[1].size();
        int lc = v[2].size();
        for (int cntb = lb - 2; cntb <= lb; ++cntb) {
            if (cntb >= 0) {
                for (int cntc = lc - 2; cntc <= lc; ++cntc) {
                    if (cntc >= 0 && (cntb - cntc) % 3 == 0) {
                        ans = Math.max(
                            ans,
                            getSum(v[1], 0, cntb) + getSum(v[2], 0, cntc)
                        );
                    }
                }
            }
        }
        return ans + getSum(v[0], 0, v[0].size());
    }

    public int getSum(List<Integer> list, int start, int end) {
        int sum = 0;
        for (int i = start; i < end; ++i) {
            sum += list.get(i);
        }
        return sum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1262_GreatestSumDivisibleByThree_Approach2.java`](./Solution1262_GreatestSumDivisibleByThree_Approach2.java)

```java
import java.util.*;

public class Solution1262_GreatestSumDivisibleByThree_Approach2 {

    public int maxSumDivThree(int[] nums) {
        // Use v[0], v[1], v[2] to represent a, b, c respectively.
        List<Integer>[] v = new List[3];
        for (int i = 0; i < 3; ++i) {
            v[i] = new ArrayList<Integer>();
        }
        for (int num : nums) {
            v[num % 3].add(num);
        }
        Collections.sort(v[1], (a, b) -> b - a);
        Collections.sort(v[2], (a, b) -> b - a);

        int tot = Arrays.stream(nums).sum();
        int remove = Integer.MAX_VALUE;

        if (tot % 3 == 0) {
            remove = 0;
        } else if (tot % 3 == 1) {
            if (v[1].size() >= 1) {
                remove = Math.min(remove, v[1].get(v[1].size() - 1));
            }
            if (v[2].size() >= 2) {
                remove = Math.min(
                    remove,
                    v[2].get(v[2].size() - 2) + v[2].get(v[2].size() - 1)
                );
            }
        } else {
            if (v[1].size() >= 2) {
                remove = Math.min(
                    remove,
                    v[1].get(v[1].size() - 2) + v[1].get(v[1].size() - 1)
                );
            }
            if (v[2].size() >= 1) {
                remove = Math.min(remove, v[2].get(v[2].size() - 1));
            }
        }

        return tot - remove;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1262_GreatestSumDivisibleByThree_Approach3.java`](./Solution1262_GreatestSumDivisibleByThree_Approach3.java)

```java
import java.util.*;

public class Solution1262_GreatestSumDivisibleByThree_Approach3 {

    public int maxSumDivThree(int[] nums) {
        int[] f = { 0, Integer.MIN_VALUE, Integer.MIN_VALUE };
        for (int num : nums) {
            int[] g = new int[3];
            System.arraycopy(f, 0, g, 0, 3);
            for (int i = 0; i < 3; ++i) {
                g[(i + (num % 3)) % 3] = Math.max(
                    g[(i + (num % 3)) % 3],
                    f[i] + num
                );
            }
            f = g;
        }
        return f[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1262_GreatestSumDivisibleByThree_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1262_greatest_sum_divisible_by_three/java/Solution1262_GreatestSumDivisibleByThree_Approach1Test.java)
- [`Solution1262_GreatestSumDivisibleByThree_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1262_greatest_sum_divisible_by_three/java/Solution1262_GreatestSumDivisibleByThree_Approach2Test.java)
- [`Solution1262_GreatestSumDivisibleByThree_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1262_greatest_sum_divisible_by_three/java/Solution1262_GreatestSumDivisibleByThree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
