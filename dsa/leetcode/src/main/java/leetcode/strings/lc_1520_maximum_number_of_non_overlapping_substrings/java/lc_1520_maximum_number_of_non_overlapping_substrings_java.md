<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1520 — Maximum Number of Non-Overlapping Substrings

### *Strings · Hash Table, String, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1520** | 🔴 Hard | Hash Table, String, Greedy, Sorting | [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1.java`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1.java) · [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2.java`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2.java) · [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3.java`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` of lowercase letters, you need to find the maximum number of **non-empty** substrings of `s` that meet the following conditions:

  1. The substrings do not overlap, that is for any two substrings `s[i..j]` and `s[x..y]`, either `j < x` or `i > y` is true.
  2. A substring that contains a certain character `c` must also contain all occurrences of `c`.



Find _the maximum number of substrings that meet the above conditions_. If there are multiple solutions with the same number of substrings, _return the one with minimum total length._ It can be shown that there exists a unique solution of minimum total length.

Notice that you can return the substrings in **any** order.

**Example 1:**
    
    
    **Input:** s = "adefaddaccc"
    **Output:** ["e","f","ccc"]
    **Explanation:** The following are all the possible substrings that meet the conditions:
    [
      "adefaddaccc"
      "adefadda",
      "ef",
      "e",
      "f",
      "ccc",
    ]
    If we choose the first string, we cannot choose anything else and we'd get only 1. If we choose "adefadda", we are left with "ccc" which is the only one that doesn't overlap, thus obtaining 2 substrings. Notice also, that it's not optimal to choose "ef" since it can be split into two. Therefore, the optimal way is to choose ["e","f","ccc"] which gives us 3 substrings. No other solution of the same number of substrings exist.
    

**Example 2:**
    
    
    **Input:** s = "abbaccd"
    **Output:** ["d","bb","cc"]
    **Explanation:** Notice that while the set of substrings ["d","abba","cc"] also has length 3, it's considered incorrect since it has larger total length.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1.java`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1.java)

```java
import java.util.*;

public class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1 {

    public List<String> maxNumOfSubstrings(String s) {
        Seg[] seg = new Seg[26];
        for (int i = 0; i < 26; ++i) {
            seg[i] = new Seg(-1, -1);
        }
        // Preprocess the left and right endpoints.
        for (int i = 0; i < s.length(); ++i) {
            int charIdx = s.charAt(i) - 'a';
            if (seg[charIdx].left == -1) {
                seg[charIdx].left = seg[charIdx].right = i;
            } else {
                seg[charIdx].right = i;
            }
        }
        for (int i = 0; i < 26; ++i) {
            if (seg[i].left != -1) {
                for (int j = seg[i].left; j <= seg[i].right; ++j) {
                    int charIdx = s.charAt(j) - 'a';
                    if (
                        seg[i].left <= seg[charIdx].left &&
                        seg[charIdx].right <= seg[i].right
                    ) {
                        continue;
                    }
                    seg[i].left = Math.min(seg[i].left, seg[charIdx].left);
                    seg[i].right = Math.max(seg[i].right, seg[charIdx].right);
                    j = seg[i].left;
                }
            }
        }
        // Greedily select intervals.
        Arrays.sort(seg);
        List<String> ans = new ArrayList<>();
        int end = -1;
        for (Seg segment : seg) {
            int left = segment.left,
                right = segment.right;
            if (left == -1) {
                continue;
            }
            if (end == -1 || left > end) {
                end = right;
                ans.add(s.substring(left, right + 1));
            }
        }
        return ans;
    }

    class Seg implements Comparable<Seg> {

        int left, right;

        public Seg(int left, int right) {
            this.left = left;
            this.right = right;
        }

        public int compareTo(Seg rhs) {
            if (right == rhs.right) {
                return rhs.left - left;
            }
            return right - rhs.right;
        }
    }
}
```

### 💡 Approach 2: 100% - [Hard Problem with Easy Approach ] with 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2.java`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2.java)

#### 📝 Explanation

**Intuition**

A valid substring must contain every occurrence of every character that appears inside it.

For each character, we can record:

- Its first occurrence.
- Its last occurrence.
- Its total frequency.

These values describe the interval that must be covered if that character belongs to a selected substring.

The key observation is that an interval `[left, right]` is complete when the total number of occurrences of the characters collected inside it equals:

This means every position inside the interval belongs to those characters, and all occurrences of those characters are contained inside the interval.

We can process characters in first-occurrence order and use a queue to build these valid intervals greedily.

**Approach**

1. Count the frequency of every character in `s`.

2. For every character, store:

3. Process the distinct characters in the order of their first appearance.

4. For each character, add its information to the front of the queue:

5. Scan the current queue and maintain:

6. After adding each queued character, check:

If this is true, `[left, right]` forms a complete valid substring.

7. Add:

to the result.

8. Clear the queue after selecting a valid substring so the next selected substring starts independently and does not overlap it.

9. Continue processing the remaining characters.

10. Return all selected substrings.

**Complexity**

