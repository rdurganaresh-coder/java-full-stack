<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #752 — Open the Lock

### *Strings · Array, Hash Table, String, Breadth-First Search, Bidirectional Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#752** | 🟡 Medium | Array, Hash Table, String, Breadth-First Search, Bidirectional Search | [`Solution0752_OpenTheLock_Approach1.java`](./Solution0752_OpenTheLock_Approach1.java) · [`Solution0752_OpenTheLock_Approach2.java`](./Solution0752_OpenTheLock_Approach2.java) | [Open Problem](https://leetcode.com/problems/open-the-lock/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a lock in front of you with 4 circular wheels. Each wheel has 10 slots: `'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'`. The wheels can rotate freely and wrap around: for example we can turn `'9'` to be `'0'`, or `'0'` to be `'9'`. Each move consists of turning one wheel one slot.

The lock initially starts at `'0000'`, a string representing the state of the 4 wheels.

You are given a list of `deadends` dead ends, meaning if the lock displays any of these codes, the wheels of the lock will stop turning and you will be unable to open it.

Given a `target` representing the value of the wheels that will unlock the lock, return the minimum total number of turns required to open the lock, or -1 if it is impossible.

**Example 1:**
    
    
    **Input:** deadends = ["0201","0101","0102","1212","2002"], target = "0202"
    **Output:** 6
    **Explanation:** 
    A sequence of valid moves would be "0000" -> "1000" -> "1100" -> "1200" -> "1201" -> "1202" -> "0202".
    Note that a sequence like "0000" -> "0001" -> "0002" -> "0102" -> "0202" would be invalid,
    because the wheels of the lock become stuck after the display becomes the dead end "0102".
    

**Example 2:**
    
    
    **Input:** deadends = ["8888"], target = "0009"
    **Output:** 1
    **Explanation:** We can turn the last wheel in reverse to move from "0000" -> "0009".
    

**Example 3:**
    
    
    **Input:** deadends = ["8887","8889","8878","8898","8788","8988","7888","9888"], target = "8888"
    **Output:** -1
    **Explanation:** We cannot reach the target without getting stuck.
    

**Constraints:**

  * `1 <= deadends.length <= 500`
  * `deadends[i].length == 4`
  * `target.length == 4`
  * target **will not be** in the list `deadends`.
  * `target` and `deadends[i]` consist of digits only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0752_OpenTheLock_Approach1.java`](./Solution0752_OpenTheLock_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

You have a lock that can be opened by turning the dial left or right. The lock initially starts at the combination "0000". You are given a list of dead-end combinations, which are combinations that cannot be used to open the lock. Your goal is to reach a target combination using the minimum number of turns, where each turn involves changing one digit of the lock by one increment (either +1 or -1).

**\uD83D\uDDD2\uFE0FProblem Details**

- **Input**:
  - `deadends`: A list of strings representing dead-end combinations.
  - `target`: The target combination that you need to reach.

- **Output**:
  - The minimum number of turns required to reach the target combination from "0000", or -1 if it\'s impossible.
**\uD83D\uDEABConstraints**

- Each digit on the lock can move from \'0\' to \'9\'.
- You cannot use the combinations listed in `deadends` to open the lock.
- The lock wraps around, meaning \'0\' can be incremented to \'9\' and vice versa.

**\u2705Approach**

The problem can be solved using a Breadth-First Search (BFS) approach. Below is the step-by-Step breakdown of the approach:

1. **Initialization**:
   - Start with the initial combination "0000".
   - Use a set to keep track of dead-end combinations (`deadends`) for quick lookup.
   - Use a queue (or deque) to perform BFS. Start by adding the initial combination to the queue.

2. **BFS Loop**:
   - Begin a loop while the queue is not empty:
     - Dequeue a combination from the front of the queue.
     - If this combination matches the `target`, return the number of moves taken.
     - If it\'s a dead-end (in `deadends`), skip it.
     - Otherwise, generate all possible next combinations by incrementing or decrementing each digit of the current combination (there are 8 possible next combinations for each state).
     - Add valid, unvisited combinations to the queue (i.e., combinations that are not in `deadends` and have not been visited yet). Mark these combinations as visited to avoid redundant processing.

3. **Edge Cases**:
   - If the `target` is in `deadends`, return -1 immediately since the target cannot be reached.
   - If the `target` is "0000", return 0 as no moves are needed.

**Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF**

Let\'s use the input `deadends = ["8888"], target = "0009"` and go through each Step of the simulation.

**Step 0**

**Step 1**

**Step 2**

**Step 3**

**Step 4**

**Step 5**

**Step 6**

**Step 7**

**Final result**

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

_Explanation source: [original post](https://leetcode.com/problems/open-the-lock/solutions/5057116/)_

```java
import java.util.*;

