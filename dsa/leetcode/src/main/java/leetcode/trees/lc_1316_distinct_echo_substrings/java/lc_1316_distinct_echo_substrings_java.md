<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1316 — Distinct Echo Substrings

### *Trees & Tries · String, Trie, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1316** | 🔴 Hard | String, Trie, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree | [`Solution1316_DistinctEchoSubstrings_Approach1.java`](./Solution1316_DistinctEchoSubstrings_Approach1.java) · [`Solution1316_DistinctEchoSubstrings_Approach2.java`](./Solution1316_DistinctEchoSubstrings_Approach2.java) · [`Solution1316_DistinctEchoSubstrings_Approach3.java`](./Solution1316_DistinctEchoSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/distinct-echo-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Return the number of **distinct** non-empty substrings of `text` that can be written as the concatenation of some string with itself (i.e. it can be written as `a + a` where `a` is some string).

**Example 1:**
    
    
    **Input:** text = "abcabcabc"
    **Output:** 3
    **Explanation:** The 3 substrings are "abcabc", "bcabca" and "cabcab".
    

**Example 2:**
    
    
    **Input:** text = "leetcodeleetcode"
    **Output:** 2
    **Explanation:** The 2 substrings are "ee" and "leetcodeleetcode".
    

**Constraints:**

  * `1 <= text.length <= 2000`
  * `text` has only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution1316_DistinctEchoSubstrings_Approach1.java`](./Solution1316_DistinctEchoSubstrings_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/distinct-echo-substrings/solutions/8573279/)_

```java
import java.util.*;

public class Solution1316_DistinctEchoSubstrings_Approach1 {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        Set<String> set = new HashSet<>();
        for(int start = 0;start<n-1;start++)
        {
            for(int end=start+1;end<n;end++)
            {
                if((end-start) % 2 != 0)
                {
                if(palindrome(text,start,end))
                {
                    String s = text.substring(start,end+1);
                    set.add(s);
                }
                }
            }
        }
        return set.size();
    }
    boolean palindrome(String text,int start,int end)
    {
        int mid = start+((end-start)/2 + 1);
        while(mid<=end)
        {
            if(text.charAt(start)!=text.charAt(mid))return false;
            start++;
            mid++;
        }
        return true;
    }
}
```

### 💡 Approach 2: Step by Step explanation Brute Force -> KMP -> Karp Rabin | Karp Rabin | KMP | Beats 88%  — [`Solution1316_DistinctEchoSubstrings_Approach2.java`](./Solution1316_DistinctEchoSubstrings_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to compare the first half of every substring with its second half.

For every substring that can be split into two equal halves, we need to check whether:

If they match, it is an echo substring.

So the main problem is efficiently comparing a large number of pairs of substrings.

My first thought was **KMP**, since this is a string-matching problem. After trying that, I moved to **Rabin-Karp / rolling hash**, where the idea is to compare the hashes of the two halves instead of comparing their characters one by one.

The main optimization was realizing that with **prefix hashing**, I can get the hash of any substring in `O(1)`.

---

**Approach**

I went through several iterations before reaching the final solution.

**1. KMP / LPS**

My first attempt was to use KMP's LPS array.

For every starting index `i`, I build the LPS array for the suffix `text[i...]`.

Whenever the current substring has an even length, I check whether its LPS is at least half of its length. If that condition is satisfied, I compare the two halves directly and add the substring to a `HashSet`.

The idea was to reuse KMP's prefix/suffix matching information instead of comparing every substring from scratch.

This works, but the implementation became more complicated than I wanted, especially because I still had to perform direct comparisons and create substrings.

So I tried Rabin-Karp.

---

**2. Rabin-Karp / Rolling Hash**

The idea with Rabin-Karp is simple:

For every starting index `i` and half-length `len`, compare:

with:

Instead of comparing them character by character, calculate their hashes.

Initially, I was rebuilding the hash of the substrings repeatedly.

That is unnecessary work.

So I moved to **prefix hashing**.

I maintain:

and:

Then the hash of any substring `[l, r)` is:

This lets me compare two substrings in `O(1)`.

---

**3. Karp rabin Prefix Hash + Direct String Comparison**

My first prefix-hash version used the hash as a quick check, but I also compared the actual strings to make sure there was no hash collision.

The hash gives me a fast filter, while `.equals()` guarantees that the two halves are actually equal.

However, I noticed that I was defeating some of the benefit of rolling hash by still creating and comparing substrings.

So I removed the direct string comparison.

---

**4. karp rabin Prefix Hash but without string comparison**

Now the hash itself determines whether the two halves match.

If:

I store the actual echo substring in the set.

This is much cleaner.

But there is still one unnecessary operation:

Every time we find an echo substring, we create a new `String`.

Since I already have its hash, I can use that hash for deduplication as well.

---

**5. Replaced Set from String to Long**

Instead of storing the actual substring we could just store hash (storing subtring and doing .equalTo() is also as good as this but just to get ahead on the graph these are a few optimizations):

I store its hash:

So when the two halves match, I simply add the hash to the set.

This removes the repeated substring creation.

The important observation that made the final version possible was:

So we can check every possible `(start, len)` pair in constant time.

There are `O(n²)` such pairs, giving an overall `O(n²)` solution.

This solution does rely on the probability of a rolling-hash collision being negligible with the chosen modulus.

---

**Complexity**

* Time complexity: $$O(n^2)$$

  We consider every possible starting position and every possible half-length. Prefix hashing lets us calculate both substring hashes in `O(1)`.

* Space complexity: $$O(n^2)$$

  The prefix hash and power arrays use `O(n)` space. In the worst case, the `HashSet` can contain `O(n²)` distinct echo-substring hashes.

_Explanation source: [original post](https://leetcode.com/problems/distinct-echo-substrings/solutions/8478794/)_

```java
import java.util.*;