- Time complexity:

`O(n)`

Building the frequency, first occurrence, and last occurrence information requires `O(n)` time.

There are at most `26` distinct lowercase English letters, so all queue operations and scans are bounded by a constant.

Therefore, the overall time complexity is:

`O(n)`

- Space complexity:

`O(n)`

The character information and queue contain at most `26` entries, which is `O(1)` auxiliary space.

However, the returned substrings can contain up to `O(n)` total characters.

Therefore, including the output:

`O(n)`

Auxiliary space excluding the output is:

`O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/solutions/8527189/)_

```java
import java.util.*;

public class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2 {
    public List<String> maxNumOfSubstrings(String s) {
        int[] count = new int[26];
        int[] first = new int[26];
        int[] last = new int[26];

        Arrays.fill(first, -1);
        Arrays.fill(last, -1);

        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            if (count[c] == 0) {
                first[c] = i;
                order.add(c);
            }

            count[c]++;
            last[c] = i;
        }

        List<String> res = new ArrayList<>();
        Deque<int[]> queue = new ArrayDeque<>();

        for (int c : order) {
            queue.addFirst(new int[]{
                first[c], last[c], count[c]
            });

            int left = Integer.MAX_VALUE;
            int right = Integer.MIN_VALUE;
            int total = 0;

            for (int[] item : queue) {
                total += item[2];
                left = Math.min(left, item[0]);
                right = Math.max(right, item[1]);

                if (total == right - left + 1) {
                    break;
                }
            }

            if (total == right - left + 1) {
                res.add(s.substring(left, right + 1));
                queue.clear();
            }
        }

        return res;
    }
}
```

### 💡 Approach 3: ᯓ★ Trust me it's not Hard! • Sorting → Greedy | Visual Flow ⚡︎ • Easy Explanation!✈︎ — [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3.java`](./Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3.java)

#### 📝 Explanation

***Growth comes from solving things you do not know yet!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- The key idea is simple:
A valid substring must contain ALL occurrences of every character inside it.

So while scanning:

• Find a character → check its last occurrence.
• If its last occurrence is outside our current range → expand `r`.
• If `firstOccurrence[x] < l` → invalid, because `x` appeared before our substring.

Example:

- Keep expanding until every character is fully included.

**⧉ Approach With Visualization!**

>*The steps below follow the code from top to bottom.*

**Step 1 : Record First and Last Occurrence of Every Character**

**Step 2 : Loop Over Each Character as a Candidate Start**

- We set our initial window to span all occurrences of `c`:

**Step 3 : Scan Inside the Window, Character by Character**

- Every character `x` inside the window gets checked against two rules!

**Rule A: Reject If `x` Appeared Before `l`**

- If `x` already appeared *before* our start, including `x` would force us to reach outside the substring  impossible:

- So this whole candidate is thrown away.

**Rule B: Expand `r` to Swallow All of `x`**

- This is the heart of the algorithm. Watch it run on `"abaabbcaaabbbccd"` starting from `'a'`:

- Inside this window we meet `b` and `c`, and both extend beyond it:

- Because `r` grew, the loop keeps scanning into the newly added region. Final window:

Now every character inside `[l..r]` has all its occurrences included. Without this expansion we'd have wrongly accepted `[ a b a a b b c a a ]`, even though `b` and `c` live outside it.

**Step 4 : Save the Interval as `{r, l}`**

Notice the **reversed** order storing `{r, l}` instead of `{l, r}` means the default sort in the next step orders by **ending position**, which is exactly what the greedy step needs.

**Step 5 : Sort by Earliest Ending**

**Step 6 : Greedily Take Non-Overlapping Intervals**

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/solutions/8527136/)_

```java
import java.util.*;

public class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3 {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();

        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, n);
        Arrays.fill(last, -1);

        // Find first and last occurrence
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            first[c] = Math.min(first[c], i);
            last[c] = i;
        }

        List<int[]> intervals = new ArrayList<>();

        // Build valid intervals
        for (int c = 0; c < 26; c++) {
            if (last[c] == -1) continue;

            int l = first[c];
            int r = last[c];
            boolean valid = true;

            for (int i = l; i <= r; i++) {
                int x = s.charAt(i) - 'a';

                // x has an occurrence before l
                if (first[x] < l) {
                    valid = false;
                    break;
                }

                // Must include all occurrences of x
                r = Math.max(r, last[x]);
            }

            if (valid)
                intervals.add(new int[]{r, l});
        }

        // Earliest ending interval first
        intervals.sort((a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        });

        List<String> ans = new ArrayList<>();
        int prevEnd = -1;

        for (int[] iv : intervals) {
            int r = iv[0], l = iv[1];
            if (l > prevEnd) {
                ans.add(s.substring(l, r + 1));
                prevEnd = r;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1520_maximum_number_of_non_overlapping_substrings/java/Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach1Test.java)
- [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1520_maximum_number_of_non_overlapping_substrings/java/Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach2Test.java)
- [`Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1520_maximum_number_of_non_overlapping_substrings/java/Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
