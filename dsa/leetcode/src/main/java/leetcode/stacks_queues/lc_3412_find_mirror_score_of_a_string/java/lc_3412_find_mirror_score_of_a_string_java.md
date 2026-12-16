<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3412 — Find Mirror Score of a String

### *Stacks & Queues · Hash Table, String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3412** | 🟡 Medium | Hash Table, String, Stack, Simulation | [`Solution3412_FindMirrorScoreOfAString_Approach1.java`](./Solution3412_FindMirrorScoreOfAString_Approach1.java) · [`Solution3412_FindMirrorScoreOfAString_Approach2.java`](./Solution3412_FindMirrorScoreOfAString_Approach2.java) · [`Solution3412_FindMirrorScoreOfAString_Approach3.java`](./Solution3412_FindMirrorScoreOfAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-mirror-score-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`.

We define the **mirror** of a letter in the English alphabet as its corresponding letter when the alphabet is reversed. For example, the mirror of `'a'` is `'z'`, and the mirror of `'y'` is `'b'`.

Initially, all characters in the string `s` are **unmarked**.

You start with a score of 0, and you perform the following process on the string `s`:

  * Iterate through the string from left to right.
  * At each index `i`, find the closest **unmarked** index `j` such that `j < i` and `s[j]` is the mirror of `s[i]`. Then, **mark** both indices `i` and `j`, and add the value `i - j` to the total score.
  * If no such index `j` exists for the index `i`, move on to the next index without making any changes.



Return the total score at the end of the process.

**Example 1:**

**Input:** s = "aczzx"

**Output:** 5

**Explanation:**

  * `i = 0`. There is no index `j` that satisfies the conditions, so we skip.
  * `i = 1`. There is no index `j` that satisfies the conditions, so we skip.
  * `i = 2`. The closest index `j` that satisfies the conditions is `j = 0`, so we mark both indices 0 and 2, and then add `2 - 0 = 2` to the score.
  * `i = 3`. There is no index `j` that satisfies the conditions, so we skip.
  * `i = 4`. The closest index `j` that satisfies the conditions is `j = 1`, so we mark both indices 1 and 4, and then add `4 - 1 = 3` to the score.



**Example 2:**

**Input:** s = "abcdef"

**Output:** 0

**Explanation:**

