<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #438 — Find All Anagrams in a String

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#438** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution0438_FindAllAnagramsInAString_Approach1.java`](./Solution0438_FindAllAnagramsInAString_Approach1.java) · [`Solution0438_FindAllAnagramsInAString_Approach2.java`](./Solution0438_FindAllAnagramsInAString_Approach2.java) · [`Solution0438_FindAllAnagramsInAString_Approach3.java`](./Solution0438_FindAllAnagramsInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-anagrams-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `p`, return an array of all the start indices of `p`'s anagrams in `s`. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** s = "cbaebabacd", p = "abc"
    **Output:** [0,6]
    **Explanation:**
    The substring with start index = 0 is "cba", which is an anagram of "abc".
    The substring with start index = 6 is "bac", which is an anagram of "abc".
    

**Example 2:**
    
    
    **Input:** s = "abab", p = "ab"
    **Output:** [0,1,2]
    **Explanation:**
    The substring with start index = 0 is "ab", which is an anagram of "ab".
    The substring with start index = 1 is "ba", which is an anagram of "ab".
    The substring with start index = 2 is "ab", which is an anagram of "ab".
    

**Constraints:**

  * `1 <= s.length, p.length <= 3 * 10^4`
  * `s` and `p` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Sliding Window Java Solution, O(n), (6ms, 90% beat) — [`Solution0438_FindAllAnagramsInAString_Approach1.java`](./Solution0438_FindAllAnagramsInAString_Approach1.java)

#### 📝 Explanation

**Approach: Sliding Window + Frequency Count**

---

- We use two frequency arrays (freq1 for current window in s, and freq2 for p).
- Initialize both with the first p.length() characters.
- If they match, index 0 is an anagram start.
- Then slide the window one character at a time:
- Decrease count of outgoing char, increase count of incoming char.
- Compare freq1 with freq2. If equal, add current start index to result.

**Time: O(n), Space: O(1)**

---

_Explanation source: [original post](https://leetcode.com/problems/find-all-anagrams-in-a-string/solutions/792028/)_

```java
import java.util.*;

public class Solution0438_FindAllAnagramsInAString_Approach1 {
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq1 = new int[26]; // Frequency of current window in 's'
        int[] freq2 = new int[26]; // Frequency of characters in 'p'
        List<Integer> list = new ArrayList<>();

        // If 's' is shorter than 'p', no anagrams possible
        if (s.length() < p.length())
            return list;

        // Initialize frequency arrays with the first 'p.length()' characters
        for (int i = 0; i < p.length(); i++) {
            freq1[s.charAt(i) - 'a']++;
            freq2[p.charAt(i) - 'a']++;
        }

        int start = 0, end = p.length();

        // Check if initial window is an anagram
        if (Arrays.equals(freq1, freq2))
            list.add(start);

        // Slide the window over the rest of 's'
        while (end < s.length()) {
            freq1[s.charAt(start) - 'a']--; // Remove leftmost char of previous window
            freq1[s.charAt(end) - 'a']++;   // Add new char to current window

            start++;
            end++;

            // If window frequencies match, it's an anagram
            if (Arrays.equals(freq1, freq2))
                list.add(start);
        }

        return list;
    }
}
```

### 💡 Approach 2: Beats 94.70%✅| Sliding Window🚀| JAVA/C++/Python/JS | O(n) Time & O(1) Space — [`Solution0438_FindAllAnagramsInAString_Approach2.java`](./Solution0438_FindAllAnagramsInAString_Approach2.java)

#### 📝 Explanation

**🚀 Intuition**

We are asked to find all starting indices of substrings in `s` that are anagrams of `p`.

An anagram means:

* same characters
* same frequency
* same length

Instead of generating all permutations, we use a **sliding window of fixed size = length of `p`**, and compare character frequencies between `p` and each window in `s`.

---

**🛠️ Approach**

We maintain two frequency arrays:

* `a[]` → frequency of characters in string `p`
* `b[]` → frequency of characters in the current window of `s`

**Steps**

1. If `s.length < p.length`, return empty list
2. Build frequency arrays for:

   * `p`
   * first window of `s` (size = `p.length`)
3. If both arrays match, add index `0`
4. Slide the window over `s`:

   * Add new character (right side)
   * Remove old character (left side)
   * Compare frequency arrays
5. If match → add starting index

---

**⏱️ Complexity**

**⏳ Time Complexity**

$$O(n)$$
Each character is processed once, and array comparison is constant time (26 letters).

---

**🧠 Space Complexity**

$$O(1)$$
We use fixed-size arrays of length 26, independent of input size.

---

**💡 Key Insight**

Instead of checking every substring individually, we maintain a **rolling frequency window** over `s` and compare it with `p`.

This reduces the problem from exponential/substring checking to **linear-time sliding window matching**.

_Explanation source: [original post](https://leetcode.com/problems/find-all-anagrams-in-a-string/solutions/8322833/)_

```java
import java.util.*;

public class Solution0438_FindAllAnagramsInAString_Approach2 {
    public List<Integer> findAnagrams(String s, String p) {
        int n1 = s.length();  
        int n2 = p.length();  

        List<Integer> ans = new ArrayList<>();

        if (n1 < n2) return ans;

        int[] a = new int[26]; 
        int[] b = new int[26]; 

        for (int i = 0; i < n2; i++) {
            a[p.charAt(i) - 'a']++;
            b[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(a, b)) {
            ans.add(0);
        }

        for (int i = n2; i < n1; i++) {
            b[s.charAt(i) - 'a']++;           
            b[s.charAt(i - n2) - 'a']--;     

            if (Arrays.equals(a, b)) {
                ans.add(i - n2 + 1);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0438_FindAllAnagramsInAString_Approach3.java`](./Solution0438_FindAllAnagramsInAString_Approach3.java)

```java
import java.util.*;

public class Solution0438_FindAllAnagramsInAString_Approach3 {
    public List<Integer> findAnagrams(String s, String p) {
        int startIndex = 0;
        Map<Character, Integer> pMap = new HashMap<>(), sMap = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        
        for(char c: p.toCharArray())
            pMap.put(c, 1 + pMap.getOrDefault(c, 0));
        
        for(int i = 0; i < s.length(); i++) {
            sMap.put(s.charAt(i), 1 + sMap.getOrDefault(s.charAt(i), 0));
            
            if(i >= p.length() - 1) {
                if(sMap.equals(pMap))
                    res.add(startIndex);
                
                //if current character is in sMap, remove it and re-update the map.
                if(sMap.containsKey(s.charAt(startIndex))) {
                    sMap.put(s.charAt(startIndex), sMap.get(s.charAt(startIndex)) - 1);
                    if(sMap.get(s.charAt(startIndex)) == 0)
                        sMap.remove(s.charAt(startIndex));
                }
                startIndex += 1;
            }
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0438_FindAllAnagramsInAString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0438_find_all_anagrams_in_a_string/java/Solution0438_FindAllAnagramsInAString_Approach1Test.java)
- [`Solution0438_FindAllAnagramsInAString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0438_find_all_anagrams_in_a_string/java/Solution0438_FindAllAnagramsInAString_Approach2Test.java)
- [`Solution0438_FindAllAnagramsInAString_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0438_find_all_anagrams_in_a_string/java/Solution0438_FindAllAnagramsInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
