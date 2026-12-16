<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2904 — Shortest and Lexicographically Smallest Beautiful String

### *Sliding Window & Two Pointers · String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2904** | 🟡 Medium | String, Sliding Window | [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1.java`](./Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1.java) · [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2.java`](./Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2.java) · [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3.java`](./Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s` and a positive integer `k`.

A substring of `s` is **beautiful** if the number of `1`'s in it is exactly `k`.

Let `len` be the length of the **shortest** beautiful substring.

Return _the lexicographically**smallest** beautiful substring of string _`s` _with length equal to_`len`. If `s` doesn't contain a beautiful substring, return _an**empty** string_.

A string `a` is lexicographically **larger** than a string `b` (of the same length) if in the first position where `a` and `b` differ, `a` has a character strictly larger than the corresponding character in `b`.

  * For example, `"abcd"` is lexicographically larger than `"abcc"` because the first position they differ is at the fourth character, and `d` is greater than `c`.



**Example 1:**
    
    
    **Input:** s = "100011001", k = 3
    **Output:** "11001"
    **Explanation:** There are 7 beautiful substrings in this example:
    1. The substring "_100011_ 001".
    2. The substring "_1000110_ 01".
    3. The substring "_10001100_ 1".
    4. The substring "1 _00011001_ ".
    5. The substring "10 _0011001_ ".
    6. The substring "100 _011001_ ".
    7. The substring "1000 _11001_ ".
    The length of the shortest beautiful substring is 5.
    The lexicographically smallest beautiful substring with length 5 is the substring "11001".
    

**Example 2:**
    
    
    **Input:** s = "1011", k = 2
    **Output:** "11"
    **Explanation:** There are 3 beautiful substrings in this example:
    1. The substring "_101_ 1".
    2. The substring "1 _011_ ".
    3. The substring "10 _11_ ".
    The length of the shortest beautiful substring is 2.
    The lexicographically smallest beautiful substring with length 2 is the substring "11".
    

**Example 3:**
    
    
    **Input:** s = "000", k = 1
    **Output:** ""
    **Explanation:** There are no beautiful substrings in this example.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `1 <= k <= s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1.java`](./Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1.java)

```java
import java.util.*;

public class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1 {

    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();
        for (int m = k; m <= n; m++) {
            String ans = "";
            for (int i = m; i <= n; i++) {
                String t = s.substring(i - m, i);
                int cnt = 0;
                for (int j = 0; j < t.length(); j++) {
                    cnt += t.charAt(j) - '0';
                }
                if ((ans.isEmpty() || t.compareTo(ans) < 0) && cnt == k) {
                    ans = t;
                }
            }
            if (!ans.isEmpty()) {
                return ans;
            }
        }
        return "";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2.java`](./Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2.java)

```java
import java.util.*;

public class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2 {

    public String shortestBeautifulSubstring(String s, int k) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) total += s.charAt(i) - '0';
        if (total < k) return "";
        String ans = s;
        int cnt = 0,
            left = 0;
        for (int right = 0; right < s.length(); right++) {
            cnt += s.charAt(right) - '0';
            while (cnt > k || s.charAt(left) == '0') {
                cnt -= s.charAt(left++) - '0';
            }
            if (cnt == k) {
                String t = s.substring(left, right + 1);
                if (
                    t.length() < ans.length() ||
                    (t.length() == ans.length() && t.compareTo(ans) < 0)
                ) {
                    ans = t;
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🧩 100% Beats! | Master Sliding Window | 3 Approachs, No Unnecessary Drama! — [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3.java`](./Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3.java)

#### 📝 Explanation

**Motivation!**

"Don't wish for it, Work for it!" -

**Problem in Simple Words**

We are given:

- A binary string `s` containing only `0` and `1`.
- An integer `k`.

A substring is called **beautiful** if it contains exactly `k` ones.

We need to find:

1. The **shortest** beautiful substring.
2. If multiple substrings have the same shortest length, return the **lexicographically smallest** one.

