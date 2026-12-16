<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1405 — Longest Happy String

### *Heaps & Priority Queues · String, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1405** | 🟡 Medium | String, Greedy, Heap (Priority Queue) | [`Solution1405_LongestHappyString_Approach1.java`](./Solution1405_LongestHappyString_Approach1.java) · [`Solution1405_LongestHappyString_Approach2.java`](./Solution1405_LongestHappyString_Approach2.java) · [`Solution1405_LongestHappyString_Approach3.java`](./Solution1405_LongestHappyString_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-happy-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string `s` is called **happy** if it satisfies the following conditions:

  * `s` only contains the letters `'a'`, `'b'`, and `'c'`.
  * `s` does not contain any of `"aaa"`, `"bbb"`, or `"ccc"` as a substring.
  * `s` contains **at most** `a` occurrences of the letter `'a'`.
  * `s` contains **at most** `b` occurrences of the letter `'b'`.
  * `s` contains **at most** `c` occurrences of the letter `'c'`.



Given three integers `a`, `b`, and `c`, return _the**longest possible happy** string_. If there are multiple longest happy strings, return _any of them_. If there is no such string, return _the empty string_`""`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** a = 1, b = 1, c = 7
    **Output:** "ccaccbcc"
    **Explanation:** "ccbccacc" would also be a correct answer.
    

**Example 2:**
    
    
    **Input:** a = 7, b = 1, c = 0
    **Output:** "aabaa"
    **Explanation:** It is the only correct answer in this case.
    

**Constraints:**

  * `0 <= a, b, c <= 100`
  * `a + b + c > 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1405_LongestHappyString_Approach1.java`](./Solution1405_LongestHappyString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDF1F Access Daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

The problem asks to construct the longest possible string using the letters `\'a\'`, `\'b\'`, and `\'c\'` such that:
1. No three consecutive characters are the same.
2. The counts of `\'a\'`, `\'b\'`, and `\'c\'` do not exceed the given values `a`, `b`, and `c` respectively.

The intuition here is that we should always aim to use the character with the highest count, while ensuring that it does not violate the "no three consecutive characters" rule. A greedy approach works well here because we can construct the string step by step by selecting the most available character, and if adding that character leads to three consecutive letters, we switch to the next most available character.

---

**Approach**

1. **Greedy Strategy**: Always try to use the character with the highest remaining count. If that character has been used twice consecutively, switch to the next most frequent character.
2. **Priority Queue**: Use a max-heap (or priority queue) to keep track of the character counts. This ensures that at every step, we can easily pick the character with the highest remaining count.
3. **Condition Handling**: If the character with the highest count has been used twice in a row, we temporarily switch to the second-highest character to avoid three consecutive characters.
4. **Stop When No Characters Left**: The process stops when no more characters can be added without violating the conditions.

---

**Complexity**

- **Time complexity**:
  $$O(n)$$ where \\(n = a + b + c\\) since each character is processed at most once and we make at most 3 log operations per step (for the heap).

- **Space complexity**:
  $$O(1)$$ for the priority queue, as we store a maximum of three characters. The result string takes \\(O(n)\\), but that is required for the output, so the effective auxiliary space is constant.

---

**Step-by-Step Detailed Explanation**

1. **Priority Queue Setup**: In each solution, we use a priority queue (or similar structure) to maintain the counts of `\'a\'`, `\'b\'`, and `\'c\'`. This allows us to efficiently pick the character with the highest remaining count.

2. **Main Loop**: The loop continues as long as there are valid characters to add to the result string. In each iteration, we pick the character with the highest count. If it forms three consecutive characters, we switch to the second-highest count character.

3. **Character Addition**: We append the selected character to the result string. If it doesn\'t violate the "no three consecutive" rule, we reduce its count and push it back to the queue for future consideration.

4. **Stopping Condition**: The process stops when no more valid characters can be added without breaking the rule. The result string is then returned as the final output.

---

_Explanation source: [original post](https://leetcode.com/problems/longest-happy-string/solutions/5918628/)_

```java
import java.util.*;

public class Solution1405_LongestHappyString_Approach1 {

    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((x, y) ->
            (y.count - x.count)
        );
        // Add the counts of a, b and c in priority queue.
        if (a > 0) {
            pq.add(new Pair(a, 'a'));
        }

        if (b > 0) {
            pq.add(new Pair(b, 'b'));
        }

        if (c > 0) {
            pq.add(new Pair(c, 'c'));
        }

        StringBuilder ans = new StringBuilder();
        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            int count = p.count;
            char character = p.character;
            // If three consecutive characters exists, pick the second most
            // frequent character.
            if (
                ans.length() >= 2 &&
                ans.charAt(ans.length() - 1) == p.character &&
                ans.charAt(ans.length() - 2) == p.character
            ) {
                if (pq.isEmpty()) break;

                Pair temp = pq.poll();
                ans.append(temp.character);
                if (temp.count - 1 > 0) {
                    pq.add(new Pair(temp.count - 1, temp.character));
                }
            } else {
                count--;
                ans.append(character);
            }

            // If count is greater than zero, add it to priority queue.
            if (count > 0) {
                pq.add(new Pair(count, character));
            }
        }
        return ans.toString();
    }

    class Pair {

        int count;
        char character;

        Pair(int count, char character) {
            this.count = count;
            this.character = character;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1405_LongestHappyString_Approach2.java`](./Solution1405_LongestHappyString_Approach2.java)

```java
import java.util.*;

public class Solution1405_LongestHappyString_Approach2 {

    public String longestDiverseString(int a, int b, int c) {
        int curra = 0, currb = 0, currc = 0;
        // Maximum total iterations possible is given by the sum of a, b and c.
        int totalIterations = a + b + c;
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < totalIterations; i++) {
            if (
                (a >= b && a >= c && curra != 2) ||
                (a > 0 && (currb == 2 || currc == 2))
            ) {
                // If 'a' is maximum and it's streak is less than 2, or if streak of 'b' or 'c' is 2, then 'a' will be the next character.
                ans.append('a');
                a--;
                curra++;
                currb = 0;
                currc = 0;
            } else if (
                (b >= a && b >= c && currb != 2) ||
                (b > 0 && (currc == 2 || curra == 2))
            ) {
                // If 'b' is maximum and it's streak is less than 2, or if streak of 'a' or 'c' is 2, then 'b' will be the next character.
                ans.append('b');
                b--;
                currb++;
                curra = 0;
                currc = 0;
            } else if (
                (c >= a && c >= b && currc != 2) ||
                (c > 0 && (curra == 2 || currb == 2))
            ) {
                // If 'c' is maximum and it's streak is less than 2, or if streak of 'a' or 'b' is 2, then 'c' will be the next character.
                ans.append('c');
                c--;
                currc++;
                curra = 0;
                currb = 0;
            }
        }
        return ans.toString();
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1405_LongestHappyString_Approach3.java`](./Solution1405_LongestHappyString_Approach3.java)