public class Solution0752_OpenTheLock_Approach1 {
    public int openLock(String[] deadends, String target) {
        // Map the next slot digit for each current slot digit.
        Map<Character, Character> nextSlot = Map.of(
            '0', '1', 
            '1', '2', 
            '2', '3', 
            '3', '4', 
            '4', '5', 
            '5', '6', 
            '6', '7', 
            '7', '8', 
            '8', '9', 
            '9', '0'
        );
        // Map the previous slot digit for each current slot digit.
        Map<Character, Character> prevSlot = Map.of(
            '0', '9', 
            '1', '0', 
            '2', '1', 
            '3', '2', 
            '4', '3', 
            '5', '4', 
            '6', '5', 
            '7', '6', 
            '8', '7', 
            '9', '8'
        );

        // Set to store visited and dead-end combinations.
        Set<String> visitedCombinations = new HashSet<>(Arrays.asList(deadends));
        // Queue to store combinations generated after each turn.
        Queue<String> pendingCombinations = new LinkedList<String>();

        // Count the number of wheel turns made.
        int turns = 0;

        // If the starting combination is also a dead-end, 
        // then we can't move from the starting combination.
        if (visitedCombinations.contains("0000")) {
            return -1;
        }

        // Start with the initial combination '0000'.
        pendingCombinations.add("0000");
        visitedCombinations.add("0000");

        while (!pendingCombinations.isEmpty()) {
            // Explore all the combinations of the current level.
            int currLevelNodesCount = pendingCombinations.size();
            for (int i = 0; i < currLevelNodesCount; i++) {
                // Get the current combination from the front of the queue.
                String currentCombination = pendingCombinations.poll();

                // If the current combination matches the target, 
                // return the number of turns/level.
                if (currentCombination.equals(target)) {
                    return turns;
                }

                // Explore all possible new combinations by turning each wheel in both directions.
                for (int wheel = 0; wheel < 4; wheel += 1) {
                    // Generate the new combination by turning the wheel to the next digit.
                    StringBuilder newCombination = new StringBuilder(currentCombination);
                    newCombination.setCharAt(wheel, nextSlot.get(newCombination.charAt(wheel)));
                    // If the new combination is not a dead-end and was never visited, 
                    // add it to the queue and mark it as visited.
                    if (!visitedCombinations.contains(newCombination.toString())) {
                        pendingCombinations.add(newCombination.toString());
                        visitedCombinations.add(newCombination.toString());
                    }

                    // Generate the new combination by turning the wheel to the previous digit.
                    newCombination = new StringBuilder(currentCombination);
                    newCombination.setCharAt(wheel, prevSlot.get(newCombination.charAt(wheel)));
                    // If the new combination is not a dead-end and is never visited, 
                    // add it to the queue and mark it as visited.
                    if (!visitedCombinations.contains(newCombination.toString())) {
                        pendingCombinations.add(newCombination.toString());
                        visitedCombinations.add(newCombination.toString());
                    }
                }
            }
            // We will visit next-level combinations.
            turns += 1;
        }
        // We never reached the target combination.
        return -1;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0752_OpenTheLock_Approach2.java`](./Solution0752_OpenTheLock_Approach2.java)

```java
import java.util.*;

public class Solution0752_OpenTheLock_Approach2 {
    public int openLock(String[] deadends, String target) {
        Set<String> visited = new HashSet<>();
        for (String deadend : deadends) {
            if (deadend.equals("0000")) {
                return -1;
            }
            visited.add(deadend);
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer("0000");
        visited.add("0000");

        int turns = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String lock = queue.poll();
                if (lock.equals(target)) {
                    return turns;
                }
                List<String> children = generateChildren(lock);
                for (String child : children) {
                    if (!visited.contains(child)) {
                        visited.add(child);
                        queue.offer(child);
                    }
                }
            }
            turns++;
        }
        return -1;
    }

    private List<String> generateChildren(String lock) {
        List<String> children = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            char[] digits = lock.toCharArray();
            digits[i] = (char)(((digits[i] - '0' + 1) % 10) + '0');
            children.add(new String(digits));
            digits[i] = (char)(((digits[i] - '0' - 2 + 10) % 10) + '0');
            children.add(new String(digits));
        }
        return children;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0752_OpenTheLock_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0752_open_the_lock/java/Solution0752_OpenTheLock_Approach1Test.java)
- [`Solution0752_OpenTheLock_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0752_open_the_lock/java/Solution0752_OpenTheLock_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
