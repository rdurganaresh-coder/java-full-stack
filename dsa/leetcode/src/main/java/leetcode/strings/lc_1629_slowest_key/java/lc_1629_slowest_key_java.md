<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1629 — Slowest Key

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1629** | 🟢 Easy | Array, String | [`Solution1629_SlowestKey_Approach1.java`](./Solution1629_SlowestKey_Approach1.java) · [`Solution1629_SlowestKey_Approach2.java`](./Solution1629_SlowestKey_Approach2.java) · [`Solution1629_SlowestKey_Approach3.java`](./Solution1629_SlowestKey_Approach3.java) | [Open Problem](https://leetcode.com/problems/slowest-key/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A newly designed keypad was tested, where a tester pressed a sequence of `n` keys, one at a time.

You are given a string `keysPressed` of length `n`, where `keysPressed[i]` was the `i^th` key pressed in the testing sequence, and a sorted list `releaseTimes`, where `releaseTimes[i]` was the time the `i^th` key was released. Both arrays are **0-indexed**. The `0^th` key was pressed at the time `0`, and every subsequent key was pressed at the **exact** time the previous key was released.

The tester wants to know the key of the keypress that had the **longest duration**. The `i^th`^ keypress had a **duration** of `releaseTimes[i] - releaseTimes[i - 1]`, and the `0^th` keypress had a duration of `releaseTimes[0]`.

Note that the same key could have been pressed multiple times during the test, and these multiple presses of the same key **may not** have had the same **duration**.

_Return the key of the keypress that had the**longest duration**. If there are multiple such keypresses, return the lexicographically largest key of the keypresses._

**Example 1:**
    
    
    **Input:** releaseTimes = [9,29,49,50], keysPressed = "cbcd"
    **Output:** "c"
    **Explanation:** The keypresses were as follows:
    Keypress for 'c' had a duration of 9 (pressed at time 0 and released at time 9).
    Keypress for 'b' had a duration of 29 - 9 = 20 (pressed at time 9 right after the release of the previous character and released at time 29).
    Keypress for 'c' had a duration of 49 - 29 = 20 (pressed at time 29 right after the release of the previous character and released at time 49).
    Keypress for 'd' had a duration of 50 - 49 = 1 (pressed at time 49 right after the release of the previous character and released at time 50).
    The longest of these was the keypress for 'b' and the second keypress for 'c', both with duration 20.
    'c' is lexicographically larger than 'b', so the answer is 'c'.
    

**Example 2:**
    
    
    **Input:** releaseTimes = [12,23,36,46,62], keysPressed = "spuda"
    **Output:** "a"
    **Explanation:** The keypresses were as follows:
    Keypress for 's' had a duration of 12.
    Keypress for 'p' had a duration of 23 - 12 = 11.
    Keypress for 'u' had a duration of 36 - 23 = 13.
    Keypress for 'd' had a duration of 46 - 36 = 10.
    Keypress for 'a' had a duration of 62 - 46 = 16.
    The longest of these was the keypress for 'a' with duration 16.

**Constraints:**

  * `releaseTimes.length == n`
  * `keysPressed.length == n`
  * `2 <= n <= 1000`
  * `1 <= releaseTimes[i] <= 10^9`
  * `releaseTimes[i] < releaseTimes[i+1]`
  * `keysPressed` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1629_SlowestKey_Approach1.java`](./Solution1629_SlowestKey_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

*We are given the sequence of keys pressed and their release times. The "slowest key" is the one that took the longest time to press. If multiple keys have the same maximum duration, we return the one with the largest lexicographical value.*
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize the result `ans` as the first key and `max` as the duration of the first key press.
2.  Iterate over the rest of the keys:
  - For each key, compute the duration as `releaseTimes[i] - releaseTimes[i - 1]`.
  - If this duration is greater than the current `max`, update both `max` and `ans`.
  - If the duration is equal to `max` but the key is lexicographically larger, update `ans`.
3. Return `ans` after the loop.

**Complexity**

- Time complexity:$$O(n)$$
-  We traverse the `releaseTimes` and `keysPressed` arrays once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
- We use a constant amount of extra space to store `max` and `ans`.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/slowest-key/solutions/6840463/)_

```java
import java.util.*;

public class Solution1629_SlowestKey_Approach1 {

    public char slowestKey(int[] releaseTimes, String keysPressed) {
        HashMap<Character, Integer> durationMap = new HashMap<>();
        durationMap.put(keysPressed.charAt(0), releaseTimes[0]);
        // find and store the keypress duration for each key in the durationMap
        for (int i = 1; i < releaseTimes.length; i++) {
            int currentDuration = releaseTimes[i] - releaseTimes[i - 1];
            char currentKey = keysPressed.charAt(i);
            durationMap.put(currentKey,
                Math.max(durationMap.getOrDefault(currentKey, 0), currentDuration));
        }
        char slowestKey = ' ';
        int longestPressDuration = 0;
        // iterate over the map to find the slowest key
        for (Map.Entry mapElement : durationMap.entrySet()) {
            int duration = (int) mapElement.getValue();
            char key = (char) mapElement.getKey();
            if (duration > longestPressDuration) {
                longestPressDuration = duration;
                slowestKey = key;
            } else if (duration == longestPressDuration && key > slowestKey) {
                slowestKey = key;
            }
        }
        return slowestKey;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1629_SlowestKey_Approach2.java`](./Solution1629_SlowestKey_Approach2.java)

```java
import java.util.*;

public class Solution1629_SlowestKey_Approach2 {

    public char slowestKey(int[] releaseTimes, String keysPressed) {
        int[] durationArray = new int[26];
        durationArray[keysPressed.charAt(0) - 'a'] = releaseTimes[0];

        // find and store the key pressed duration for each key
        for (int i = 1; i < releaseTimes.length; i++) {
            int currentDuration = releaseTimes[i] - releaseTimes[i - 1];
            char currentKey = keysPressed.charAt(i);
            durationArray[currentKey - 'a'] = Math.max(durationArray[currentKey - 'a'], currentDuration);
        }
        // initialize slowest key as 'z'
        int slowestKeyIndex = 25;
        // iterate from 'y' to 'a' to find slowest key
        for (int currentKey = 24; currentKey >= 0; currentKey--) {
            if (durationArray[currentKey] > durationArray[slowestKeyIndex]) {
                slowestKeyIndex = currentKey;
            }
        }
        return (char) (slowestKeyIndex + 'a');
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1629_SlowestKey_Approach3.java`](./Solution1629_SlowestKey_Approach3.java)

```java
import java.util.*;

public class Solution1629_SlowestKey_Approach3 {

    public char slowestKey(int[] releaseTimes, String keysPressed) {
        int n = releaseTimes.length;
        int longestPress = releaseTimes[0];
        char slowestKey = keysPressed.charAt(0);
        for (int i = 1; i < n; i++) {
            int currentDuration = releaseTimes[i] - releaseTimes[i - 1];
            // check if we found the key that is slower than slowestKey
            if (currentDuration > longestPress ||
                (currentDuration == longestPress && keysPressed.charAt(i) > slowestKey)) {
                // update the slowest key and longest press duration
                longestPress = currentDuration;
                slowestKey = keysPressed.charAt(i);
            }
        }
        return slowestKey;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1629_SlowestKey_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1629_slowest_key/java/Solution1629_SlowestKey_Approach1Test.java)
- [`Solution1629_SlowestKey_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1629_slowest_key/java/Solution1629_SlowestKey_Approach2Test.java)
- [`Solution1629_SlowestKey_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1629_slowest_key/java/Solution1629_SlowestKey_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
