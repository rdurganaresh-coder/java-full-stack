<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1535 — Find the Winner of an Array Game

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1535** | 🟡 Medium | Array, Simulation | [`Solution1535_FindTheWinnerOfAnArrayGame_Approach1.java`](./Solution1535_FindTheWinnerOfAnArrayGame_Approach1.java) · [`Solution1535_FindTheWinnerOfAnArrayGame_Approach2.java`](./Solution1535_FindTheWinnerOfAnArrayGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-winner-of-an-array-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr` of **distinct** integers and an integer `k`.

A game will be played between the first two elements of the array (i.e. `arr[0]` and `arr[1]`). In each round of the game, we compare `arr[0]` with `arr[1]`, the larger integer wins and remains at position `0`, and the smaller integer moves to the end of the array. The game ends when an integer wins `k` consecutive rounds.

Return _the integer which will win the game_.

It is **guaranteed** that there will be a winner of the game.

**Example 1:**
    
    
    **Input:** arr = [2,1,3,5,4,6,7], k = 2
    **Output:** 5
    **Explanation:** Let's see the rounds of the game:
    Round |       arr       | winner | win_count
      1   | [2,1,3,5,4,6,7] | 2      | 1
      2   | [2,3,5,4,6,7,1] | 3      | 1
      3   | [3,5,4,6,7,1,2] | 5      | 1
      4   | [5,4,6,7,1,2,3] | 5      | 2
    So we can see that 4 rounds will be played and 5 is the winner because it wins 2 consecutive games.
    

**Example 2:**
    
    
    **Input:** arr = [3,2,1], k = 10
    **Output:** 3
    **Explanation:** 3 will win the first 10 rounds consecutively.
    

**Constraints:**

  * `2 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^6`
  * `arr` contains **distinct** integers.
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1535_FindTheWinnerOfAnArrayGame_Approach1.java`](./Solution1535_FindTheWinnerOfAnArrayGame_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

When first approaching this problem, we might think about simulating the entire process: comparing numbers, moving the smaller one to the end, and keeping track of the number of consecutive wins. However, a closer inspection reveals a couple of key insights. Firstly, if the game needs only one win (i.e., $ k = 1 $), the winner of the first round is the answer. Secondly, if $ k $ is large enough (i.e., $ k $ is equal to or larger than the length of the array), the maximum element in the array is bound to win eventually. These initial observations allow us to build a strategy that handles these edge cases separately, providing an efficient approach for the main logic.

**Live Coding & More**

**Approach**

1. **Edge Cases**: Check if $ k $ is 1 or if $ k $ is equal to or larger than the length of the array. These cases allow for immediate conclusions.
2. **Initialization**: Initialize the current winner as the first element and set the consecutive wins count to zero.
3. **Iteration**: Iterate through the array starting from the second element. For each element:
   - If the current winner is greater, increment the consecutive win count.
   - If the current element is greater, it becomes the new winner and the consecutive win count resets to 1.
   - If at any point the consecutive win count reaches $ k $, the current winner is the answer.
4. **Final Winner**: If the loop completes without finding an answer, the current winner after the loop is the answer.

This approach ensures that we only iterate through the list once, making the solution efficient.

**Complexity**

- **Time complexity**: $ O(n) $
  The solution iterates through the array once. In the worst-case scenario, we examine all elements in the array. Hence, the time complexity is linear with respect to the size of the array.

- **Space complexity**: $ O(1) $
  The solution uses a constant amount of extra space: a few variables to keep track of the current winner and the consecutive win count. Regardless of the size of the input, the space used remains constant.

**Performance**

| Language   | Execution Time (ms) | Memory Usage (MB) |
|------------|---------------------|-------------------|
| Java       | 3                   | 55.8              |
| Rust       | 11                  | 3.4               |
| JavaScript | 70                  | 51.6              |
| C++        | 81                  | 63.5              |
| Go         | 87                  | 8.2               |
| C#         | 156                 | 53.8              |
| PHP        | 186                 | 31.5              |
| Python3    | 500                 | 29.6               |

**Conclusion**

Understanding the rules of the game and the implications of the value of $ k $ were crucial in devising this efficient solution. By handling edge cases separately, we were able to focus on the main logic without unnecessary complications. This problem demonstrates the importance of thoroughly analyzing the problem statement to identify key insights that can simplify the solution.

_Explanation source: [original post](https://leetcode.com/problems/find-the-winner-of-an-array-game/solutions/4250031/)_

```java
import java.util.*;

public class Solution1535_FindTheWinnerOfAnArrayGame_Approach1 {
    public int getWinner(int[] arr, int k) {
        int maxElement = arr[0];
        Queue<Integer> queue = new LinkedList();
        for (int i = 1; i < arr.length; i++) {
            maxElement = Math.max(maxElement, arr[i]);
            queue.offer(arr[i]);
        }
        
        int curr = arr[0];
        int winstreak = 0;
        
        while (!queue.isEmpty()) {
            int opponent = queue.poll();
            
            if (curr > opponent) {
                queue.offer(opponent);
                winstreak++;
            } else {
                queue.offer(curr);
                curr = opponent;
                winstreak = 1;
            }
            
            if (winstreak == k || curr == maxElement) {
                return curr;
            }
        }
        
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1535_FindTheWinnerOfAnArrayGame_Approach2.java`](./Solution1535_FindTheWinnerOfAnArrayGame_Approach2.java)

```java
import java.util.*;

public class Solution1535_FindTheWinnerOfAnArrayGame_Approach2 {
    public int getWinner(int[] arr, int k) {
        int maxElement = arr[0];
        for (int i = 1; i < arr.length; i++) {
            maxElement = Math.max(maxElement, arr[i]);
        }
        
        int curr = arr[0];
        int winstreak = 0;
        
        for (int i = 1; i < arr.length; i++) {
            int opponent = arr[i];
            
            if (curr > opponent) {
                winstreak++;
            } else {
                curr = opponent;
                winstreak = 1;
            }
            
            if (winstreak == k || curr == maxElement) {
                return curr;
            }
        }
        
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1535_FindTheWinnerOfAnArrayGame_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1535_find_the_winner_of_an_array_game/java/Solution1535_FindTheWinnerOfAnArrayGame_Approach1Test.java)
- [`Solution1535_FindTheWinnerOfAnArrayGame_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1535_find_the_winner_of_an_array_game/java/Solution1535_FindTheWinnerOfAnArrayGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
