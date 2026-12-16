<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1562 — Find Latest Group of Size M

### *Binary Search · Array, Hash Table, Binary Search, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1562** | 🟡 Medium | Array, Hash Table, Binary Search, Simulation | [`Solution1562_FindLatestGroupOfSizeM.java`](./Solution1562_FindLatestGroupOfSizeM.java) | [Open Problem](https://leetcode.com/problems/find-latest-group-of-size-m/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `arr` that represents a permutation of numbers from `1` to `n`.

You have a binary string of size `n` that initially has all its bits set to zero. At each step `i` (assuming both the binary string and `arr` are 1-indexed) from `1` to `n`, the bit at position `arr[i]` is set to `1`.

You are also given an integer `m`. Find the latest step at which there exists a group of ones of length `m`. A group of ones is a contiguous substring of `1`'s such that it cannot be extended in either direction.

Return _the latest step at which there exists a group of ones of length**exactly**_ `m`. _If no such group exists, return_ `-1`.

**Example 1:**
    
    
    **Input:** arr = [3,5,1,2,4], m = 1
    **Output:** 4
    **Explanation:** 
    Step 1: "00 _1_ 00", groups: ["1"]
    Step 2: "0010 _1_ ", groups: ["1", "1"]
    Step 3: "_1_ 0101", groups: ["1", "1", "1"]
    Step 4: "1 _1_ 101", groups: ["111", "1"]
    Step 5: "111 _1_ 1", groups: ["11111"]
    The latest step at which there exists a group of size 1 is step 4.
    

**Example 2:**
    
    
    **Input:** arr = [3,1,5,4,2], m = 2
    **Output:** -1
    **Explanation:** 
    Step 1: "00 _1_ 00", groups: ["1"]
    Step 2: "_1_ 0100", groups: ["1", "1"]
    Step 3: "1010 _1_ ", groups: ["1", "1", "1"]
    Step 4: "101 _1_ 1", groups: ["1", "111"]
    Step 5: "1 _1_ 111", groups: ["11111"]
    No group of size 2 exists during any step.
    

**Constraints:**

  * `n == arr.length`
  * `1 <= m <= n <= 10^5`
  * `1 <= arr[i] <= n`
  * All integers in `arr` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥Easy VISUALIZATION for Beginners 🔥Comment🔥Binary Search🔥 — [`Solution1562_FindLatestGroupOfSizeM.java`](./Solution1562_FindLatestGroupOfSizeM.java)

#### 📝 Explanation

**🔥 Approach and Intuition**

**(Use C++ code for reference.)**

1. **Understanding the Problem Context:**
   - We're given an array `arr` which indirectly represents a binary array where each position in `arr` indicates a change from 0 to 1.
   - `m` specifies the length of the contiguous segment of 1s we're interested in finding.

2. **Data Structures Used:**
   - `lenAtIndex`: This vector keeps track of the length of consecutive 1s segments that end at each position (adjusted for 1-based indexing).
   - `countLen`: This vector counts how many segments of each length are currently active.

3. **Processing Each Position in `arr`:**
   - For each position `arr[i]`, compute the length of the contiguous 1s segment ending at `arr[i]` using `leftLen` and `rightLen`.
   - Update `lenAtIndex` to reflect the new length of the segment at `arr[i]` and potentially merge it with neighboring segments.
   - Update `countLen` to reflect the changes in segment lengths:
     - Decrease counts of the lengths that are affected by the merge.
     - Increase count for the newly merged length.
   - Check if there exists any segment of length `m` after each update. If so, update `ans` to the current step (`i+1`).

4. **Return Result:**
   - `ans` holds the latest step where a segment of length `m` was found.
----

**🔥 Visualize [DRY RUN]**

Imagine an array of length `n` initialized with all 0s. As we process each element in `arr`, we flip the corresponding position to 1 and merge adjacent segments of 1s. We update lengths and counts to check if a segment of length `m` exists after each step.

Let’s walk through an example:
- `arr = [3, 5, 1, 2, 4]`
- `m = 1`
- `n = 5`

**Initial State**

**Step 1: Process arr[0] = 3**

- Flip position 3 (0-based index 2) to 1.

- `leftLen = lenAtIndex[2] = 0` (no segment to the left).
- `rightLen = lenAtIndex[4] = 0` (no segment to the right).
- `newLen = 0 + 0 + 1 = 1` (new segment of length 1).
- Update:
  - `lenAtIndex[3] = 1` (segment ends at 3).
  - `lenAtIndex[3 - 0] = 1` (start of segment at 3).
  - `lenAtIndex[3 + 0] = 1` (end of segment at 3).

