<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3397 — Maximum Number of Distinct Elements After Operations

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3397** | 🟡 Medium | Array, Greedy, Sorting | [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1.java`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1.java) · [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2.java`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2.java) · [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3.java`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

You are allowed to perform the following **operation** on each element of the array **at most** _once_ :

  * Add an integer in the range `[-k, k]` to the element.



Return the **maximum** possible number of **distinct** elements in `nums` after performing the **operations**.

**Example 1:**

**Input:** nums = [1,2,2,3,3,4], k = 2

**Output:** 6

**Explanation:**

`nums` changes to `[-1, 0, 1, 2, 3, 4]` after performing operations on the first four elements.

**Example 2:**

**Input:** nums = [4,4,4,4], k = 1

**Output:** 3

**Explanation:**

By adding -1 to `nums[0]` and 1 to `nums[1]`, `nums` changes to `[3, 5, 4, 4]`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1.java`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1.java)

```java
import java.util.*;

public class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1 {

    public int maxDistinctElements(int[] nums, int k) {
        Arrays.sort(nums);
        int cnt = 0;
        int prev = Integer.MIN_VALUE;
        for (int num : nums) {
            int curr = Math.min(Math.max(num - k, prev + 1), num + k);
            if (curr > prev) {
                cnt++;
                prev = curr;
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 2: ✅Pick the Smallest [C++/Python/Java] — [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2.java`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2.java)

#### 📝 Explanation

**🚀 Using Greedy**

- The approach here is to firstly **sort** the array, as this allows us to deal with elements with the **lowest values** first.
- Then we need to greedily pick the **smallest distinct element available**, which is either `nums[i] - k` or `nums[i - 1] + 1`,
    - As we can reduce atmost `k`, `nums[i] - k` is an option.
    - As we can reduce any value between `[-k, k]`, picking the `last element + 1`, would also be **distinct** and the **lowest value available**.
- So we simply confirm that our `l` doesn't exceed `x + k`, and then we add this element as **distinct** to our total count `ans`.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/solutions/7282898/)_

