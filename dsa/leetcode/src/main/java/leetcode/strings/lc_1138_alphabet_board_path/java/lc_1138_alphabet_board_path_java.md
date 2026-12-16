<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1138 — Alphabet Board Path

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1138** | 🟡 Medium | Hash Table, String | [`Solution1138_AlphabetBoardPath.java`](./Solution1138_AlphabetBoardPath.java) | [Open Problem](https://leetcode.com/problems/alphabet-board-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On an alphabet board, we start at position `(0, 0)`, corresponding to character `board[0][0]`.

Here, `board = ["abcde", "fghij", "klmno", "pqrst", "uvwxy", "z"]`, as shown in the diagram below.

![](./images/lc_1138_alphabet_board_path_img1.png)

We may make the following moves:

  * `'U'` moves our position up one row, if the position exists on the board;
  * `'D'` moves our position down one row, if the position exists on the board;
  * `'L'` moves our position left one column, if the position exists on the board;
  * `'R'` moves our position right one column, if the position exists on the board;
  * `'!'` adds the character `board[r][c]` at our current position `(r, c)` to the answer.



(Here, the only positions that exist on the board are positions with letters on them.)

Return a sequence of moves that makes our answer equal to `target` in the minimum number of moves. You may return any path that does so.

**Example 1:**
    
    
    **Input:** target = "leet"
    **Output:** "DDR!UURRR!!DDD!"
    

**Example 2:**
    
    
    **Input:** target = "code"
    **Output:** "RR!DDRR!UUL!R!"
    

**Constraints:**

  * `1 <= target.length <= 100`
  * `target` consists only of English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy code in java — [`Solution1138_AlphabetBoardPath.java`](./Solution1138_AlphabetBoardPath.java)

#### 📝 Explanation

To find the shortest path to type a given target string on the alphabet board, we simulate movement from one character to the next. Each character from 'a' to 'z' has a fixed position on the board, which can be calculated using its alphabetical index: the row is (c - 'a') / 5 and the column is (c - 'a') % 5. We track our current position (x, y) and move to the next target character’s position (x1, y1). To reach (x1, y1), we move step-by-step in the Up, Down, Left, or Right directions. However, the tricky part is handling the special case of 'z' at (5, 0), because it's the only letter on its row and moving Right or Down from there would be invalid. So, to avoid invalid moves, we always move Up and Left before Down and Right (i.e., adjust x and y in the order: up → left → right → down). This way, we safely stay within valid positions. Once at the correct position, we add '!' to indicate the character is typed. We repeat this process for all characters in the target string.

_Explanation source: [original post](https://leetcode.com/problems/alphabet-board-path/solutions/6878902/)_

```java
import java.util.*;

public class Solution1138_AlphabetBoardPath {
    public String alphabetBoardPath(String target) {
        StringBuilder sb=new StringBuilder();
        int x=0;
        int y=0;
        for(char c:target.toCharArray()){
            int x1=(c-'a')/5;
            int y1=(c-'a')%5;
            while(x>x1){
                sb.append('U');
                x--;
            }
            while(y<y1){
                sb.append('R');
                y++;
            }
            while(y>y1){
                sb.append('L');
                y--;
            }
            while(x<x1){
                sb.append('D');
                x++;
            }
            sb.append('!');
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1138_AlphabetBoardPathTest.java`](../../../../../../test/java/leetcode/strings/lc_1138_alphabet_board_path/java/Solution1138_AlphabetBoardPathTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