- Update counts:
  - `countLen[0]--` (no change, stays 0).
  - `countLen[0]--` (no change, stays 0).
  - `countLen[1]++` (now 1 segment of length 1).

- Check: `countLen[m=1] = 1 > 0`, so `ans = 1`.

**Step 2: Process arr[1] = 5**

- Flip position 5 (index 4) to 1.

- `leftLen = lenAtIndex[4] = 0`.
- `rightLen = lenAtIndex[6] = 0`.
- `newLen = 0 + 0 + 1 = 1`.
- Update:
  - `lenAtIndex[5] = 1`.
  - `lenAtIndex[5 - 0] = 1`.
  - `lenAtIndex[5 + 0] = 1`.

- Update counts:
  - `countLen[0]--` (stays 0).
  - `countLen[0]--` (stays 0).
  - `countLen[1]++` (now 2 segments of length 1).

- Check: `countLen[1] = 2 > 0`, so `ans = 2`.

**Step 3: Process arr[2] = 1**

- Flip position 1 (index 0) to 1.

- `leftLen = lenAtIndex[0] = 0`.
- `rightLen = lenAtIndex[2] = 0`.
- `newLen = 0 + 0 + 1 = 1`.
- Update:
  - `lenAtIndex[1] = 1`.

- Update counts:
  - `countLen[1]++` (now 3 segments of length 1).

- Check: `countLen[1] = 3 > 0`, so `ans = 3`.

**Step 4: Process arr[3] = 2**

- Flip position 2 (index 1) to 1.

- `leftLen = lenAtIndex[1] = 1`.
- `rightLen = lenAtIndex[3] = 1`.
- `newLen = 1 + 1 + 1 = 3` (merges left and right segments).
- Update:
  - `lenAtIndex[2] = 3`.
  - `lenAtIndex[2 - 1] = 3` (start at index 1).
  - `lenAtIndex[2 + 1] = 3` (end at index 3).

- Update counts:
  - `countLen[1]--` (remove left segment, now 2).
  - `countLen[1]--` (remove right segment, now 1).
  - `countLen[3]++` (add new segment, now 1).

- Check: `countLen[1] = 1 > 0`, so `ans = 4`.

**Step 5: Process arr[4] = 4**

- Flip position 4 (index 3) to 1.

- `leftLen = lenAtIndex[3] = 3`.
- `rightLen = lenAtIndex[5] = 1`.
- `newLen = 3 + 1 + 1 = 5`.
- Update:
  - `lenAtIndex[4] = 5`.
  - `lenAtIndex[4 - 3] = 5` (start at index 1).
  - `lenAtIndex[4 + 1] = 5` (end at index 5).

- Update counts:
  - `countLen[3]--` (now 0).
  - `countLen[1]--` (now 0).
  - `countLen[5]++` (now 1).

- Check: `countLen[1] = 0`, no segment of length 1, so `ans` remains 4.

---

**$$**Thank You.**$$**

---

_Explanation source: [original post](https://leetcode.com/problems/find-latest-group-of-size-m/solutions/5505042/)_

```java
import java.util.*;

public class Solution1562_FindLatestGroupOfSizeM {
    public int findLatestStep(int[] arr, int m) {
        int n = arr.length;
        int ans = -1;
        
        // Arrays to keep track of lengths of segments ending at each position and counts of these lengths
        int[] lenAtIndex = new int[n + 2];
        int[] countLen = new int[n + 2];

        for (int i = 0; i < n; ++i) {
            int leftLen = lenAtIndex[arr[i] - 1]; // Length of segment ending just before arr[i]
            int rightLen = lenAtIndex[arr[i] + 1]; // Length of segment starting just after arr[i]

            int newLen = leftLen + rightLen + 1; // New length of the segment that includes arr[i]

            // Update the lengths at arr[i], arr[i] - leftLen, and arr[i] + rightLen
            lenAtIndex[arr[i]] = newLen;
            lenAtIndex[arr[i] - leftLen] = newLen;
            lenAtIndex[arr[i] + rightLen] = newLen;

            // Update countLen array to reflect the change in segment lengths
            countLen[leftLen]--;
            countLen[rightLen]--;
            countLen[newLen]++;

            // Check if there is any segment of length m after this step
            if (countLen[m] > 0) {
                ans = i + 1; // Update ans to the current step (1-based index)
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1562_FindLatestGroupOfSizeMTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1562_find_latest_group_of_size_m/java/Solution1562_FindLatestGroupOfSizeMTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