```java
import java.util.*;

public class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2 {
    public int maxDistinctElements(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = 0, prev = (int)-1e9;

        for (int x : nums) {
            int l = Math.max(x - k, prev + 1);
            if (l <= x + k) {
                prev = l;
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🤔 Still confused? See it INSTANTLY clear! | 100% Beats | Java / C++ — [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3.java`](./Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

> 🎯 Java Solutions Only - My main language for Solving Leetcode Problems
**Approach**

**Approach**

**<span style="color:green">PART 1</span>**

**THE ESSENCE OF THE PROBLEM**

We have an array of numbers and can add any integer from -k to +k to each element at most once. We need to maximize the number of distinct elements in the final array.

**Key Insight:** We can "shift" duplicate numbers to different values within their allowed range to make them unique.

---

**EXAMPLES OF WORK**

**Example 1**

**Analysis:**
- Without changes: [1,2,2,3,3,4] → 4 distinct numbers
- With changes: [-1,0,1,2,3,4] → 6 distinct numbers
- **Answer:** 6

**Example 2**

**Analysis:**
- Each 4 can become 3, 4, or 5
- Maximum possible: [3,4,5,5] → 3 distinct numbers
- **Answer:** 3

**Example 3**

**Analysis:**
- All numbers already distinct, no changes needed
- **Answer:** 3

---

**WHY SIMPLE APPROACHES DON'T WORK**

**❌ Attempt 1: Just remove duplicates**

Doesn't use the ±k operation to transform duplicates into unique values.

**❌ Attempt 2: Random changes**

Might make two duplicates collide into the same new value.

**❌ Attempt 3: Sort and brute force ranges**

Would timeout for n=100,000 and any k>0.

---

**KEY OBSERVATION**

<span style="color:#2E86AB; font-weight:bold">🎯 We should process numbers in sorted order and greedily assign the smallest possible unique value to each number.</span>

**The breakthrough:** By sorting and always choosing the minimum available value within each number's range, we maximize how many unique values we can create.

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why smallest possible value?</span>

Choosing the smallest available value leaves more "space" for subsequent numbers to find unique values, preventing conflicts down the line.

---

**REAL-WORLD ANALOGY**

Imagine you're assigning seats in a theater to groups of friends. Each group can sit in their preferred section ±2 rows. If you give the first group the best seats they can get, the next group might not find seats. But if you give each group the worst seats they'll accept, everyone gets seated.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:red">STEP 1</span>**

**Early optimization:** If the array length is ≤ 2k+1, we can guarantee all elements become distinct. Each number can transform into 2k+1 different values, so if we have fewer numbers than available slots, all can be unique.

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why `k * 2 + 1?`?</span>
**Because each number can only be shifted in the range ±k from the original value.**

If all the numbers are the same (for example, all = X), then after the changes they can only become:
- Minimum: X - k
- Maximum: X + k

Total possible unique values: `(X + k) - (X - k) + 1 = 2k + 1`

**Example:** [4,4,4,4], k=1
- Range: from 3 to 5
- Possible values: 3, 4, 5
- Maximum unique: 3 (which is equal to 2x1 + 1)

Even if there are more than 2k+1 numbers, it is impossible to get more unique values - they will be repeated.

---

**<span style="color:red">STEP 2</span>**

**Sort the array:** Processing numbers in ascending order allows us to greedily assign the smallest available unique values without looking back.

---

**<span style="color:red">STEP 3</span>**

**Initialize tracking variables:**
- `current` = the last unique value we assigned (starts at minimum possible)
- `res` = count of distinct elements we've created so far

---

**<span style="color:red">STEP 4</span>**

**Calculate target value for current number:**
- `current + 1` = the next available unique value we want
- `num - k` = the smallest value this number can become
- We take the maximum because we can't go below the number's minimum allowed value

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why Math.max()?</span>

We need the target to be both:
1. **Unique** (≥ current + 1)
2. **Within range** (≥ num - k)

If these conflict, we prioritize being within range.

---
**<span style="color:red">STEP 5 - THE CORE LOGIC</span>**

**WHAT'S HAPPENING HERE**

We calculated `target` - the smallest unique value we WANT to assign to this number. Now we check if this target is actually POSSIBLE.

**BREAKDOWN**

**Condition: `target <= num + k`**

- `num + k` = maximum value this number can become
- We check if our desired target is within the allowed range

**If TRUE - we can assign the target**

**If FALSE - we CANNOT make it unique**

- We just move our pointer forward without counting a new unique
- We take the maximum because we need to maintain the sequence

---

**CONCRETE EXAMPLES**

**Example 1: SUCCESS CASE**

- `target = max(3+1, 5-2) = max(4, 3) = 4`
- Check: `4 <= 5+2` → `4 <= 7` ✅ TRUE
- **We assign 4 to this number** → `current=4, res++`

**Example 2: FAILURE CASE**

- `target = max(8+1, 10-1) = max(9, 9) = 9`
- Check: `9 <= 10+1` → `9 <= 11` ✅ TRUE
- Wait, this should be TRUE! Let me fix the example:

**Example 2 (CORRECTED): REAL FAILURE CASE**

Actually this works: `target=9` and `9 <= 11` ✅

**Let me find a real failure case:**

- `target = max(15+1, 10-2) = max(16, 8) = 16`
- Check: `16 <= 10+2` → `16 <= 12` ❌ FALSE
- **We CANNOT assign 16** → `current = max(15, 10) = 15`

---

**WHY FAILURE HAPPENS**

Failure occurs when the number is TOO SMALL compared to where we are in the sequence.

If `current` is already very high, but `num` is small with small `k`, we cannot "jump back" to make it unique.

**Visual example:**

- We want: target=16 (to be unique)
- But 10 can only become: 8,9,10,11,12
- Maximum possible: 12
- **We want 16 but can only reach 12** → IMPOSSIBLE

So we just note that we saw number 10 and move on.

---

**SUMMARY**

- **TRUE** = We can make this number unique with our target value
- **FALSE** = This number is too "behind" to catch up and become unique
- In failure case, we don't count it as new unique, but we still update `current` to maintain our position in the number sequence

---

**WORKING EXAMPLE ON "[1,2,2,3,3,4], k=2"**

**Sorted array:** [1,2,2,3,3,4]**

**Processing:**
- num=1: target = max(MIN+1, 1-2) = max(1, -1) = 1 → within [1-2,1+2]=[-1,3] ✅ → current=1, res=1
- num=2: target = max(1+1, 2-2) = max(2, 0) = 2 → within [0,4] ✅ → current=2, res=2
- num=2: target = max(2+1, 2-2) = max(3, 0) = 3 → within [0,4] ✅ → current=3, res=3
- num=3: target = max(3+1, 3-2) = max(4, 1) = 4 → within [1,5] ✅ → current=4, res=4
- num=3: target = max(4+1, 3-2) = max(5, 1) = 5 → within [1,5] ✅ → current=5, res=5
- num=4: target = max(5+1, 4-2) = max(6, 2) = 6 → within [2,6] ✅ → current=6, res=6

**Final:** 6 distinct values → [-1,0,1,2,3,4] in practice

---

**WHAT NOT TO DO**

<span style="color:red; font-weight:bold">❌ DON'T just use HashSet on original array</span> - wastes the ±k operation opportunity

<span style="color:red; font-weight:bold">❌ DON'T process numbers in random order</span> - can create unnecessary conflicts

<span style="color:red; font-weight:bold">❌ DON'T assign largest possible values</span> - wastes available "unique value space"

<span style="color:red; font-weight:bold">❌ DON'T ignore the early optimization</span> - checking if n ≤ 2k+1 saves computation

<span style="color:green; font-weight:bold">✅ DO sort the array first</span> - enables greedy assignment

<span style="color:green; font-weight:bold">✅ DO always choose smallest available unique value</span> - maximizes capacity

<span style="color:green; font-weight:bold">✅ DO use long for tracking</span> - prevents integer overflow with large values

<span style="color:green; font-weight:bold">✅ DO include the early check</span> - handles best-case scenarios instantly

---

**EDGE CASES HANDLING**

**Case 1: k = 0**

**Case 2: All numbers same**

**Case 3: Already all distinct**

**Case 4: Very large k**

**Case 5: Single element**

---

---
**💡 *Want to go deeper?**

**In my Telegram, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**I am writing almost the entire system from scratch to ensure maximum security and complete control. I am creating a closed ecosystem without external dependencies.**

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [Telegram](https://t.me/dima853_code)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/solutions/7283353/)_

```java
import java.util.*;

public class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3 {
    public int maxDistinctElements(int[] nums, int k) {
        if (nums.length <= (k * 2) + 1) return nums.length;
        Arrays.sort(nums);
        long current = Long.MIN_VALUE; 
        int res = 0;
        
        for (int num : nums) {
            long target = Math.max(current + 1, num - k);

            if (target <= num + k) {
                current = target;
                res++;
            } else {
                current = Math.max(current, num);
            }
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/java/Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1Test.java)
- [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/java/Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2Test.java)
- [`Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/java/Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
