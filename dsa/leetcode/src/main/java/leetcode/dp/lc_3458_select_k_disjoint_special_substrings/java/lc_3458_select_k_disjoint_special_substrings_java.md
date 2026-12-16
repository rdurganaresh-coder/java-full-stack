<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3458 — Select K Disjoint Special Substrings

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3458** | 🟡 Medium | Hash Table, String, Dynamic Programming, Greedy, Sorting | [`Solution3458_SelectKDisjointSpecialSubstrings_Approach1.java`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach1.java) · [`Solution3458_SelectKDisjointSpecialSubstrings_Approach2.java`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach2.java) · [`Solution3458_SelectKDisjointSpecialSubstrings_Approach3.java`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/select-k-disjoint-special-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` of length `n` and an integer `k`, determine whether it is possible to select `k` disjoint **special substrings**.

A **special substring** is a substring where:

  * Any character present inside the substring should not appear outside it in the string.
  * The substring is not the entire string `s`.



**Note** that all `k` substrings must be disjoint, meaning they cannot overlap.

Return `true` if it is possible to select `k` such disjoint special substrings; otherwise, return `false`.

**Example 1:**

**Input:** s = "abcdbaefab", k = 2

**Output:** true

**Explanation:**

  * We can select two disjoint special substrings: `"cd"` and `"ef"`.
  * `"cd"` contains the characters `'c'` and `'d'`, which do not appear elsewhere in `s`.
  * `"ef"` contains the characters `'e'` and `'f'`, which do not appear elsewhere in `s`.



**Example 2:**

**Input:** s = "cdefdc", k = 3

**Output:** false

**Explanation:**

There can be at most 2 disjoint special substrings: `"e"` and `"f"`. Since `k = 3`, the output is `false`.

**Example 3:**

**Input:** s = "abeabe", k = 0

**Output:** true

**Constraints:**

  * `2 <= n == s.length <= 5 * 10^4`
  * `0 <= k <= 26`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥 Beats 100% 🔥 | 🌟 Proof 🌟 | ✔️ O(N * Log(N)) ✔️ | Hashing + Greedy | 2 Solution — [`Solution3458_SelectKDisjointSpecialSubstrings_Approach1.java`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach1.java)

#### 📝 Explanation

---

---

**Intuition**

The problem requires us to find at least `k` **non-overlapping** valid `segments` in the `string`, where a valid segment contains **all occurrences of each character** within its `first` and `last` appearance. To achieve this, we first determine the `first` and `last` **occurrence of each character**, then identify **potential** `segments` where no `character` appears **outside its boundaries**. We then **sort** these `segments` based on their **ending indices** and `count` the number of **non-overlapping ones**. If we find at least `k` such `segments`, we return `true`; otherwise, we return `false`.

**Approach**

`Step 1` **Initialize first and last occurrence arrays**
- Create `arrays` to store the `first` and `last` **position** of each `character`.
- Fill `firstOccur` with a large value `n` and `lastOccur` with `-1`.
- Iterate through the `string`, updating these `arrays`.

`Step 2` **Identify valid segments**
- Loop through the `string` and find `segments` starting at the **first occurrence** of a character.
- Expand the **segment until all characters** within it are fully enclosed.
- If the segment satisfies the **conditions**, store it.

`Step 3` **Sort the segments**
- Sort all **valid segments** based on their ending `index` to **maximize non-overlapping** selections.

`Step 4` **Count non-overlapping segments**
- Iterate through **sorted segments** and count the number of non-overlapping **ones**.
- If the **count** is at least `k`, return `true`; otherwise, return `false`.

**Complexity**

- Time complexity : $$O(n * log(n))$$
- Space complexity : $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/select-k-disjoint-special-substrings/solutions/6427890/)_

```java
import java.util.*;

public class Solution3458_SelectKDisjointSpecialSubstrings_Approach1
{
    public boolean maxSubstringLength(String s, int k)
    {
        int strLen = s.length();
        if (k == 0)
        {
            return true;
        } 
            

        int[] firstOccur = new int[26];
        int[] lastOccur = new int[26];

        Arrays.fill(firstOccur, strLen);
        Arrays.fill(lastOccur, -1);

        // Step 1: Find first and last occurrence of each character
        for (int pos = 0; pos < strLen; pos++)
        {
            int charIdx = s.charAt(pos) - 'a';
            firstOccur[charIdx] = Math.min(firstOccur[charIdx], pos);
            lastOccur[charIdx] = Math.max(lastOccur[charIdx], pos);
        }

        List<int[]> segments = new ArrayList<>();

        // Step 2: Find valid segments
        for (int start = 0; start < strLen; start++)
        {
            if (start != firstOccur[s.charAt(start) - 'a'])
            {
                continue;
            } 

            int farthest = lastOccur[s.charAt(start) - 'a'];
            int current = start;
            boolean isValid = true;

            while (current <= farthest)
            {
                if (firstOccur[s.charAt(current) - 'a'] < start)
                {
                    isValid = false;
                    break;
                }
                
                farthest = Math.max(farthest, lastOccur[s.charAt(current) - 'a']);
                current++;
            }

            if (isValid && !(start == 0 && farthest == strLen - 1))
            {
                segments.add(new int[]{start, farthest});
            }
        }

        // Step 3: Sort the segments based on ending index
        segments.sort(Comparator.comparingInt(pair -> pair[1]));

        // Step 4: Count non-overlapping segments
        int segmentCount = 0, lastIndex = -1;
        for (int[] bounds : segments)
        {
            if (bounds[0] > lastIndex)
            {
                segmentCount++;
                lastIndex = bounds[1];
            }
        }

        return segmentCount >= k;
    }
}
```

### 💡 Approach 2: O(n.log(26)) ~ O(n) || Sorting + Greedy || Must check || Store all char[a-z] start and end index — [`Solution3458_SelectKDisjointSpecialSubstrings_Approach2.java`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/select-k-disjoint-special-substrings/solutions/6427893/)_

```java
import java.util.*;

public class Solution3458_SelectKDisjointSpecialSubstrings_Approach2 {
    static public boolean maxSubstringLength(String s, int k) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[][] freq = new int[2][26];
        for (int[] is : freq)  Arrays.fill(is, -1);
        
        for (int i = 0; i < n; i++) {
            int x = arr[i] - 97;
            if (freq[0][x] == -1) {
                freq[0][x] = i;
                freq[1][x] = i;
            } else freq[1][x] = i;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[0][i] == -1) continue;
            int max = freq[1][i];
            int min = freq[0][i];
            for (int j = freq[0][i]; j <= max; j++) {
                max = Math.max(max, freq[1][arr[j] - 'a']);
                min = Math.min(min, freq[0][arr[j] - 'a']);
            }
            for (int j = freq[0][i]; j >= min; j--) {
                min = Math.min(min, freq[0][arr[j] - 'a']);
            }
            freq[1][i] = max;
            freq[0][i] = min;
        }

        int[][] temp = new int[2][26];
        int x = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[0][i] != -1) {
                temp[0][x] = freq[0][i];
                temp[1][x] = freq[1][i];
                if (temp[1][x] == -1) temp[1][x] = temp[0][x];
                x++;
            }
        }
        
        int[][] nums = new int[x][2];
        for (int i = 0; i < x; i++) {
            nums[i][0] = temp[0][i];
            nums[i][1] = temp[1][i];
        }

        Arrays.sort(nums,
                (a, b) -> a[0] - b[0]);

        int[][] ans = new int[x][2];
        int y = 0;
        for (int i = 0; i < x; i++) {
            if (y == 0) {
                ans[y][0] = nums[i][0];
                ans[y][1] = nums[i][1];
                y++;
            } else {
                if (ans[y - 1][1] > nums[i][0]) {
                    if (ans[y - 1][1] < nums[i][1]) continue;
                    ans[y - 1][0] = nums[i][0];
                    ans[y - 1][1] = nums[i][1];
                } else {
                    ans[y][0] = nums[i][0];
                    ans[y][1] = nums[i][1];
                    y++;
                }
            }

        }
        if (y >= k) {
            if (k == 1) 
                if (ans[0][0] == 0 && ans[0][1] == n - 1) return false;
            return true;
        }
        return false;
    }
}
```

### 💡 Approach 3: 🔥 [Greedy + Interval Merging] Find k Disjoint Special Substrings — [`Solution3458_SelectKDisjointSpecialSubstrings_Approach3.java`](./Solution3458_SelectKDisjointSpecialSubstrings_Approach3.java)

#### 📝 Explanation

**✨ Problem Restatement**

We’re given a string s and an integer k.
We need to determine if we can select k disjoint substrings such that:

- Every character in the substring appears only inside it (not outside).
- The substring is not equal to the entire string.
- Substrings must be disjoint.

Return `true` if possible, otherwise `false`.
**Intuition**

Think of each character as defining an interval from its first occurrence to its last occurrence.
A substring can only be “special” if it completely contains all occurrences of every character inside it.

Example:

- `"aa"` in `"aabb"` is valid (all `a`s are inside).

- `"aba"` in `"abac"` is not valid (because the last `c` lies outside).

👉 This is very similar to partition labels.

So the problem reduces to:

1. Find all “closed intervals” in the string where all chars inside are fully contained.

2. Count how many disjoint intervals we can take.

3. Return `true` if `count ≥ k`.

**Approach**

1. Record `first[c]` and `last[c]` for every character.

2. For each char, build its minimal valid substring `[first[c], last[c]]`.

    - While scanning inside `[start, end]`, extend `end` if another char’s last index is outside.

    - If any char starts before `start`, discard (not closed).

3. Keep substrings that are valid and not equal to the entire string.

4. Sort intervals by their `end`.

5. Greedily select the maximum number of disjoint substrings (classic interval scheduling).

6. Check if the `count ≥ k`.

**Complexity**

- Time complexity:
Sorting intervals: $$O(n log n)$$

- Space complexity:
Extra space: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/select-k-disjoint-special-substrings/solutions/7087228/)_

```java
import java.util.*;