public class Solution1316_DistinctEchoSubstrings_Approach2 {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            int lps[] = new int[n - i];
            int idx = 0;

            for (int j = i + 1; j < n; j++) {

                while (idx != 0 &&
                       text.charAt(j) != text.charAt(idx + i)) {
                    idx = lps[idx - 1];
                }

                if (text.charAt(idx + i) == text.charAt(j)) {
                    lps[j - i] = ++idx;
                }

                if ((j - i + 1) % 2 == 0 &&
                    lps[j - i] >= (j - i + 1) / 2) {

                    boolean add = true;

                    for (int x = 0;
                         x < (j - i + 1) / 2;
                         x++) {

                        if (text.charAt(i + x) !=
                            text.charAt(i + (j - i + 1) / 2 + x)) {

                            add = false;
                            break;
                        }
                    }

                    if (add) {
                        set.add(text.substring(i, j + 1));
                    }
                }
            }
        }

        return set.size();
    }
}
```

### 💡 Approach 3: From brute force to rolling hash technique , just one line change , withe easy concept. — [`Solution1316_DistinctEchoSubstrings_Approach3.java`](./Solution1316_DistinctEchoSubstrings_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Intuition is easy , just start at one index and find the next substring of same length if they are equal you found one answer and similarly do it for all substring, Now checking substrings is O(N) and so the total time complexity would be O(N ^ 3)
Now using rolling hash , we can directly reduce the substring lookup in O(1) instead of calling substring function.
If you don't know about rolling hash and basics of modular arithmetics you won't get this approach. It's a very easy implementation of rolling hash.

**Approach**

<!-- Describe your approach to solving the problem. -->
The brute force approach uses substring function call whic is replaced by rolling hash technique which optimizes it form O(N) to O(1).

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N^2)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(3*N) == O(N)

_Explanation source: [original post](https://leetcode.com/problems/distinct-echo-substrings/solutions/7441715/)_

```java
import java.util.*;

public class Solution1316_DistinctEchoSubstrings_Approach3 {
    public int distinctEchoSubstrings(String text)
    {
        int count = 0;

        long base = 131;
        long mod = (long) 1e9 + 7;

        Set<Long> seen = new HashSet<>();

        int n = text.length();
        long[] pow = new long[n + 1];
        long[] pref = new long[n + 1];
        pow[0] = 1;
        pref[0] = 0;
        for (int i = 0; i < n; i++)
        {
            pow[i + 1] = (pow[i] * base) % mod;
            pref[i + 1] = (pref[i] + (pow[i] * text.charAt(i))) % mod;
        }

        for (int i = 0; i < text.length(); i++)
        {
            for (int len = 1; len < text.length(); len++)
            {
                int startIndex = i + len;
                int endIndex = (2 * len) + i;
                if (startIndex <= text.length() && endIndex <= text.length())
                {

                    long firstHash = (((pref[startIndex] - pref[i] + mod) % mod) * pow[n - i]) % mod; //in brute force you would be calling substring(i , startIndex) --> O(N)
                    long secondHash = (((pref[endIndex] - pref[startIndex] + mod) % mod) * pow[n - startIndex]) % mod; //in brute force you would be calling substring(startIndex , endIndex) and then equate both , instead of that use rolling hash and equate both hashes in O(1).

                    if (firstHash == secondHash && !seen.contains(firstHash))
                    {
                        count++;
                        seen.add(firstHash);
                    }
                }
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1316_DistinctEchoSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1316_distinct_echo_substrings/java/Solution1316_DistinctEchoSubstrings_Approach1Test.java)
- [`Solution1316_DistinctEchoSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1316_distinct_echo_substrings/java/Solution1316_DistinctEchoSubstrings_Approach2Test.java)
- [`Solution1316_DistinctEchoSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1316_distinct_echo_substrings/java/Solution1316_DistinctEchoSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
