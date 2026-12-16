<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3045 — Count Prefix and Suffix Pairs II

### *Trees & Tries · Array, String, Trie, Rolling Hash, String Matching, Hash Function, Z Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3045** | 🔴 Hard | Array, String, Trie, Rolling Hash, String Matching, Hash Function, Z Algorithm | [`Solution3045_CountPrefixAndSuffixPairsIi_Approach1.java`](./Solution3045_CountPrefixAndSuffixPairsIi_Approach1.java) · [`Solution3045_CountPrefixAndSuffixPairsIi_Approach2.java`](./Solution3045_CountPrefixAndSuffixPairsIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-prefix-and-suffix-pairs-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string array `words`.

Let's define a **boolean** function `isPrefixAndSuffix` that takes two strings, `str1` and `str2`:

  * `isPrefixAndSuffix(str1, str2)` returns `true` if `str1` is **both** a prefix and a suffix of `str2`, and `false` otherwise.



For example, `isPrefixAndSuffix("aba", "ababa")` is `true` because `"aba"` is a prefix of `"ababa"` and also a suffix, but `isPrefixAndSuffix("abc", "abcd")` is `false`.

Return _an integer denoting the**number** of index pairs _`(i _,_ j)`_such that_`i < j` _, and_`isPrefixAndSuffix(words[i], words[j])`_is_`true` _._

**Example 1:**
    
    
    **Input:** words = ["a","aba","ababa","aa"]
    **Output:** 4
    **Explanation:** In this example, the counted index pairs are:
    i = 0 and j = 1 because isPrefixAndSuffix("a", "aba") is true.
    i = 0 and j = 2 because isPrefixAndSuffix("a", "ababa") is true.
    i = 0 and j = 3 because isPrefixAndSuffix("a", "aa") is true.
    i = 1 and j = 2 because isPrefixAndSuffix("aba", "ababa") is true.
    Therefore, the answer is 4.

**Example 2:**
    
    
    **Input:** words = ["pa","papa","ma","mama"]
    **Output:** 2
    **Explanation:** In this example, the counted index pairs are:
    i = 0 and j = 1 because isPrefixAndSuffix("pa", "papa") is true.
    i = 2 and j = 3 because isPrefixAndSuffix("ma", "mama") is true.
    Therefore, the answer is 2.  

**Example 3:**
    
    
    **Input:** words = ["abab","ab"]
    **Output:** 0
    **Explanation:** In this example, the only valid index pair is i = 0 and j = 1, and isPrefixAndSuffix("abab", "ab") is false.
    Therefore, the answer is 0.

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `1 <= words[i].length <= 10^5`
  * `words[i]` consists only of lowercase English letters.
  * The sum of the lengths of all `words[i]` does not exceed `5 * 10^5`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest and intuitive solution ✨ — [`Solution3045_CountPrefixAndSuffixPairsIi_Approach1.java`](./Solution3045_CountPrefixAndSuffixPairsIi_Approach1.java)

#### 📝 Explanation

**Intuition**

The task is to find pairs of words `i , j` such that:
- A previous word `words[i]` is both a **prefix** and a **suffix** of the current word `words[j]`

Instead of comparing every pair of words (brute force), we can use a **hashmap** to efficiently store and retrieve previously seen words and their frequencies. This allows us to:
1. Avoid redundant comparisons.
2. Quickly check if a previously seen word satisfies the prefix and suffix conditions for the current word.

---

**Key Idea**

- For every word `j` in the array (starting from the second word):
  1. Check all previously seen words `i < j` stored in the hashmap.
  2. Verify if the previous word is:
     - A prefix of the current word.
     - A suffix of the current word.
  3. If both conditions are satisfied, add the frequency of the previous word to the count.

---

**Approach**

1. Initialize a hashmap `m` to store words and their frequencies.
2. Iterate through the array of words:
   - For each current word, compare it with all previously stored words in the hashmap.
   - Check if the previous word is both a prefix and a suffix of the current word using substring comparison.
   - If a match is found, increment the count by the frequency of the previous word.
   - Add the current word to the hashmap (or increment its count if it already exists).
3. Return the total count.

---

**Complexity**

- **Time Complexity**:
  For each word:
  - Iterate through all previous words in the hashmap.
  - Perform substring comparisons, which take `O(len)`, where `len` is the length of the word.
  - Total complexity: `O(n m)`, where `n` is the number of words and `m` is the average length of the words.

