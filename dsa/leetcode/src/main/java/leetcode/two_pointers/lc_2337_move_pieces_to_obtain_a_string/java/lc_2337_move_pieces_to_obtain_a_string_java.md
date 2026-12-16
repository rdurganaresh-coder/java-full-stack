<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2337 — Move Pieces to Obtain a String

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2337** | 🟡 Medium | Two Pointers, String | [`Solution2337_MovePiecesToObtainAString_Approach1.java`](./Solution2337_MovePiecesToObtainAString_Approach1.java) · [`Solution2337_MovePiecesToObtainAString_Approach2.java`](./Solution2337_MovePiecesToObtainAString_Approach2.java) · [`Solution2337_MovePiecesToObtainAString_Approach3.java`](./Solution2337_MovePiecesToObtainAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/move-pieces-to-obtain-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `start` and `target`, both of length `n`. Each string consists **only** of the characters `'L'`, `'R'`, and `'_'` where:

  * The characters `'L'` and `'R'` represent pieces, where a piece `'L'` can move to the **left** only if there is a **blank** space directly to its left, and a piece `'R'` can move to the **right** only if there is a **blank** space directly to its right.
  * The character `'_'` represents a blank space that can be occupied by **any** of the `'L'` or `'R'` pieces.



Return `true` _if it is possible to obtain the string_ `target` _by moving the pieces of the string_`start` _**any** number of times_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** start = "_L__R__R_", target = "L______RR"
    **Output:** true
    **Explanation:** We can obtain the string target from start by doing the following moves:
    - Move the first piece one step to the left, start becomes equal to "**L** ___R__R_".
    - Move the last piece one step to the right, start becomes equal to "L___R___**R** ".
    - Move the second piece three steps to the right, start becomes equal to "L______**R** R".
    Since it is possible to get the string target from start, we return true.
    

**Example 2:**
    
    
    **Input:** start = "R_L_", target = "__LR"
    **Output:** false
    **Explanation:** The 'R' piece in the string start can move one step to the right to obtain "_**R** L_".
    After that, no pieces can move anymore, so it is impossible to obtain the string target from start.
    

**Example 3:**
    
    
    **Input:** start = "_R", target = "R_"
    **Output:** false
    **Explanation:** The piece in the string start can move only to the right, so it is impossible to obtain the string target from start.

**Constraints:**

  * `n == start.length == target.length`
  * `1 <= n <= 10^5`
  * `start` and `target` consist of the characters `'L'`, `'R'`, and `'_'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2337_MovePiecesToObtainAString_Approach1.java`](./Solution2337_MovePiecesToObtainAString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I am ignoring all the empty _ charcater,

As soon as i encounter any character other then _ ,
Then the characters must be same,

if It is \'L\'
 then this condition must hold j>= i , if in target string it found at index i and , in st string it found at J
 because we can move \'L\' charcater to left , means left in st string ,
otherwise i should return fase;

same with \'R\'
then this condition must hold j<= i , if in target string it found at index i and , in st string it found at J
because we can move \'R\' charcater to right ,means  right in st string ,
otherwise i should return false;

**Time complexityO(N)**
because every time either i increase I , or J , or both

**Space complexityO(1)**

_Explanation source: [original post](https://leetcode.com/problems/move-pieces-to-obtain-a-string/solutions/2261229/)_

```java
import java.util.*;

public class Solution2337_MovePiecesToObtainAString_Approach1 {

    public boolean canChange(String start, String target) {
        // To keep track of visited states to avoid cycles
        Set<String> visitedStates = new HashSet<>();
        // Queue for current state
        Queue<String> stateQueue = new LinkedList<>();
        // Start with the initial state
        stateQueue.add(start);

        while (!stateQueue.isEmpty()) {
            String currentState = stateQueue.poll();

            // If we reach the target state, return true
            if (currentState.equals(target)) return true;

            for (
                int position = 1;
                position < currentState.length();
                position++
            ) {
                // Try moving 'L' to the left
                if (
                    currentState.charAt(position) == 'L' &&
                    currentState.charAt(position - 1) == '_'
                ) {
                    char[] stateArray = currentState.toCharArray();
                    swap(stateArray, position, position - 1);
                    String newState = new String(stateArray);
                    if (!visitedStates.contains(newState)) {
                        // Add the new state to the queue
                        stateQueue.add(newState);
                        // Mark the new state as visited
                        visitedStates.add(newState);
                    }
                    // Restore the state
                    swap(stateArray, position, position - 1);
                }
                // Try moving 'R' to the right
                if (
                    currentState.charAt(position - 1) == 'R' &&
                    currentState.charAt(position) == '_'
                ) {
                    char[] stateArray = currentState.toCharArray();
                    swap(stateArray, position, position - 1);
                    String newState = new String(stateArray);
                    if (!visitedStates.contains(newState)) {
                        // Add the new state to the queue
                        stateQueue.add(newState);
                        // Mark the new state as visited
                        visitedStates.add(newState);
                    }
                    // Restore the state
                    swap(stateArray, position, position - 1);
                }
            }
        }

        // If no valid transformation sequence is found, return false
        return false;
    }

    private void swap(char[] array, int i, int j) {
        char temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2337_MovePiecesToObtainAString_Approach2.java`](./Solution2337_MovePiecesToObtainAString_Approach2.java)

```java
import java.util.*;

public class Solution2337_MovePiecesToObtainAString_Approach2 {

    public boolean canChange(String start, String target) {
        // Queue to store characters and indices from both strings
        Queue<Pair<Character, Integer>> startQueue =
            new LinkedList<>(), targetQueue = new LinkedList<>();

        // Record non-underscore characters and their indices
        for (int i = 0; i < start.length(); i++) {
            if (start.charAt(i) != '_') {
                startQueue.add(new Pair<>(start.charAt(i), i));
            }
            if (target.charAt(i) != '_') {
                targetQueue.add(new Pair<>(target.charAt(i), i));
            }
        }

        // If number of pieces don't match, return false
        if (startQueue.size() != targetQueue.size()) return false;

        // Compare each piece's type and position
        while (!startQueue.isEmpty()) {
            Pair<Character, Integer> startPair = startQueue.poll();
            Pair<Character, Integer> targetPair = targetQueue.poll();

            char startChar = startPair.getKey();
            int startIndex = startPair.getValue();
            char targetChar = targetPair.getKey();
            int targetIndex = targetPair.getValue();

            // Check character match and movement rules
            if (
                startChar != targetChar ||
                (startChar == 'L' && startIndex < targetIndex) ||
                (startChar == 'R' && startIndex > targetIndex)
            ) {
                return false;
            }
        }

        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2337_MovePiecesToObtainAString_Approach3.java`](./Solution2337_MovePiecesToObtainAString_Approach3.java)