For each index `i`, there is no index `j` that satisfies the conditions.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: [C++, Java] Using map of list - Explained  — [`Solution3412_FindMirrorScoreOfAString_Approach1.java`](./Solution3412_FindMirrorScoreOfAString_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- iterate over the string
- get the mirror and check if the mirror is in the map and also it has some indices against it
- If found then use it and remove it from the map list
- if we don't find a mirror for current char then add its index to the map for future use.

**Complexity**

- Time complexity: O(N)

- Space complexity: O(N)

_Explanation source: [original post](https://leetcode.com/problems/find-mirror-score-of-a-string/solutions/6232184/)_

```java
import java.util.*;

public class Solution3412_FindMirrorScoreOfAString_Approach1 {
    long calculateScore(String s) {
        long ans = 0;
        Map<Integer, List<Integer>> mp = new HashMap<>();
        for(int i= 0; i < s.length(); ++i){
            int cur = s.charAt(i) - 'a';
            int mirror = 25 - cur;
            if(mp.containsKey(mirror) && mp.get(mirror).size() > 0){
                ans += (long)i - (long)mp.get(mirror).get(mp.get(mirror).size() - 1);
                mp.get(mirror).remove(mp.get(mirror).size() - 1);
            }else mp.computeIfAbsent(cur, key -> new ArrayList<>()).add(i);
        }
        return ans;
    }
}
```

### 💡 Approach 2: [Java/C++/Python] Simulate, 26 Stacks — [`Solution3412_FindMirrorScoreOfAString_Approach2.java`](./Solution3412_FindMirrorScoreOfAString_Approach2.java)

#### 📝 Explanation

**Explanation**

`seen[a]` saves the indices for unmarked character.

For each character `a` in `s`,
where `a = s[i] - 'a'`.
we check if unmarked mirror `25 - a` exists.

If exists, we pop the last indice.
If not, we push the indice `i` to `seen[a]`

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/find-mirror-score-of-a-string/solutions/6232344/)_

```java
import java.util.*;

public class Solution3412_FindMirrorScoreOfAString_Approach2 {
    public long calculateScore(String s) {
            LinkedList<Integer>[] seen = new LinkedList[26];
            for (int i = 0; i < 26; ++i) {
                seen[i] = new LinkedList<>();
            }
            long res = 0;
            for (int i = 0; i < s.length(); ++i) {
                int a = s.charAt(i) - 'a';
                if (seen[25 - a].isEmpty()) {
                    seen[a].add(i);
                } else {
                    int j = seen[25 - a].pollLast();
                    res += i - j;
                }
            }
            return res;
        }
}
```

### 💡 Approach 3: ✅Using Map and Stack || 100% beats🔥 — [`Solution3412_FindMirrorScoreOfAString_Approach3.java`](./Solution3412_FindMirrorScoreOfAString_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem is about calculating a score based on the mirrored positions of characters in a string. The key insight is that for each character in the string, we can check its mirrored character (the character it corresponds to when flipped across the middle of the alphabet) and compute the score by calculating the distance between their positions.

The idea is to use a stack to track the positions of characters and their mirrors. Whenever we encounter a character, we either push it onto the stack or, if its mirrored counterpart is already present, calculate the score based on the difference between the current index and the previous index of its mirrored character.

**Approach**

1. Reverse Mapping: Create a map (revMap) that gives the mirrored character for each character from 'a' to 'z'. This mapping is simply the character that is the reflection of the current character across the middle of the alphabet.

2. For example, the mirrored counterpart of 'a' is 'z', 'b' is 'y', and so on.
Stack for Position Tracking: Use an array of stacks, where each stack corresponds to one character in the alphabet. The stack stores the indices of occurrences of each character as they appear in the string.

3. Score Calculation: Traverse the string character by character. For each character:
- If its mirrored counterpart has appeared before (i.e., its stack is not empty), pop the previous occurrence's index from the stack, calculate the difference between the current index and the previous index, and add this difference to the score.
- If its mirrored counterpart has not appeared before, push the current index onto the stack for that character.

4. Return Total Score: After traversing the entire string, the accumulated score will represent the total score based on mirrored distances.

**Complexity**

- Time complexity:
The algorithm traverses the string once, and for each character, it either pushes to or pops from a stack. Each stack operation (push or pop) takes constant time, so the overall time complexity is
O(n) where n is the length of the input string.

- Space complexity:
The space complexity is dominated by the stacks and the revMap. The revMap takes constant space O(26) (since there are 26 letters), and the stacks take at most O(n) space in total (in the worst case, if no mirrored characters are encountered). Hence, the overall space complexity is O(n).

_Explanation source: [original post](https://leetcode.com/problems/find-mirror-score-of-a-string/solutions/6232132/)_

```java
import java.util.*;

public class Solution3412_FindMirrorScoreOfAString_Approach3 {
    public long calculateScore(String str) {
        Map<Character, Character> revMap = new HashMap<>();
        for (char c = 'a'; c <= 'z'; ++c) {
            revMap.put(c, (char) ('z' - (c - 'a')));
        }

        long total = 0;
        Stack<Integer>[] stacks = new Stack[26];
        for (int i = 0; i < 26; i++) {
            stacks[i] = new Stack<>();
        }

        for (int idx = 0; idx < str.length(); ++idx) {
            char curr = str.charAt(idx);
            char mirror = revMap.get(curr);

            if (!stacks[mirror - 'a'].isEmpty()) {
                int prevIdx = stacks[mirror - 'a'].pop();
                total += idx - prevIdx;
            } else {
                stacks[curr - 'a'].push(idx);
            }
        }

        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3412_FindMirrorScoreOfAString_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3412_find_mirror_score_of_a_string/java/Solution3412_FindMirrorScoreOfAString_Approach1Test.java)
- [`Solution3412_FindMirrorScoreOfAString_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3412_find_mirror_score_of_a_string/java/Solution3412_FindMirrorScoreOfAString_Approach2Test.java)
- [`Solution3412_FindMirrorScoreOfAString_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3412_find_mirror_score_of_a_string/java/Solution3412_FindMirrorScoreOfAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