If no substring contains exactly `k` ones, return `""`.

**Example**

In this example, since "11001" is the only beautiful substring of the shortest length (5), it is automatically the lexicographically smallest.
if there were multiple beautiful substrings of this minimum length, we would then compare them to determine the final answer.

---

**1. Intuition**

There are two things we care about:

1. Exactly `k` ones
2. Minimum length

And after finding the minimum length:

3. Lexicographically smallest substring

Because:

the constraints are very small, so we don't need a complicated data structure. We can simply try every possible starting position and expand the substring to the right.

The key observation is:

> Once a substring already contains more than `k` ones, extending it further can never bring the number of ones back down to `k`.

So we can safely stop.

---

**2. Working Example**

Let's take:

We need exactly 2 ones.

Start from index 0:

Now start from index 1:

Both `"101"` and `"011"` have length 3. Comparing them:

so `"011" < "101"`.

However, there is an even shorter substring — starting at index 2:

`"11"` has length 2, which beats both length-3 candidates.

So the final answer is:

---

**3. Approach 1 — Brute Force With Early Stopping**

This is the simplest and most beginner-friendly approach.

**Step 1 — Try Every Starting Position**

For every `i = 0 ... n-1`, we start building a substring:

**Step 2 — Count Ones**

While expanding the substring:

We only need to count `1`s, since the condition only depends on how many ones are present.

**Step 3 — Stop If Ones Become Greater Than `k`**

Suppose `k = 3` and our current substring already has `4` ones. Adding more characters cannot reduce the number of ones, so no longer substring starting at `i` can be valid:

This early exit is what keeps this approach reasonable.

**Step 4 — We Found Exactly `k` Ones**

When `oneCnt == k`, the current substring is beautiful. We compare it against our best answer so far:

- No answer yet → store it directly.
- Shorter than current best → replace it.
- Same length → keep the lexicographically smaller one.

**Complexity**

There are two nested loops: `i` for the starting position and `j` for the ending position. In the worst case, we may examine every substring, giving:

$$
O(n^2)
$$

possible substrings. However, building `cur` character by character and comparing strings can itself take up to `O(n)`. So for a strict analysis of this exact implementation:

$$
\boxed{O(n^3)}
$$

can occur because of the string operations. With the given constraint `n <= 100`, this is completely fine.

| Time | Space |
|---|---|
| `O(n^3)` worst case for this exact implementation | `O(n)` for the current substring and answer |

---

**4. Approach 2 — Sliding Window**

We can do better by observing something important: we need a substring with exactly `k` ones. Instead of generating every substring, we maintain a window `[left ... right]` and track how many ones are inside it. Once the window contains exactly `k` ones, we shrink it as much as possible.

This avoids checking every possible substring.

**Why Can We Shrink the Window?**

Suppose `s = "100011001"`, `k = 3`, and our current window contains exactly 3 ones. If the leftmost characters are zeros:

removing those zeros does not change the number of ones, so we should remove them:

Both contain exactly 3 ones, but `length("11001") < length("0011001")`. So whenever we have exactly `k` ones, we should strip unnecessary leading zeros — this gives the shortest possible substring for the current right boundary.

**Sliding Window Example**

Take `s = "100011001"`, `k = 3`. The window `100011001` contains three ones, so it's beautiful. Now remove unnecessary zeros from the left:

We stop at `11001`, because removing the next character would remove a `1`. So `"11001"` is the shortest beautiful substring ending at this position. We repeat this for every window and keep the best answer.

**Complexity**

The `left` pointer only moves forward, and so does `right`. Each character is processed only a constant number of times, so maintaining the window itself takes:

$$
\boxed{O(n)}
$$

However, we build a substring (`s.substr(...)` / `s.substring(...)` / `s[left:right+1]`) every time we find a candidate, which can take `O(n)`. There can be `O(n)` candidate windows, so the strict complexity of this exact implementation becomes:

$$
\boxed{O(n^2)}
$$

