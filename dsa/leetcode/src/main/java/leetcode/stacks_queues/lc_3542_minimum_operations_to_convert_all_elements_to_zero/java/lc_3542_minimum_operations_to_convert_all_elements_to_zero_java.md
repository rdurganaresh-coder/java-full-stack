<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3542 — Minimum Operations to Convert All Elements to Zero

### *Stacks & Queues · Array, Hash Table, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3542** | 🟡 Medium | Array, Hash Table, Stack, Greedy, Monotonic Stack | [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1.java`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1.java) · [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2.java`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2.java) · [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.java`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of size `n`, consisting of **non-negative** integers. Your task is to apply some (possibly zero) operations on the array so that **all** elements become 0.

In one operation, you can select a subarray `[i, j]` (where `0 <= i <= j < n`) and set all occurrences of the **minimum** **non-negative** integer in that subarray to 0.

Return the **minimum** number of operations required to make all elements in the array 0.

**Example 1:**

**Input:** nums = [0,2]

**Output:** 1

**Explanation:**

  * Select the subarray `[1,1]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0]`.
  * Thus, the minimum number of operations required is 1.



**Example 2:**

**Input:** nums = [3,1,2,1]

**Output:** 3

**Explanation:**

  * Select subarray `[1,3]` (which is `[1,2,1]`), where the minimum non-negative integer is 1. Setting all occurrences of 1 to 0 results in `[3,0,2,0]`.
  * Select subarray `[2,2]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[3,0,0,0]`.
  * Select subarray `[0,0]` (which is `[3]`), where the minimum non-negative integer is 3. Setting all occurrences of 3 to 0 results in `[0,0,0,0]`.
  * Thus, the minimum number of operations required is 3.



**Example 3:**

**Input:** nums = [1,2,1,2,1,2]

**Output:** 4

**Explanation:**

  * Select subarray `[0,5]` (which is `[1,2,1,2,1,2]`), where the minimum non-negative integer is 1. Setting all occurrences of 1 to 0 results in `[0,2,0,2,0,2]`.
  * Select subarray `[1,1]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0,0,2,0,2]`.
  * Select subarray `[3,3]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0,0,0,0,2]`.
  * Select subarray `[5,5]` (which is `[2]`), where the minimum non-negative integer is 2. Setting all occurrences of 2 to 0 results in `[0,0,0,0,0,0]`.
  * Thus, the minimum number of operations required is 4.



**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1.java`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1.java)

```java
import java.util.*;

public class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1 {

