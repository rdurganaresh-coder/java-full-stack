<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1823 — Find the Winner of the Circular Game

### *Stacks & Queues · Array, Math, Recursion, Queue, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1823** | 🟡 Medium | Array, Math, Recursion, Queue, Simulation | [`Solution1823_FindTheWinnerOfTheCircularGame_Approach1.java`](./Solution1823_FindTheWinnerOfTheCircularGame_Approach1.java) · [`Solution1823_FindTheWinnerOfTheCircularGame_Approach2.java`](./Solution1823_FindTheWinnerOfTheCircularGame_Approach2.java) · [`Solution1823_FindTheWinnerOfTheCircularGame_Approach3.java`](./Solution1823_FindTheWinnerOfTheCircularGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-winner-of-the-circular-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` friends that are playing a game. The friends are sitting in a circle and are numbered from `1` to `n` in **clockwise order**. More formally, moving clockwise from the `i^th` friend brings you to the `(i+1)^th` friend for `1 <= i < n`, and moving clockwise from the `n^th` friend brings you to the `1^st` friend.

The rules of the game are as follows:

  1. **Start** at the `1^st` friend.
  2. Count the next `k` friends in the clockwise direction **including** the friend you started at. The counting wraps around the circle and may count some friends more than once.
  3. The last friend you counted leaves the circle and loses the game.
  4. If there is still more than one friend in the circle, go back to step `2` **starting** from the friend **immediately clockwise** of the friend who just lost and repeat.
  5. Else, the last friend in the circle wins the game.



Given the number of friends, `n`, and an integer `k`, return _the winner of the game_.

**Example 1:**

![](./images/lc_1823_find_the_winner_of_the_circular_game_img1.png)
    
    
    **Input:** n = 5, k = 2
    **Output:** 3
    **Explanation:** Here are the steps of the game:
    1) Start at friend 1.
    2) Count 2 friends clockwise, which are friends 1 and 2.
    3) Friend 2 leaves the circle. Next start is friend 3.
    4) Count 2 friends clockwise, which are friends 3 and 4.
    5) Friend 4 leaves the circle. Next start is friend 5.
    6) Count 2 friends clockwise, which are friends 5 and 1.
    7) Friend 1 leaves the circle. Next start is friend 3.
    8) Count 2 friends clockwise, which are friends 3 and 5.
    9) Friend 5 leaves the circle. Only friend 3 is left, so they are the winner.

**Example 2:**
    
    
    **Input:** n = 6, k = 5
    **Output:** 1
    **Explanation:** The friends leave in this order: 5, 4, 6, 2, 3. The winner is friend 1.
    

**Constraints:**

  * `1 <= k <= n <= 500`



**Follow up:**