With `n <= 100`, this is still easily fast enough.

| Time | Space |
|---|---|
| `O(n^2)` worst case for this exact implementation | `O(n)` for storing the answer/current substring |

---

**5. Approach 3 — Store Positions of All Ones**

There is another clean way to look at the problem.

A beautiful substring must contain exactly `k` ones. So instead of caring about every zero, first record where all the ones occur.

For example, `s = "100011001"` has ones at positions:

Every beautiful substring containing exactly `k = 3` ones must contain some consecutive group of 3 ones from this list. Here:

are the two possible groups. For each group, the shortest substring containing those ones is obtained by taking `start` as the position of the first one and `end` as the position of the last one:

Both contain exactly 3 ones. The shorter one is `"11001"`, so that's the answer.

**Why Does This Work?**

Suppose `k = 3` and three consecutive ones occur at positions `p1, p2, p3`. Any substring containing exactly these three ones must start no later than `p1` and end no earlier than `p3`. To make it as short as possible, we should not include any unnecessary zeros on either side:

So every possible shortest beautiful substring corresponds to some consecutive group of `k` ones. This gives a very clean solution.

**Complexity**

Let `n = s.length()`. Finding the positions of ones takes `O(n)`, and checking every group of `k` ones takes `O(n)`. But constructing each candidate substring can take `O(n)`, so for this exact implementation:

$$
\boxed{O(n^2)}
$$

worst-case time.

$$
\boxed{O(n)}
$$

space, for storing the positions of the ones. Because `n <= 100`, this is completely acceptable.

---

**6. Which Approach Is Best?**

| Approach | Time | Space | Main Idea |
|---|---|---|---|
| Brute Force | `O(n^3)` exact implementation | `O(n)` | Try every substring |
| Sliding Window | `O(n^2)` exact implementation | `O(n)` | Maintain a window with `k` ones |
| Positions of Ones | `O(n^2)` exact implementation | `O(n)` | Check every consecutive group of `k` ones |

Approach 3 is the cleanest of the three. The problem is not really about all substrings — it's about choosing `k` consecutive ones and finding the shortest substring that contains them. That single observation removes a lot of unnecessary work.

---

**7. A Very Important Observation About Lexicographical Order**

Suppose two candidate answers have the same length:

Compare from left to right:

Therefore `"10011" < "10101"`.

In C++, `cur < ans` already performs lexicographical comparison directly on `string`. In Java, the same comparison is done with `cur.compareTo(ans) < 0`. In Python, `cur < ans` again works directly on strings.

So the final comparison in every approach is:

The priority is always:

1. Shorter length
2. If same length, lexicographically smaller

These priorities should never be reversed.

---

**8. Edge Cases**

**Not Enough Ones**

**Exactly `k` Ones**

**Consecutive Ones**

---

---

**UpVote!**

_Explanation source: [original post](https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/solutions/8483107/)_

```java
import java.util.*;

public class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3 {
    public String shortestBeautifulSubstring(String s, int k) {
        String ans = "";
        int n = s.length();

        for (int i = 0; i < n; i++) {

            int oneCnt = 0;
            StringBuilder cur = new StringBuilder();

            for (int j = i; j < n; j++) {

                cur.append(s.charAt(j));

                if (s.charAt(j) == '1')
                    oneCnt++;

                // More than k ones can never become valid again
                if (oneCnt > k)
                    break;

                if (oneCnt == k) {
                    String curStr = cur.toString();

                    if (ans.isEmpty() ||
                        curStr.length() < ans.length() ||
                        (curStr.length() == ans.length() && curStr.compareTo(ans) < 0)) {

                        ans = curStr;
                    }
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2904_shortest_and_lexicographically_smallest_beautiful_string/java/Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1Test.java)
- [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2904_shortest_and_lexicographically_smallest_beautiful_string/java/Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2Test.java)
- [`Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2904_shortest_and_lexicographically_smallest_beautiful_string/java/Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