```java
import java.util.*;

public class Solution1405_LongestHappyString_Approach3 {
    public String longestDiverseString(int a, int b, int c) {
        String res = "";
        PriorityQueue<Pair<Integer, Character>> maxHeap = new PriorityQueue<>(
                (i1, i2) -> i2.getKey() - i1.getKey());
        if (a > 0) {
            maxHeap.add(new Pair<>(a, 'a'));
        }
        if (b > 0) {
            maxHeap.add(new Pair<>(b, 'b'));
        }
        if (c > 0) {
            maxHeap.add(new Pair<>(c, 'c'));
        }

        while (!maxHeap.isEmpty()) {
            Pair<Integer, Character> item = maxHeap.poll();
            Integer count = item.getKey();
            Character ch = item.getValue();
            if (res.length() > 1
                    && ch.equals(res.charAt(res.length() - 1))
                    && ch.equals(res.charAt(res.length() - 2))) {
                if (maxHeap.isEmpty()) {
                    break;
                }
                Pair<Integer, Character> item2 = maxHeap.poll();
                Integer count2 = item2.getKey();
                Character ch2 = item2.getValue();
                res += ch2;
                count2 -= 1;
                if (count2 > 0) {
                    maxHeap.add(new Pair<>(count2, ch2));
                }
            } else {
                res += ch;
                count -= 1;
            }
            if (count > 0) {
                maxHeap.add(new Pair<>(count, ch));
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1405_LongestHappyString_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1405_longest_happy_string/java/Solution1405_LongestHappyString_Approach1Test.java)
- [`Solution1405_LongestHappyString_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1405_longest_happy_string/java/Solution1405_LongestHappyString_Approach2Test.java)
- [`Solution1405_LongestHappyString_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1405_longest_happy_string/java/Solution1405_LongestHappyString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