```java
import java.util.*;

public class Solution2337_MovePiecesToObtainAString_Approach3 {

    public boolean canChange(String start, String target) {
        int startLength = start.length();
        // Pointers for start string and target string
        int startIndex = 0, targetIndex = 0;

        while (startIndex < startLength || targetIndex < startLength) {
            // Skip underscores in start
            while (
                startIndex < startLength && start.charAt(startIndex) == '_'
            ) {
                startIndex++;
            }
            // Skip underscores in target
            while (
                targetIndex < startLength && target.charAt(targetIndex) == '_'
            ) {
                targetIndex++;
            }
            // If one string is exhausted, both should be exhausted
            if (startIndex == startLength || targetIndex == startLength) {
                return startIndex == startLength && targetIndex == startLength;
            }

            // Check if the pieces match and follow movement rules
            if (
                start.charAt(startIndex) != target.charAt(targetIndex) ||
                (start.charAt(startIndex) == 'L' && startIndex < targetIndex) ||
                (start.charAt(startIndex) == 'R' && startIndex > targetIndex)
            ) return false;

            startIndex++;
            targetIndex++;
        }

        // If all conditions are satisfied, return true
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2337_MovePiecesToObtainAString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2337_move_pieces_to_obtain_a_string/java/Solution2337_MovePiecesToObtainAString_Approach1Test.java)
- [`Solution2337_MovePiecesToObtainAString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2337_move_pieces_to_obtain_a_string/java/Solution2337_MovePiecesToObtainAString_Approach2Test.java)
- [`Solution2337_MovePiecesToObtainAString_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2337_move_pieces_to_obtain_a_string/java/Solution2337_MovePiecesToObtainAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
