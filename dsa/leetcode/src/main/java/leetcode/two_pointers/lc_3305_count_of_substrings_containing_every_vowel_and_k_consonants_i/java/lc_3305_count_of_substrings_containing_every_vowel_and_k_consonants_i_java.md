<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3305 — Count of Substrings Containing Every Vowel and K Consonants I

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3305** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI.java`](./Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI.java) | [Open Problem](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` and a **non-negative** integer `k`.

Return the total number of substrings of `word` that contain every vowel (`'a'`, `'e'`, `'i'`, `'o'`, and `'u'`) **at least** once and **exactly** `k` consonants.

**Example 1:**

**Input:** word = "aeioqq", k = 1

**Output:** 0

**Explanation:**

There is no substring with every vowel.

**Example 2:**

**Input:** word = "aeiou", k = 0

**Output:** 1

**Explanation:**

The only substring with every vowel and zero consonants is `word[0..4]`, which is `"aeiou"`.

**Example 3:**

**Input:** word = "ieaouqqieaouqq", k = 1

**Output:** 3

**Explanation:**

The substrings with every vowel and one consonant are:

  * `word[0..5]`, which is `"ieaouq"`.
  * `word[6..11]`, which is `"qieaou"`.
  * `word[7..12]`, which is `"ieaouq"`.



**Constraints:**

  * `5 <= word.length <= 250`
  * `word` consists only of lowercase English letters.
  * `0 <= k <= word.length - 5`

---

## ☕ Java Solutions

### 💡 Approach 1: Straight Forward Sliding window (3305 , 3306) — [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI.java`](./Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI.java)

#### 📝 Explanation

**Approach**

- Two-Pointer and Sliding Window Technique: Use two pointers, l_left and l_right, to create a sliding window that maintains the number of consonants and checks if all vowels are present.
- Dictionary for Vowel Count: Maintain a dictionary map to count the number of each vowel in the current window.
- Count Consonants: Keep track of the number of consonants in the window using the variable cons_count.
- Move r Pointer to Expand the Window: As we move the r pointer to the right, add vowels to the map and increment cons_count for consonants.
- Adjust Window Using l_right: When the number of consonants exceeds k, move l_right to the right until cons_count is equal to k again at this point it is stored in l_left (because its actually l_left). Now extra vowels at the left end are removed from map l_right is moved further.
- Check Valid Substring: Once cons_count == k and all vowels are present (len(map) == 5), add the number of valid substrings between l_left and l_right to the result.
- Output the Final Count: The final answer will be the number of such valid substrings found.

_Explanation source: [original post](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/solutions/5847569/)_

```java
import java.util.*;

public class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI {
    public long countOfSubstrings(String word, int k) {
        int n = word.length();
        long ans = 0; // final answer
        int cons_count = 0; // count of consonants

        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        Map<Character, Integer> map = new HashMap<>();

        int l_right = 0, l_left = 0;

        for (int r = 0; r < n; r++) {

            char cr = word.charAt(r);
            if (vowels.contains(cr)) {
                map.put(cr, map.getOrDefault(cr, 0) + 1);
            } else {
                cons_count++;
            }

            // lets make cons_count == k
            while (cons_count > k && l_right < r) {
                char cl = word.charAt(l_right);
                if (vowels.contains(cl)) {
                    int cnt = map.getOrDefault(cl, 0);
                    if (cnt == 1) {
                        map.remove(cl);
                    } else {
                        map.put(cl, cnt - 1);
                    }
                } else {
                    cons_count--;
                }
                l_right++;
                l_left = l_right; // l_left is extreme left at which cons_count == k
            }

            // even if cons_count == k, some vowels at the left side can be removed 
            // l_right is extreme right at which cons_count == k 
            while (cons_count == k && l_right < r) {
                char cl = word.charAt(l_right);
                if (vowels.contains(cl)) {
                    int cnt = map.getOrDefault(cl, 0);
                    if (cnt - 1 > 0) {
                        map.put(cl, cnt - 1);
                        l_right++;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }

            if (map.size() == 5 && cons_count == k) {
                ans += (l_right - l_left + 1);  // number of substrings between l_right, l_left
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsITest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3305_count_of_substrings_containing_every_vowel_and_k_consonants_i/java/Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
