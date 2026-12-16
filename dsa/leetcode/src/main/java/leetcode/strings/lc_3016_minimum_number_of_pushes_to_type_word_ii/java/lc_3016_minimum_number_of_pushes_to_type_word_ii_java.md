<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3016 — Minimum Number of Pushes to Type Word II

### *Strings · Hash Table, String, Greedy, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3016** | 🟡 Medium | Hash Table, String, Greedy, Sorting, Counting | [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1.java`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1.java) · [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2.java`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2.java) · [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3.java`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` containing lowercase English letters.

Telephone keypads have keys mapped with **distinct** collections of lowercase English letters, which can be used to form words by pushing them. For example, the key `2` is mapped with `["a","b","c"]`, we need to push the key one time to type `"a"`, two times to type `"b"`, and three times to type `"c"` _._

It is allowed to remap the keys numbered `2` to `9` to **distinct** collections of letters. The keys can be remapped to **any** amount of letters, but each letter **must** be mapped to **exactly** one key. You need to find the **minimum** number of times the keys will be pushed to type the string `word`.

Return _the**minimum** number of pushes needed to type _`word` _after remapping the keys_.

An example mapping of letters to keys on a telephone keypad is given below. Note that `1`, `*`, `#`, and `0` do **not** map to any letters.

![](./images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img1.png)

**Example 1:**

![](./images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img2.png)
    
    
    **Input:** word = "abcde"
    **Output:** 5
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "a" -> one push on key 2
    "b" -> one push on key 3
    "c" -> one push on key 4
    "d" -> one push on key 5
    "e" -> one push on key 6
    Total cost is 1 + 1 + 1 + 1 + 1 = 5.
    It can be shown that no other mapping can provide a lower cost.
    

**Example 2:**

![](./images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img3.png)
    
    
    **Input:** word = "xyzxyzxyzxyz"
    **Output:** 12
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "x" -> one push on key 2
    "y" -> one push on key 3
    "z" -> one push on key 4
    Total cost is 1 * 4 + 1 * 4 + 1 * 4 = 12
    It can be shown that no other mapping can provide a lower cost.
    Note that the key 9 is not mapped to any letter: it is not necessary to map letters to every key, but to map all the letters.
    

**Example 3:**

![](./images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img4.png)
    
    
    **Input:** word = "aabbccddeeffgghhiiiiii"
    **Output:** 24
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "a" -> one push on key 2
    "b" -> one push on key 3
    "c" -> one push on key 4
    "d" -> one push on key 5
    "e" -> one push on key 6
    "f" -> one push on key 7
    "g" -> one push on key 8
    "h" -> two pushes on key 9
    "i" -> one push on key 9
    Total cost is 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 2 * 2 + 6 * 1 = 24.
    It can be shown that no other mapping can provide a lower cost.
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1.java`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1.java)

```java
import java.util.*;

public class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1 {

    public int minimumPushes(String word) {
        // Frequency array to store count of each letter
        int[] frequency = new int[26];

        // Count occurrences of each letter
        for (char c : word.toCharArray()) {
            frequency[c - 'a']++;
        }

        // Sort frequencies in descending order
        Arrays.sort(frequency);
        int[] sortedFrequency = new int[26];
        for (int i = 0; i < 26; i++) {
            sortedFrequency[i] = frequency[25 - i];
        }

        /*
        // Or do like this 
        // Sort frequencies in descending order
        Integer[] sortedFrequency = Arrays.stream(frequency).boxed().toArray(Integer[]::new);
        Arrays.sort(sortedFrequency, (a, b) -> b - a);
        */

        int totalPushes = 0;

        // Calculate total number of presses
        for (int i = 0; i < 26; i++) {
            if (sortedFrequency[i] == 0) break;
            totalPushes += (i / 8 + 1) * sortedFrequency[i];
        }

        return totalPushes;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2.java`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2.java)

```java
import java.util.*;

public class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2 {

    public int minimumPushes(String word) {
        // Frequency map to store count of each letter
        Map<Character, Integer> frequencyMap = new HashMap<>();

        // Count occurrences of each letter
        for (char c : word.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Priority queue to store frequencies in descending order
        PriorityQueue<Integer> frequencyQueue = new PriorityQueue<>(
            (a, b) -> b - a
        );
        frequencyQueue.addAll(frequencyMap.values());

        int totalPushes = 0;
        int index = 0;

        // Calculate total number of presses
        while (!frequencyQueue.isEmpty()) {
            totalPushes += (index / 8 + 1) * frequencyQueue.poll();
            index++;
        }

        return totalPushes;
    }
}
```

### 💡 Approach 3: Supe Easy Solution... Count and Sort  — [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3.java`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3.java)

#### 📝 Explanation

**Approach**

Count Frequencies: Count how many times each letter appears in the word using a fixed-size array of size 26.

Sort: Sort these counts so we know which letters appear the most.

Greedy Assignment: Process the most frequent letters first. We use a math trick (25 - i) / 8 + 1 to figure out the push cost:

The top 8 most frequent letters cost 1 push.

The next 8 cost 2 pushes.

The next 8 cost 3 pushes, and so on.

**Complexity**

- Time complexity:

    O(N)

    O(26 log 26) for sorting as the size is fixed for 26 and runs in
    O(1)

    And overall TC is O(1)

- Space complexity:

    The freq array always takes a fixed size of 26, which requires
    O(1) auxiliary space

    The call to word.toCharArray() allocates a new character array equal to the length of the string, resulting in O(N) temporary
    space

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-ii/solutions/8431666/)_

```java
import java.util.*;

public class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3 {
    public int minimumPushes(String word) {
        int[] freq = new int[26];
        for (char c : word.toCharArray()) 
            freq[c - 'a']++;
        
        Arrays.sort(freq);
        int ans = 0;
        for (int i = 25; i >= 0 && freq[i] > 0; i--) 
            ans += freq[i] * ((25 - i) / 8 + 1);
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/java/Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1Test.java)
- [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/java/Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2Test.java)
- [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/java/Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