    public int minOperations(int[] nums) {
        List<Integer> s = new ArrayList<>();
        int res = 0;
        for (int a : nums) {
            while (!s.isEmpty() && s.get(s.size() - 1) > a) {
                s.remove(s.size() - 1);
            }
            if (a == 0) continue;
            if (s.isEmpty() || s.get(s.size() - 1) < a) {
                res++;
                s.add(a);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Monotonic Stack | Beats 100% — [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2.java`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2.java)

#### 📝 Explanation

<div align = center>

</div>

> Similar to StoneWall (Manhattan Skyline) Problem which can be reduced to Monotonic Stack.

**Monotonic Stack**

This problem seems unrelated to monotonic stacks.
However, the crucial observation is, when we select a subarray and set its minimum to zero:

We are essentially destroying all elements equal to that minimum from that range.

Consider what happens when we process elements left to right:
- If we encounter a larger value, we need a new operation to handle it (since it wasn't the minimum in any previous operation)
- If we encounter a smaller or equal value, it could have been handled by a previous operation that processed a larger value

This leads to the insight:

- We only need to count the number of "increasing steps" in the array (ignoring zeros).

A monotonic stack naturally tracks these increasing steps by maintaining values in non-decreasing order from bottom to top.

---

**The Intuition**

Let us imagine we are building layers of operations:
- Each operation creates a "layer" that can cover all elements ≥ its minimum value in its range
- When we see a smaller value, it can be covered by an existing layer
- When we see a larger value, we need a new layer (new operation)

The monotonic stack maintains these active "layers" we're building as we scan left to right.

---

For each element $num$ in the array:

$$
\begin{aligned}
\text{Operations} =
\begin{cases}
\text{skip} & \text{if } num = 0 \\
\text{increment } res & \text{if stack is empty or } stack.top() < num \\
\text{no change} & \text{if } stack.top() = num
\end{cases}
\end{aligned}
$$

The stack maintains elements in non-decreasing order, representing the "active layers" of values we're tracking.

---

Putting everything together, we get the following algorithm:

- **Initialize**: Create an empty stack and set $res = 0$

- **Process each element**: For each $num$ in $nums$:

- **Remove larger values**:
$$\text{while } stack.top() > num: \text{ pop from stack}$$

$~$This removes values that would be eliminated before $num$ when processing right to left.

- **Skip zeros**:
$$\text{if } num = 0: \text{ continue}$$

$~$Zeros don't require operations.

- **Check if new operation needed**:
$$\text{if stack is empty or } stack.top() < num:$$
  - Increment $res$ (need new operation)
  - Push $num$ to stack

- **Otherwise**: $num$ is equal to $stack.top()$, already covered by existing operation

Finally, return $res$ as the minimum number of operations.

---
**Example**

<div align=center>

</div>

> This is slighty different approach, but still the same core logic.
---

**Time Complexity**: $O(n)$
**Space Complexity**: $O(n)$

---

**Fenwick Tree (Binary Indexed Tree)**

Monotonic Stack can be difficult to come up. But we can still try to simulate the process, and use Binary Indexed Tree to optimize the solution.

<details>
	<summary>CODE</summary>

</details>

**How It Works**

1. Group each elements with value $1$s together, $2$s together, etc.
2. Process smallest to largest from $1$, then $2$, then $3...$
3. Count segments, each value forms segments (split by zeros)
4. The number of Operations is exactly same as the no. of Segments:

This optimized algorithm ensures that we can run this in $O(n \log n)$ time.

---

<div align=center>

</div>

---

**Time Complexity**: $O(n \log n)$
**Space Complexity**: $O(n)$

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/solutions/7338311/)_

```java
import java.util.*;

public class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2 {
    private void groupIdx(List<List<Integer>> groups, int[] vals) {
        int pos = 0;
        int n = vals.length;
        while (pos < n) {
            if (vals[pos] > 0) {
                groups.get(vals[pos]).add(pos);
            }
            pos++;
        }
    }

    private int countOperations(List<Integer> positions, FenwickTree tracker) {
        int ops = 0;
        int lastPos = -2;
        int it = 0;
        int m = positions.size();
        while (it < m) {
            int curr = positions.get(it);
            if (lastPos == -2 || tracker.rangeCount(lastPos + 1, curr - 1) > 0) {
                ops++;
            }
            lastPos = curr;
            it++;
        }
        int j = 0;
        while (j < m) {
            tracker.mark(positions.get(j), 1);
            j++;
        }
        return ops;
    }

    public int minOperations(int[] nums) {
        int n = nums.length;
        int peak = 0, idx = 0;
        while (idx < n) {
            if (nums[idx] > peak) {
                peak = nums[idx];
            }
            idx++;
        }

        List<List<Integer>> groups = new ArrayList<>();
        for (int i = 0; i <= peak + 5; i++) {
            groups.add(new ArrayList<>());
        }
        groupIdx(groups, nums);

        FenwickTree zeroTracker = new FenwickTree(n);
        int i = 0;
        while (i < n) {
            if (nums[i] == 0) {
                zeroTracker.mark(i, 1);
            }
            i++;
        }

        int res = 0;
        int val = 1;
        while (val <= peak) {
            if (!groups.get(val).isEmpty()) {
                res += countOperations(groups.get(val), zeroTracker);
            }
            val++;
        }

        return res;
    }
}

class FenwickTree {
    private int[] BIT;
    private int len;

    public FenwickTree(int size) {
        len = size;
        BIT = new int[size + 2];
    }

    public void mark(int idx, int val) {
        idx++;
        while (idx <= len) {
            BIT[idx] += val;
            idx += (idx & -idx);
        }
    }

    public int sum(int idx) {
        idx++;
        int res = 0;
        while (idx > 0) {
            res += BIT[idx];
            idx -= (idx & -idx);
        }
        return res;
    }

    public int rangeCount(int l, int r) {
        if (l > r)
            return 0;
        return sum(r) - sum(l - 1);
    }
}
```

### 💡 Approach 3: 100% beat || Monotonic Increasing stack O(n) or segment tree O(n.logn) || Explained   — [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.java`](./Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3.java)

#### 📝 Explanation

**Problem: Minimum Operations to Make Array Zero**

Given an array `nums`, in each operation, we can choose a positive integer and replace **all** of its occurrences in `nums` with `0`, **if and only if** there is **no smaller element** between any two of its occurrences.

Our goal is to minimize the number of such operations to make the entire array zero.

---

**🔍 Sparse Tree Visualization (Intuition)**

Let us understand using the example:

We'll simulate a visual sparse tree :

**✅ Number of operations**

* Pick `1` → 1 operation
* Pick `2` in both segments → 2 operations
* Pick `3` in both segments → 2 operations

**Total = 5 operations 🎯**

---

**💡 Intuition**

We can remove all occurrences of a number `x` in **one operation** if between **any two occurrences of `x`**, there is **no smaller number than `x`**.

👉 If such a smaller number exists between `x`'s positions, then you must split and handle the segments separately.

We could do this with Segment Trees, but it becomes complicated.

---

**⚡ Optimized Approach: Monotonic Increasing Stack**

We simplify the problem using a **greedy approach** with a **monotonic increasing stack**.

**💭 Key Idea**

* Keep pushing elements into a stack.
* If we encounter a smaller element, pop all elements **greater** than it (they can't be part of the same valid group).
* Use a boolean array `isNumEncountered` to track whether a number is already seen in the current group.
* If a number hasn't been seen in the current group → increase `ans ✅`

---

**🧪 Dry Run on `[2, 3, 1, 2, 3, 2]`**

We maintain:

* `stack` = Monotonic increasing values
* `isNumEncountered[]` = To check if current value is already active
* `ans` = Count of operations

**🧾 Step-by-step Table**

| i | nums\[i] | Stack Before | Stack After | Action                                            | ans |
| - | -------- | ------------ | ----------- | ------------------------------------------------- | --- |
| 0 | 2        | \[]          | \[2]        | Not seen before → ✅ increment ans                 | 1   |
| 1 | 3        | \[2]         | \[2, 3]     | Not seen → ✅ increment ans                        | 2   |
| 2 | 1        | \[2, 3]      | \[]         | Smaller → clear stack, not seen → ✅ increment ans | 3   |
| 3 | 2        | \[]          | \[2]        | Not seen → ✅ increment ans                        | 4   |
| 4 | 3        | \[2]         | \[2, 3]     | Not seen → ✅ increment ans                        | 5   |
| 5 | 2        | \[2, 3]      | \[2]        | Already seen → ❌ skip                             | 5   |

**🎉 Final Answer: `5 operations`**

---
**Upvote before refering to code, if you understood why to use stack :>**

**🧠 Code reference**

---

**🧮 Time and Space Complexity**

* ⏱ **Time Complexity**: $O(n)$
  → Each number is pushed/popped at most once.
* 🗂 **Space Complexity**: $O(n)$
  → Stack + boolean lookup array.

---

**🔚 Summary**

* Break the problem into **valid segments** using the **minimum number** rule.
* Either recurse by splitting segments or use a **monotonic increasing stack**.
* Stack-based method is linear and elegant.
* Whenever a **new element is pushed**, check if it's seen already:

  * ✅ If **not seen**, increment operations.
  * ❌ If already seen in current stack, skip it.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/solutions/6731695/)_

```java
import java.util.*;

public class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3 {
    public static int minOperations(int[] nums) {
        int n = nums.length;
        int ans = 0;
        boolean[] isNumEncountered = new boolean[100001];
        int[] monoStack = new int[n];
        int size = 0;

        for (int i = 0; i < n; i++) {
            int curr = nums[i];

            if (curr == 0) {
                while (size > 0) {
                    isNumEncountered[monoStack[--size]] = false;
                }
                continue;
            }

            while (size > 0 && monoStack[size - 1] > curr) {
                isNumEncountered[monoStack[--size]] = false;
            }

            if (!isNumEncountered[curr]) {
                ans++;
                isNumEncountered[curr] = true;
            }

            monoStack[size++] = curr;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/java/Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1Test.java)
- [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/java/Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2Test.java)
- [`Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3542_minimum_operations_to_convert_all_elements_to_zero/java/Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