Could you solve this problem in linear time with constant space?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1823_FindTheWinnerOfTheCircularGame_Approach1.java`](./Solution1823_FindTheWinnerOfTheCircularGame_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                It\u2019s a toxic desire to try to be perfect. I realized later in life that the challenge is not to be perfect. It\u2019s to be whole.
            </b>
        </p>
        <p>
            --- Jane Fonda ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given intger `n` - number of people standing in circle numbered from 1 to `n` (so 1-indexed). Initially game started on player with number 1: we count from this friend `k` and k-th player from this loses and leaves the game (after leaving game continues on player right after one we removed). You want to find index of player that will win.

**\uD83D\uDCE5\u2935\uFE0F Input**

- Integer `n` - number of friends in circle
- Integer `k` - how many you count from i-th friend to eliminate next player

**\uD83D\uDCE4\u2934\uFE0F Output**

Index (1-indexed) of the player who will win the game

---

**1\uFE0F\u20E3\uD83C\uDFC6 Approach 1: Simulation**

**\uD83E\uDD14 Intuition**

Pretty normal and understandable approach which first comes to anyone\'s mind
- We can simulate the circle with array: when we reached the last element in the array we\'ll go to the first element in the array
- Since we want to find original index as elements we would use 1-indexed indeces from original circle
- You can find the index (relative in the array) of next player to lose as `(cur_ind + k - 1) % n` where `n` is the current size of array

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize a list `circle` with integers from 1 to `n` representing initiall indeces.
- Set the initial index `cur_ind` to 0.
- Begin a while loop that continues until the length of `circle` is 1 (we\'ve found a winner):
    - Calculate the index `next_to_remove` of the next person to be removed.
    - Remove the element at `next_to_remove` from `circle`.
    - Update `cur_ind` to `next_to_remove`.
- Return the last remaining element in `circle` (winner original index).

**\uD83D\uDCD5 Complexity Analysis**

- \u23F0 Time complexity: O(n^2), since you remove `n - 1` friends from circle with `pop` operation (which is O(n)).
- \uD83E\uDDFA Space complexity: O(n), since we use additional array of size `n` - `circle`

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83E\uDD18 Approach 2: Recursion With Subproblems**

**\uD83E\uDD14 Intuition**

This approach in much harder to understand but if you do the most oprimized solution (next) will be easy for you
- If you have circle `[1, 2, 3, 4]` and start index now 0 (0-indexed). Let\'s say `k = 2`. Then, as said earlier index (0-indexed) of element we want to remove will be `(0 + 2 - 1) % 4 = 1`.
- After removing we will have `[1, 3, 4]` and start index is 1 (0-indexed). But this is circle, so we can rearange this as `[3, 4, 1]` and now say that our start index is one more time 0. Can you see how indeces was changed? Every index `ind` (from the `[1, 2, 3, 4]`) was changed to `ind - k` in this new array. Next state will be `[1, 3]`
- After removing `3` we will have `[1]` which is our answer we want to return after returning index to normal.
- This example lead us to observation that we can divide problem on small subproblems (in fact, bottom-up DP) - if we know relative index of the winner let\'s say `winner(n, k)` then we can find `winner(n + 1, k)` as `(winner(n, k) + k) % (n + 1)`. So if we have `winner(1, 2) = 0` then `winner(2, 2) = (0 + 2) % 2 = 0` -> `winner(3, 2) = (0 + 2) % 3 = 2` and `winner(4, 2) = (2 + 2) % 4 = 0` which was answer we\'ve found above (they\'re the same since 0 is 0-indexed and above we have 1 1-indexed).
- Some more explanations for you competely understand why this works:
    - As was shown every time we remove some friend we reduce our subproblem to (n - 1, k).
    - But as we move to smaller subproblem we also change every index on -k (and so result index too), so we want to add this `k` after we calculated smaller subproblem so as we haven\'t changed indexes at all.
    - We find modulo `n` because we don\'t want to exceed the size of the array (as shown above `winner(n - 1, k) + k` can be bigger or equal to `n`)

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Inside the method `findTheWinner`, define a recursive function `recursion` that will compute the winner.
- Base case: If `n` (the number of people) is `1`, return `0`.
- Recursive case: Use the formula `(recursion(n - 1, k) + k) % n` to find the winner of the subproblem with `n-1` people.
- Return the result of `recursion(n, k)` adjusted by `+1` to convert from `0`-based indexing to `1`-based indexing, which matches the problem\'s requirements.

**\uD83D\uDCD8 Complexity Analysis**

- \u23F0 Time complexity: O(n), since there\'s `n` function calls (recursion)
- \uD83E\uDDFA Space complexity: O(n), since there\'s `n` function calls (recursion)

**\uD83D\uDCBB Code**

**3\uFE0F\u20E3\uD83C\uDFC6 Approach 3: Bottom-up DP with constant space**

**\uD83E\uDD14 Intuition**

Intuition for this approach is the same, but now we will iteratively calculate our answers in range `[2, n]` (There\'s no sense to consider `num_people = 1` since this returns just 0 (base case))

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize the result variable `res` to `0`.
- Iterate through number of players from `2` to `n`. (as in recursion we\'re starting from bottom)
- Update the result using the formula `(res + k) % player_num`.
- Return the final result **incremented by `1`** to get the winner\'s position (1-indexed).

**\uD83D\uDCDA Complexity Analysis**

- \u23F0 Time complexity: O(n), since we iterate through nums `[2, n]`
- \uD83E\uDDFA Space complexity: O(1), since no extra space is used

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/find-the-winner-of-the-circular-game/solutions/5438775/)_

```java
import java.util.*;

public class Solution1823_FindTheWinnerOfTheCircularGame_Approach1 {

    public int findTheWinner(int n, int k) {
        // Initialize list of N friends, labeled from 1-N
        List<Integer> circle = new LinkedList<Integer>();
        for (int i = 1; i <= n; i++) {
            circle.add(i);
        }

        // Maintain the index of the friend to start the count on
        int startIndex = 0;

        // Perform eliminations while there is more than 1 friend left
        while (circle.size() > 1) {
            // Calculate the index of the friend to be removed
            int removalIndex = (startIndex + k - 1) % circle.size();

            // Erase the friend at removalIndex
            circle.remove(removalIndex);

            // Update startIndex for the next round
            startIndex = removalIndex;
        }

        return circle.getFirst();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1823_FindTheWinnerOfTheCircularGame_Approach2.java`](./Solution1823_FindTheWinnerOfTheCircularGame_Approach2.java)

```java
import java.util.*;

public class Solution1823_FindTheWinnerOfTheCircularGame_Approach2 {

    public int findTheWinner(int n, int k) {
        // Initialize queue with n friends
        Queue<Integer> circle = new LinkedList<Integer>();
        for (int i = 1; i <= n; i++) {
            circle.add(i);
        }

        // Perform eliminations while more than 1 player remains
        while (circle.size() > 1) {
            // Process the first k-1 friends without eliminating them
            for (int i = 0; i < k - 1; i++) {
                circle.add(circle.remove());
            }
            // Eliminate the k-th friend
            circle.remove();
        }

        return circle.peek();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1823_FindTheWinnerOfTheCircularGame_Approach3.java`](./Solution1823_FindTheWinnerOfTheCircularGame_Approach3.java)

```java
import java.util.*;

public class Solution1823_FindTheWinnerOfTheCircularGame_Approach3 {

    public int findTheWinner(int n, int k) {
        return winnerHelper(n, k) + 1;
    }

    private int winnerHelper(int n, int k) {
        if (n == 1) {
            return 0;
        }
        return (winnerHelper(n - 1, k) + k) % n;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1823_FindTheWinnerOfTheCircularGame_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1823_find_the_winner_of_the_circular_game/java/Solution1823_FindTheWinnerOfTheCircularGame_Approach1Test.java)
- [`Solution1823_FindTheWinnerOfTheCircularGame_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1823_find_the_winner_of_the_circular_game/java/Solution1823_FindTheWinnerOfTheCircularGame_Approach2Test.java)
- [`Solution1823_FindTheWinnerOfTheCircularGame_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1823_find_the_winner_of_the_circular_game/java/Solution1823_FindTheWinnerOfTheCircularGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