- **Space Complexity**:
  - The hashmap stores all unique words, so space complexity is `O(n m)`

---

**Example**

**Input**

**Execution**

1. **Initialization**:
   - Hashmap: `m = {"aba": 1}`
   - Count: `0`

2. **Processing "ababa"**:
   - Compare with "aba":
     - Prefix: `"aba"` matches `"ababa".substring(0, 3)`
     - Suffix: `"aba"` matches `"ababa".substring(2, 5)`
     - Add `1` to count. Total: `count = 1`
   - Update hashmap: `m = {"aba": 1, "ababa": 1}`

3. **Processing "abc"**:
   - Compare with "aba": No match (prefix or suffix fails).
   - Compare with "ababa": No match (prefix or suffix fails).
   - Update hashmap: `m = {"aba": 1, "ababa": 1, "abc": 1}`

4. **Processing "aba"**:
   - Compare with "aba":
     - Prefix: `"aba"` matches `"aba".substring(0, 3)`
     - Suffix: `"aba"` matches `"aba".substring(0, 3)`
     - Add `1` to count. Total: `count = 2`
   - Compare with "ababa": No match (prefix or suffix fails).
   - Compare with "abc": No match (prefix or suffix fails).
   - Update hashmap: `m = {"aba": 2, "ababa": 1, "abc": 1}`

**Output**

Thank You !!

_Explanation source: [original post](https://leetcode.com/problems/count-prefix-and-suffix-pairs-ii/solutions/6249822/)_

```java
import java.util.*;

public class Solution3045_CountPrefixAndSuffixPairsIi_Approach1 {
    public long countPrefixSuffixPairs(String[] words) {
        long count = 0;
        Map<String, Integer> map = new HashMap<>();
        map.put(words[0], 1);

        for (int i = 1; i < words.length; i++) {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String prevWord = entry.getKey();
                int occurrence = entry.getValue();
                if (words[i].length() < prevWord.length()) continue;  // Skip if the previous word is longer
                
                // Check if the previous word is both a prefix and a suffix
                if (prevWord.equals(words[i].substring(0, prevWord.length())) &&
                    prevWord.equals(words[i].substring(words[i].length() - prevWord.length()))) {
                    count += occurrence;  // Add the frequency of the previous word
                }
            }
            map.put(words[i], map.getOrDefault(words[i], 0) + 1);  // Add the current word to the map
        }

        return count;
    }
}
```

### 💡 Approach 2: [Java] Trie, use two chars as key — [`Solution3045_CountPrefixAndSuffixPairsIi_Approach2.java`](./Solution3045_CountPrefixAndSuffixPairsIi_Approach2.java)

```java
import java.util.*;

public class Solution3045_CountPrefixAndSuffixPairsIi_Approach2{

public static long countPrefixSuffixPairs(String[] words){
	long pairCnt = 0;

	class TrieNode{
		public int cnt;
		public Map<Pair<Character, Character>, TrieNode> twoChToNext;
		public TrieNode(){
			this.cnt = 0;
			this.twoChToNext = new HashMap<>();
		}
	}

	var root = new TrieNode();
	for (int wordIdx = words.length - 1; wordIdx >= 0; wordIdx -= 1){
		String curWord = words[wordIdx];

		TrieNode cur = root;
		for (int i = 0; i < curWord.length(); i += 1){
			var leftRightCh = new Pair<>(curWord.charAt(i),
				curWord.charAt(curWord.length() - 1 - i));
			if (!cur.twoChToNext.containsKey(leftRightCh)){
				cur.twoChToNext.put(leftRightCh, new TrieNode());
			}
			cur = cur.twoChToNext.get(leftRightCh);
			cur.cnt += 1;
		}

		pairCnt += cur.cnt - 1;
	}

	return pairCnt;
}

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3045_CountPrefixAndSuffixPairsIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3045_count_prefix_and_suffix_pairs_ii/java/Solution3045_CountPrefixAndSuffixPairsIi_Approach1Test.java)
- [`Solution3045_CountPrefixAndSuffixPairsIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3045_count_prefix_and_suffix_pairs_ii/java/Solution3045_CountPrefixAndSuffixPairsIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
