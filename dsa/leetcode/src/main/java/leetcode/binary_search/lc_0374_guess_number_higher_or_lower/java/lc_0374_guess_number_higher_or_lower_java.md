<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #374 — Guess Number Higher or Lower

### *Binary Search · Binary Search, Interactive*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#374** | 🟢 Easy | Binary Search, Interactive | [`Solution0374_GuessNumberHigherOrLower_Approach1.java`](./Solution0374_GuessNumberHigherOrLower_Approach1.java) · [`Solution0374_GuessNumberHigherOrLower_Approach2.java`](./Solution0374_GuessNumberHigherOrLower_Approach2.java) · [`Solution0374_GuessNumberHigherOrLower_Approach3.java`](./Solution0374_GuessNumberHigherOrLower_Approach3.java) | [Open Problem](https://leetcode.com/problems/guess-number-higher-or-lower/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We are playing the Guess Game. The game is as follows:

I pick a number from `1` to `n`. You have to guess which number I picked (the number I picked stays the same throughout the game).

Every time you guess wrong, I will tell you whether the number I picked is higher or lower than your guess.

You call a pre-defined API `int guess(int num)`, which returns three possible results:

  * `-1`: Your guess is higher than the number I picked (i.e. `num > pick`).
  * `1`: Your guess is lower than the number I picked (i.e. `num < pick`).
  * `0`: your guess is equal to the number I picked (i.e. `num == pick`).



Return _the number that I picked_.

**Example 1:**
    
    
    **Input:** n = 10, pick = 6
    **Output:** 6
    

**Example 2:**
    
    
    **Input:** n = 1, pick = 1
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** n = 2, pick = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`
  * `1 <= pick <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| Binary Search | JAVA/C++/Python/JS| log (n) Time & O(1) Time|Easy & Beginner's Friendly — [`Solution0374_GuessNumberHigherOrLower_Approach1.java`](./Solution0374_GuessNumberHigherOrLower_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

- We need to guess a number between 1 and n using the `guess(num)` API.
- Instead of guessing randomly, we can use **binary search** to efficiently narrow down the range.

**📝 Approach**

1. Initialize two pointers: `beg = 1` and `end = n`.
2. While `beg <= end`:
   - Compute `mid = beg + (end - beg)/2`.
   - Call `guess(mid)`:
     - If `0`, we found the number → return `mid`.
     - If `1`, the target number is higher → move `beg = mid + 1`.
     - If `-1`, the target number is lower → move `end = mid - 1`.
3. Continue until the correct number is found.

**⏱️ Complexity**

- Time complexity: $$O(\log n)$$ — binary search halves the search space each step.
- Space complexity: $$O(1)$$ — only a few variables are used; no extra data structures.

_Explanation source: [original post](https://leetcode.com/problems/guess-number-higher-or-lower/solutions/7714017/)_

```java
import java.util.*;

/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution0374_GuessNumberHigherOrLower_Approach1 extends GuessGame {
    public int guessNumber(int n) {
        int beg = 1, end = n;
        while(beg <= end){
            int mid = beg + (end - beg) / 2;
            if(guess(mid) == 0) return mid;
            else if(guess(mid) == 1) beg = mid + 1;
            else end = mid - 1;
        }
        return 0;
    }
}
```

### 💡 Approach 2: ✅Easy C++  | Java / Script | Python3 | Beats 100% ms | 95% mb🔥✅✅ — [`Solution0374_GuessNumberHigherOrLower_Approach2.java`](./Solution0374_GuessNumberHigherOrLower_Approach2.java)

#### 📝 Explanation

**Intuition**

I decided to use binary search with the given guess() function.
The guess() function tells us whether the picked number is higher or lower than our current middle number:
0 means we found the number.
1 means the picked number is higher, so search the right half.
-1 means the picked number is lower, so search the left half.

**Approach**

Set left = 1 and right = n.
Calculate the middle number.
Call guess(mid) and store the result.
If the result is 0, return mid.
Else if the result is 1, move left to mid + 1.
Else if the result is -1, move right to mid - 1.
Continue until the number is found.
**Complexity**

- Time complexity:
 \(O(log n)\)
- Space complexity:
\(O(1)\)

_Explanation source: [original post](https://leetcode.com/problems/guess-number-higher-or-lower/solutions/8484850/)_

```java
import java.util.*;

/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return       -1 if num is higher than the picked number
 *               1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */
public class Solution0374_GuessNumberHigherOrLower_Approach2 extends GuessGame {
    public int guessNumber(int n) {
        int left = 1;
        int right = n;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int result = guess(mid);

            if (result == 0) {
                return mid;
            } else if (result == 1) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0374_GuessNumberHigherOrLower_Approach3.java`](./Solution0374_GuessNumberHigherOrLower_Approach3.java)

```java
import java.util.*;

public class Solution0374_GuessNumberHigherOrLower_Approach3 extends GuessGame {
    public int guessNumber(int n) {
        //return a num between 1,...,n
        int low = 1;
        int high = n;
        
        while(true) {
            int mid = low + (high - low)/2;
            int myGuess = guess(mid);
            if(myGuess == 1)
                low = mid + 1;
            else if(myGuess == -1)
                high = mid - 1;
            else
                return mid;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0374_GuessNumberHigherOrLower_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0374_guess_number_higher_or_lower/java/Solution0374_GuessNumberHigherOrLower_Approach1Test.java)
- [`Solution0374_GuessNumberHigherOrLower_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0374_guess_number_higher_or_lower/java/Solution0374_GuessNumberHigherOrLower_Approach2Test.java)
- [`Solution0374_GuessNumberHigherOrLower_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0374_guess_number_higher_or_lower/java/Solution0374_GuessNumberHigherOrLower_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
