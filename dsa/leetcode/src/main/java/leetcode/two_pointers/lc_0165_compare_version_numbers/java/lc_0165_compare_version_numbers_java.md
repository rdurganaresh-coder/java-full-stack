<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #165 — Compare Version Numbers

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#165** | 🟡 Medium | Two Pointers, String | [`Solution0165_CompareVersionNumbers_Approach1.java`](./Solution0165_CompareVersionNumbers_Approach1.java) · [`Solution0165_CompareVersionNumbers_Approach2.java`](./Solution0165_CompareVersionNumbers_Approach2.java) · [`Solution0165_CompareVersionNumbers_Approach3.java`](./Solution0165_CompareVersionNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/compare-version-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two **version strings** , `version1` and `version2`, compare them. A version string consists of **revisions** separated by dots `'.'`. The **value of the revision** is its **integer conversion** ignoring leading zeros.

To compare version strings, compare their revision values in **left-to-right order**. If one of the version strings has fewer revisions, treat the missing revision values as `0`.

Return the following:

  * If `version1 < version2`, return -1.
  * If `version1 > version2`, return 1.
  * Otherwise, return 0.



**Example 1:**

**Input:** version1 = "1.2", version2 = "1.10"

**Output:** -1

**Explanation:**

version1's second revision is "2" and version2's second revision is "10": 2 < 10, so version1 < version2.

**Example 2:**

**Input:** version1 = "1.01", version2 = "1.001"

**Output:** 0

**Explanation:**

Ignoring leading zeroes, both "01" and "001" represent the same integer "1".

**Example 3:**

**Input:** version1 = "1.0", version2 = "1.0.0.0"

**Output:** 0

**Explanation:**

version1 has less revisions, which means every missing revision are treated as "0".

**Constraints:**

  * `1 <= version1.length, version2.length <= 500`
  * `version1` and `version2` only contain digits and `'.'`.
  * `version1` and `version2` **are valid version numbers**.
  * All the given revisions in `version1` and `version2` can be stored in a **32-bit integer**.

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥Super Easy Beats 100% | ✅Beginner clean code | JAVA,C++,PYTHON — [`Solution0165_CompareVersionNumbers_Approach1.java`](./Solution0165_CompareVersionNumbers_Approach1.java)

#### 📝 Explanation

**Intuition**

Version numbers are strings separated by dots. Each section represents an integer.
We compare them section by section (ignoring leading zeros).
If one version has fewer parts, missing parts are considered as `0`.

**Approach**

1. Split both version strings by `"."`.
2. Iterate up to the longer length of the two arrays.
3. Convert each part to integer (`0` if index is out of range).
4. Compare numbers:
   - If `num1 < num2` → return `-1`.
   - If `num1 > num2` → return `1`.
5. If loop finishes → return `0` (both are equal).

**Complexity**

- **Time Complexity:** `O(n + m)` where `n` and `m` are number of parts in `version1` and `version2`.
- **Space Complexity:** `O(n + m)` for split arrays.

