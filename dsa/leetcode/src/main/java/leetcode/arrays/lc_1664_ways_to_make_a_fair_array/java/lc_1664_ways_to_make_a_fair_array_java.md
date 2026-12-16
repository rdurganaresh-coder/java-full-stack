<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1664 — Ways to Make a Fair Array

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1664** | 🟡 Medium | Array, Prefix Sum | [`Solution1664_WaysToMakeAFairArray_Approach1.java`](./Solution1664_WaysToMakeAFairArray_Approach1.java) · [`Solution1664_WaysToMakeAFairArray_Approach2.java`](./Solution1664_WaysToMakeAFairArray_Approach2.java) · [`Solution1664_WaysToMakeAFairArray_Approach3.java`](./Solution1664_WaysToMakeAFairArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/ways-to-make-a-fair-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. You can choose **exactly one** index (**0-indexed**) and remove the element. Notice that the index of the elements may change after the removal.

For example, if `nums = [6,1,7,4,1]`:

  * Choosing to remove index `1` results in `nums = [6,7,4,1]`.
  * Choosing to remove index `2` results in `nums = [6,1,4,1]`.
  * Choosing to remove index `4` results in `nums = [6,1,7,4]`.



An array is **fair** if the sum of the odd-indexed values equals the sum of the even-indexed values.

Return the _**number** of indices that you could choose such that after the removal, _`nums` ___is**fair**. _

**Example 1:**
    
    
    **Input:** nums = [2,1,6,4]
    **Output:** 1
    **Explanation:**
    Remove index 0: [1,6,4] -> Even sum: 1 + 4 = 5. Odd sum: 6. Not fair.
    Remove index 1: [2,6,4] -> Even sum: 2 + 4 = 6. Odd sum: 6. Fair.
    Remove index 2: [2,1,4] -> Even sum: 2 + 4 = 6. Odd sum: 1. Not fair.
    Remove index 3: [2,1,6] -> Even sum: 2 + 6 = 8. Odd sum: 1. Not fair.
    There is 1 index that you can remove to make nums fair.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 3
    **Explanation:** You can remove any index and the remaining array is fair.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    **Explanation:** You cannot make a fair array after removing any index.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: As Easy As You Like 📌 T.C-(N) 📌 S.C-(1) — [`Solution1664_WaysToMakeAFairArray_Approach1.java`](./Solution1664_WaysToMakeAFairArray_Approach1.java)

```java
import java.util.*;

public class Solution1664_WaysToMakeAFairArray_Approach1 {
    public int waysToMakeFair(int[] nums) {
        int esum = 0;  // Sum of even-indexed elements
        int osum = 0;  // Sum of odd-indexed elements
        int n=nums.length;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                osum += nums[i];
            } else {
                esum += nums[i];
            }
        }
        int count = 0;
        int prev = 0;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                osum = osum - nums[i] + prev;
            } else {
                esum = esum - nums[i] + prev;
            }
            if (esum == osum) {
                count++;
            }
            prev = nums[i];
        }
        return count;
    }
}
```

### 💡 Approach 2: O(n) aproch / java — [`Solution1664_WaysToMakeAFairArray_Approach2.java`](./Solution1664_WaysToMakeAFairArray_Approach2.java)

#### 📝 Explanation

**Intuition**

I will calculate prefix sums for both odd and even elements.

For each element:
- If the element is even, the new even sum will be the sum of the even elements before it plus the sum of the odd elements after it.
- If the element is odd, the new odd sum will be the sum of the odd elements before it plus the sum of the even elements after it.

I will count the number of elements for which the sums are equal.

**Approach**

pefix sum

**Complexity**

O(n)

- Space complexity:
0(n)

_Explanation source: [original post](https://leetcode.com/problems/ways-to-make-a-fair-array/solutions/8593643/)_

```java
import java.util.*;

public class Solution1664_WaysToMakeAFairArray_Approach2 {
    public int waysToMakeFair(int[] nums) {
        int n = nums.length;
        int [] pre = new int[n];
        int [] pro = new int[n];
        if(n == 1) return 1;
        pre[0] = nums[0];
        pro[1] = nums[1];
        pre[1] = pre[0];
        for(int i = 2; i < n; i++) {
            pre[i] = pre[i - 1];
            pro[i] = pro[i - 1];
            if(i % 2 == 0){
                pre[i] += nums[i];
            }
            else{
                pro[i] += nums[i];
            }
        }
        int ans = 0;
        for(int i = 0; i < n; i++){
            int evenafter =  0;
            int oddafter = 0;
            if(i !=  n - 1){
                 evenafter = pre[n - 1] - pre[i];
                 oddafter = pro[n - 1] - pro[i];
            }
            int osum = evenafter;
            int esum = oddafter;
            if(i != 0){
                osum += pro[i - 1];
                esum += pre[i - 1];
            }
            if(osum == esum){
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Ways to Make a Fair Array | Prefix Sum + Parity Flip | O(n) Time | O(1) Space | 100% — [`Solution1664_WaysToMakeAFairArray_Approach3.java`](./Solution1664_WaysToMakeAFairArray_Approach3.java)

#### 📝 Explanation

**🌈 Ways to Make a Fair Array**

**Prefix Sum + Parity Flip | O(n) Time | O(1) Space**

---

**🔍 Problem Explanation (Simple & Deep)**

You are given an integer array `nums`.

You are allowed to **delete exactly one element** from the array.
After deletion:

* All elements **to the right shift one position left**
* Indices change
* **Parity (even / odd index) of elements may flip**

👉 Your task is to **count how many indices** can be removed such that:

> **Sum of elements at even indices = Sum of elements at odd indices**

---

**🧠 Key Insight (The Heart of the Problem)**

When you remove `nums[i]`:

**🔹 Left part (`0 … i-1`)**

* Indices remain the same
* Even stays even, odd stays odd

**🔹 Right part (`i+1 … n-1`)**

* Everything shifts left by 1
* **Parity flips**

  * Old **odd → new even**
  * Old **even → new odd**

This parity flip is the entire trick 💡

---

**✨ Strategy (Intuition First)**

We split the array into **three logical parts**:

1. **Left side** → prefix sums
2. **Current element** → removed
3. **Right side** → suffix sums (with flipped parity)

---

**Step 1️⃣: Total Even & Odd Sums**

Calculate:

* `totalEven` → sum of elements at even indices
* `totalOdd` → sum of elements at odd indices

---

**Step 2️⃣: Prefix Tracking**

While iterating:

* `evenLeft` → even sum before index `i`
* `oddLeft` → odd sum before index `i`

---

**Step 3️⃣: Try Deleting Each Index**

For each index `i`:

1. Remove `nums[i]` from total sums
2. Compute:

   * **New Even Sum** = `evenLeft + totalOdd`
   * **New Odd Sum**  = `oddLeft + totalEven`
3. If both are equal → valid deletion

---

**✅ Why This Works**

* Left side keeps parity
* Right side flips parity
* We simulate deletion **without modifying the array**
* Only constant extra space is used

---

**💡 Code Explanation (Your Exact Logic)**

**🧪 Example Walkthrough**

**Input**

Remove index `1`:

✔ Fair array
✔ Answer = **1**

---

**🧩 Implementations in All Languages**

**☕ Java, 🐍 Python, ⚙️ C++ O(n)**

---

**📌 Summary & Takeaways**

✅ Think in **prefix + suffix**
✅ Watch for **parity flips after deletion**
✅ No need to modify the array
✅ Optimal: **O(n) time, O(1) space**
✅ Same as **LeetCode 1664**

---

**🙏 Please Upvote ❤️**

If this explanation helped you:

* ✅ Understand the parity trick
* ✅ See a clean O(1) space solution
* ✅ Gain confidence in prefix sums

Happy coding 🚀✨

_Explanation source: [original post](https://leetcode.com/problems/ways-to-make-a-fair-array/solutions/7414890/)_

```java
import java.util.*;

public class Solution1664_WaysToMakeAFairArray_Approach3 {
    public int waysToMakeFair(int[] nums) {
        int totalEven = 0, totalOdd = 0;
        for (int i = 0; i < nums.length; i++)
            if ((i & 1) == 0) totalEven += nums[i];
            else totalOdd += nums[i];

        int leftEven = 0, leftOdd = 0, ans = 0;

        for (int i = 0; i < nums.length; i++) {
            if ((i & 1) == 0) totalEven -= nums[i];
            else totalOdd -= nums[i];

            if (leftEven + totalOdd == leftOdd + totalEven)
                ans++;

            if ((i & 1) == 0) leftEven += nums[i];
            else leftOdd += nums[i];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1664_WaysToMakeAFairArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1664_ways_to_make_a_fair_array/java/Solution1664_WaysToMakeAFairArray_Approach1Test.java)
- [`Solution1664_WaysToMakeAFairArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1664_ways_to_make_a_fair_array/java/Solution1664_WaysToMakeAFairArray_Approach2Test.java)
- [`Solution1664_WaysToMakeAFairArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1664_ways_to_make_a_fair_array/java/Solution1664_WaysToMakeAFairArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