public class Solution3458_SelectKDisjointSpecialSubstrings_Approach3 {
    public boolean maxSubstringLength(String s, int k) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);

        // Step 1: record first and last index of each char
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] == -1) first[c] = i;
            last[c] = i;
        }

        List<int[]> intervals = new ArrayList<>();

        // Step 2: find minimal valid substrings
        for (int c = 0; c < 26; c++) {
            if (first[c] == -1) continue;
            int start = first[c], end = last[c];
            boolean valid = true;
            for (int i = start; i <= end; i++) {
                int d = s.charAt(i) - 'a';
                if (first[d] < start) { // d starts before this substring
                    valid = false;
                    break;
                }
                end = Math.max(end, last[d]); // must extend if needed
            }
            if (valid && (start > 0 || end < n - 1)) { 
                // not entire string
                intervals.add(new int[]{start, end});
            }
        }

        // Step 3: sort intervals by end to choose disjoint
        intervals.sort((a, b) -> Integer.compare(a[1], b[1]));
        int cnt = 0, prevEnd = -1;
        for (int[] inter : intervals) {
            if (inter[0] > prevEnd) {
                cnt++;
                prevEnd = inter[1];
            }
        }

        return cnt >= k;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3458_SelectKDisjointSpecialSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3458_select_k_disjoint_special_substrings/java/Solution3458_SelectKDisjointSpecialSubstrings_Approach1Test.java)
- [`Solution3458_SelectKDisjointSpecialSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3458_select_k_disjoint_special_substrings/java/Solution3458_SelectKDisjointSpecialSubstrings_Approach2Test.java)
- [`Solution3458_SelectKDisjointSpecialSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3458_select_k_disjoint_special_substrings/java/Solution3458_SelectKDisjointSpecialSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