_Explanation source: [original post](https://leetcode.com/problems/compare-version-numbers/solutions/7215566/)_

```java
import java.util.*;

public class Solution0165_CompareVersionNumbers_Approach1 {
    public int compareVersion(String version1, String version2) {
        String[] v1 = version1.split("\\.");
        String[] v2 = version2.split("\\.");

        int len = Math.max(v1.length, v2.length);
        for (int i = 0; i < len; i++) {
            int num1 = i < v1.length ? Integer.parseInt(v1[i]) : 0;
            int num2 = i < v2.length ? Integer.parseInt(v2[i]) : 0;
            if (num1 < num2) return -1;
            if (num1 > num2) return 1;
        }
        return 0;
    }
}
```

### 💡 Approach 2: 🔥|| 🚀 Ultra-Fast-Simple Solution Crack It Like a Pro || Beats 100% ||🔥 — [`Solution0165_CompareVersionNumbers_Approach2.java`](./Solution0165_CompareVersionNumbers_Approach2.java)

#### 📝 Explanation

**Problem**

Given two version strings, `version1` and `version2`, compare them. A version string consists of revisions separated by dots `.`. Each revision should be treated as an integer (ignore leading zeroes).

Compare the revisions from left to right. If one version runs out of revisions, treat missing revisions as `0`.

Return:

* `-1` if `version1 < version2`
* `1` if `version1 > version2`
* `0` if they are equal

---

**Examples (with Dry Runs)**

**Example 1**

**Input:** `version1 = "1.2"`, `version2 = "1.10"`
**Output:** `-1`

**Dry Run:**

1. Parse first segments → `1` vs `1` → equal.
2. Parse second segments → `2` vs `10` → `2 < 10` → return `-1`.

---

**Example 2**

**Input:** `version1 = "1.01"`, `version2 = "1.001"`
**Output:** `0`

**Dry Run:**

1. First segment: `1` vs `1` → equal.
2. Second segment: `01 → 1` vs `001 → 1` → equal.
3. Both strings finished → return `0`.

---

**Example 3**

**Input:** `version1 = "1.0"`, `version2 = "1.0.0.0"`
**Output:** `0`

**Dry Run:**

1. First segment: `1` vs `1` → equal.
2. Second: `0` vs `0` → equal.
3. Remaining segments in version2 are `0` → treated as `0` in version1.
4. All equal → return `0`.

---

**Intuition**

Each `.`-separated part is simply an integer (leading zeros do not change the numeric value). We only need to compare these integers from left to right — the first non-equal integer decides the answer. If one version has fewer parts, the missing parts are treated as `0`.

There are three natural approaches showing a progression from simple/clear to memory- and time-efficient.

---

**Approach 1 — Brute Force (Split & Compare)**

**Detailed Step-by-step**

1. Split `version1` by `.` into a list of strings `parts1`. Similarly split `version2` into `parts2`.
2. Convert every string in `parts1` and `parts2` to an integer (using `stoi` in C++ or `int()` in Python) to remove leading zeros and obtain `v1[]` and `v2[]` arrays.
3. Let `n = max(v1.size(), v2.size())`.
4. For `i` from `0` to `n-1`:

   * Set `a = v1[i]` if `i < v1.size()` else `0`.
   * Set `b = v2[i]` if `i < v2.size()` else `0`.
   * If `a < b` return `-1`.
   * If `a > b` return `1`.
5. If loop finishes, return `0` (versions equal).

**Key implementation notes**

* Use `stringstream` + `getline` or manual parsing to split by `.`.
* `stoi` / `int()` will safely remove leading zeros.
* This approach is easy to read and implement, good for clarity or interviews when memory isn't critical.

**C++ Code**

---

**Approach 2 — Better (Two Pointers + `substr` + `stoi`)**

**Detailed Step-by-step**

1. Initialize two indices/pointers: `i1 = 0` for `version1`, `i2 = 0` for `version2`.
2. While `i1 < n1` **or** `i2 < n2` (where `n1`, `n2` are string lengths):

   * Find `j1` such that `j1` is the next `.` or `n1` (i.e., move `j1` from `i1` until `version1[j1] == '.'` or `j1 == n1`). Segment length is `j1 - i1`.
   * Similarly find `j2` for `version2`.
   * If `i1 < n1`, take `segment1 = version1.substr(i1, j1 - i1)` and convert `num1 = stoi(segment1)`. Otherwise `num1 = 0`.
   * If `i2 < n2`, take `segment2 = version2.substr(i2, j2 - i2)` and convert `num2 = stoi(segment2)`. Otherwise `num2 = 0`.
   * Compare `num1` and `num2`. If different return `-1` or `1` accordingly.
   * Update `i1 = j1 + 1` and `i2 = j2 + 1` to move past the dot (if any).
3. If loop finishes return `0`.

**Key implementation notes**

* This avoids storing entire arrays of parts but still creates temporary substrings per segment.
* Good tradeoff between readability and memory.
* Watch out for `substr` allocation cost in very tight performance scenarios.

**C++ Code**

---

**Approach 3 — Optimal (Two Pointers + On-the-fly Integer Parse)**

**Detailed Step-by-step**

1. Initialize two indices `i1 = 0`, `i2 = 0` and string lengths `n1`, `n2`.
2. Repeat while `i1 < n1` **or** `i2 < n2`:

   * Initialize `v1 = 0`, `v2 = 0`.
   * While `i1 < n1` and `version1[i1] != '.'`: update `v1 = v1 * 10 + (version1[i1] - '0')` and `++i1`.
   * While `i2 < n2` and `version2[i2] != '.'`: update `v2 = v2 * 10 + (version2[i2] - '0')` and `++i2`.
   * Now `v1` and `v2` are the integer values of the current segments (leading zeros handled naturally).
   * If `v1 < v2` return `-1`; if `v1 > v2` return `1`.
   * Increment `i1` and `i2` once more to skip the `.` (if any) and continue to next segments.
3. If the loop finishes, return `0`.

**Why it's optimal**

* No extra arrays, no substring allocations; we parse digits in-place and accumulate into integer variables.
* Single pass over all characters: O(n + m) time and O(1) extra space.

**Implementation notes / safety**

* The problem states each revision fits in a 32-bit integer; if that guarantee wasn't present, use 64-bit `long long` to be safe.
* Incrementing `i1`/`i2` after the inner loops is safe even if pointer reached end — the outer loop bounds ensure no invalid access.

**C++ Code**

---

**Python Implementation (Optimal) — with Step-by-step**

**Detailed Step-by-step**

1. Use two indices `i1, i2 = 0, 0` and lengths `n1, n2`.
2. Loop while either pointer hasn't reached the end. For each loop:

   * Parse integer `v1` from `version1` digit-by-digit until `.` or end.
   * Parse integer `v2` from `version2` similarly.
   * Compare `v1` and `v2` and return `-1` or `1` if different.
   * Move both pointers past the `.` and continue.
3. If finished, return `0`.

**Python Code**

**Java Code (Optimal) — with Step-by-step**

**Detailed Step-by-step**

1. Initialize two pointers i1 = 0, i2 = 0 and lengths n1, n2.

2. While i1 < n1 || i2 < n2:

    - Parse integer v1 from version1 until . or end.

    - Parse integer v2 from version2 until . or end.

    - Compare v1 and v2. If unequal, return -1 or 1.

    - Skip the dot (.) if present by incrementing i1 and i2.

3. If loop finishes, return 0.

---

**Complexity**

* **Time (all approaches):** `O(n + m)` where `n` and `m` are lengths of the two strings — each character is processed a constant number of times.
* **Space:**

  * Brute force: `O(p + q)` where `p` and `q` are number of segments (arrays to store parts).
  * Better: `O(1)` extra memory (temporary substrings are allocated per segment but not stored long-term).
  * Optimal: `O(1)` extra memory (only a few integers and pointers).

---

**All three optimal implementations**

**Edge cases & correctness notes**

* Leading zeros are naturally handled by numeric parsing.
* Missing trailing segments are treated as `0` by comparing against missing indices.
* Input constraints guarantee valid versions (only digits & `.`) so stoi/int conversions are safe.

---

_Explanation source: [original post](https://leetcode.com/problems/compare-version-numbers/solutions/7215339/)_

```java
import java.util.*;

public class Solution0165_CompareVersionNumbers_Approach2 {
    public int compareVersion(String version1, String version2) {
        int i1 = 0, i2 = 0;
        int n1 = version1.length(), n2 = version2.length();

        while (i1 < n1 || i2 < n2) {
            int v1 = 0, v2 = 0;

            while (i1 < n1 && version1.charAt(i1) != '.') {
                v1 = v1 * 10 + (version1.charAt(i1) - '0');
                i1++;
            }

            while (i2 < n2 && version2.charAt(i2) != '.') {
                v2 = v2 * 10 + (version2.charAt(i2) - '0');
                i2++;
            }

            if (v1 < v2) return -1;
            if (v1 > v2) return 1;

            i1++; // skip '.'
            i2++;
        }

        return 0;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0165_CompareVersionNumbers_Approach3.java`](./Solution0165_CompareVersionNumbers_Approach3.java)

```java
import java.util.*;

public class Solution0165_CompareVersionNumbers_Approach3 {
    public int compareVersion(String version1, String version2) {
        String[] v1 = version1.split("\\.");
        String[] v2 = version2.split("\\.");

        int len = Math.max(v1.length, v2.length);
        for(int i = 0; i < len; i++){
            int v_1 = 0, v_2 = 0;
            if (i < v1.length)
                v_1 = Integer.parseInt(v1[i]);
            if(i < v2.length)
                v_2 = Integer.parseInt(v2[i]);

            if (v_1 < v_2)
                return -1;
            else if (v_1 > v_2) {
                return 1;
            }
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0165_CompareVersionNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0165_compare_version_numbers/java/Solution0165_CompareVersionNumbers_Approach1Test.java)
- [`Solution0165_CompareVersionNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0165_compare_version_numbers/java/Solution0165_CompareVersionNumbers_Approach2Test.java)
- [`Solution0165_CompareVersionNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0165_compare_version_numbers/java/Solution0165_CompareVersionNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
