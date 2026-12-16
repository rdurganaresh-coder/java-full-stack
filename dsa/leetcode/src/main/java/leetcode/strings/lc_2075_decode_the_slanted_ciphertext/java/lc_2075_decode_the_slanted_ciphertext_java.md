<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2075 — Decode the Slanted Ciphertext

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2075** | 🟡 Medium | String, Simulation | [`Solution2075_DecodeTheSlantedCiphertext_Approach1.java`](./Solution2075_DecodeTheSlantedCiphertext_Approach1.java) · [`Solution2075_DecodeTheSlantedCiphertext_Approach2.java`](./Solution2075_DecodeTheSlantedCiphertext_Approach2.java) · [`Solution2075_DecodeTheSlantedCiphertext_Approach3.java`](./Solution2075_DecodeTheSlantedCiphertext_Approach3.java) | [Open Problem](https://leetcode.com/problems/decode-the-slanted-ciphertext/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string `originalText` is encoded using a **slanted transposition cipher** to a string `encodedText` with the help of a matrix having a **fixed number of rows** `rows`.

`originalText` is placed first in a top-left to bottom-right manner.

![](./images/lc_2075_decode_the_slanted_ciphertext_img1.png)

The blue cells are filled first, followed by the red cells, then the yellow cells, and so on, until we reach the end of `originalText`. The arrow indicates the order in which the cells are filled. All empty cells are filled with `' '`. The number of columns is chosen such that the rightmost column will **not be empty** after filling in `originalText`.

`encodedText` is then formed by appending all characters of the matrix in a row-wise fashion.

![](./images/lc_2075_decode_the_slanted_ciphertext_img2.png)

The characters in the blue cells are appended first to `encodedText`, then the red cells, and so on, and finally the yellow cells. The arrow indicates the order in which the cells are accessed.

For example, if `originalText = "cipher"` and `rows = 3`, then we encode it in the following manner:

![](./images/lc_2075_decode_the_slanted_ciphertext_img3.png)

The blue arrows depict how `originalText` is placed in the matrix, and the red arrows denote the order in which `encodedText` is formed. In the above example, `encodedText = "ch ie pr"`.

Given the encoded string `encodedText` and number of rows `rows`, return _the original string_ `originalText`.

**Note:** `originalText` **does not** have any trailing spaces `' '`. The test cases are generated such that there is only one possible `originalText`.

**Example 1:**
    
    
    **Input:** encodedText = "ch   ie   pr", rows = 3
    **Output:** "cipher"
    **Explanation:** This is the same example described in the problem description.
    

**Example 2:**

![](./images/lc_2075_decode_the_slanted_ciphertext_img4.png)
    
    
    **Input:** encodedText = "iveo    eed   l te   olc", rows = 4
    **Output:** "i love leetcode"
    **Explanation:** The figure above denotes the matrix that was used to encode originalText. 
    The blue arrows show how we can find originalText from encodedText.
    

**Example 3:**

![](./images/lc_2075_decode_the_slanted_ciphertext_img5.png)
    
    
    **Input:** encodedText = "coding", rows = 1
    **Output:** "coding"
    **Explanation:** Since there is only 1 row, both originalText and encodedText are the same.
    

**Constraints:**

  * `0 <= encodedText.length <= 10^6`
  * `encodedText` consists of lowercase English letters and `' '` only.
  * `encodedText` is a valid encoding of some `originalText` that **does not** have trailing spaces.
  * `1 <= rows <= 1000`
  * The testcases are generated such that there is **only one** possible `originalText`.

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡️Solution of the Day || 0ms runtime ||🎯99.78% Beats || ✅ Step by Step Explanation — [`Solution2075_DecodeTheSlantedCiphertext_Approach1.java`](./Solution2075_DecodeTheSlantedCiphertext_Approach1.java)

#### 📝 Explanation

**Intuition**

Think of the encoding process as writing the text **diagonally** (↘) **across a matrix** and then **reading it row by row**.

To decode, you simply **reverse that idea**:

- You already have the row-wise string `(encodedText)`
- So first, mentally reconstruct the matrix
- Then read it diagonally **(top-left → bottom-right)** to recover the original text

**Key Observations**

1. The matrix has:
    - `rows` rows
    - `cols = encodedText.length() / rows`
1. The string was created by:
    - Filling diagonals (↘)
    - Then reading row-wise
1. So to decode:
- Rebuild the matrix using row-wise indexing
- Traverse diagonals starting from each column of the first row
**Approach**

**1. Compute dimensions**

- `cols = len / rows`
**2. Simulate diagonal traversal**

- Start from each column i in the first row

- Move diagonally:

    `(row, col) → (row+1, col+1)`
- Continue until you go out of bounds
**3. Index mapping**

- Since the matrix is stored as a flat string:

    `index = row * cols + col`
**4.Build result**

- Append characters while traversing diagonals
**5.Trim trailing spaces**

- Because padding `' '` was added during encoding

---

**Summary**

- Reconstruct matrix implicitly using indexing
- Traverse diagonally from each column
- Remove trailing spaces at the end

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/decode-the-slanted-ciphertext/solutions/7770991/)_

```java
import java.util.*;

public class Solution2075_DecodeTheSlantedCiphertext_Approach1 {
    public String decodeCiphertext(String encodedText, int rows) {
        if (rows == 1)
            return encodedText;

        int n = encodedText.length();
        int cols = n / rows;

        StringBuilder res = new StringBuilder(n);

        for (int c = 0; c < cols; c++) {
            int r = 0, j = c;
            while (r < rows && j < cols) {
                res.append(encodedText.charAt(r * cols + j));
                r++;
                j++;
            }
        }

        int end = res.length() - 1;
        while (end >= 0 && res.charAt(end) == ' ') {
            end--;
        }

        return res.substring(0, end + 1);
    }
}
```

### 💡 Approach 2: 🔥 AOT Beats 100% | SEE IT IN ACTION 🔥 — [`Solution2075_DecodeTheSlantedCiphertext_Approach2.java`](./Solution2075_DecodeTheSlantedCiphertext_Approach2.java)

#### 📝 Explanation

<!-- Site -->

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/2075-decode-the-slanted-ciphertext) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/2075-decode-the-slanted-ciphertext)🔗

[](https://code-crusaders-leetcode.vercel.app/potd/2075-decode-the-slanted-ciphertext)

* [potd/2075-decode-the-slanted-ciphertext](https://code-crusaders-leetcode.vercel.app/potd/2075-decode-the-slanted-ciphertext) 👈🔗

---
---

**⚔️ [Attack on Titan Analogy]()**

> Skip if not interested!

**Hidden Scout Signal 🕊️**

<details>
<summary> 👈 Tap to open </summary>

<br>

Commander **Erwin** receives a broken message from outside the walls:

Everyone thinks it’s corrupted.

But **Levi** says:

> "Scouts don’t send messages like this… they hide movement."

---

The scouts actually wrote:

But to avoid detection, they didn’t send it straight.

They moved like real scouts:

Placing each character along that path.

---

So the grid looked like:

Enemy reads normally:

Looks useless.

---

But Levi realizes:

> "Don’t read like enemies… move like scouts."

---

So instead of rows:

Like tracking movement:

---

Each path restores order.

Spaces?

---

Final message:

---

Key realization:

So we don’t read position…

</details>

---
---

**[What Are We Actually Doing?]()**

We are given:

We:

Goal:

---

**[Key Insight]()**

Matrix dimensions:

Traversal:

---

**[Pattern]()**

| Signal                  | Technique          |
| ----------------------- | ------------------ |
| encoded string via grid | matrix simulation  |
| diagonal placement      | diagonal traversal |
| row-wise read           | reverse traversal  |
| padding spaces          | trim result        |

Pattern → **Matrix Simulation + Diagonal Traversal**

---

**[Example + Idea]()**

Input

---

**Build matrix**

---

**Read diagonals**

---

**Result**

After trim:

---

**Why This Works**

Encoding:

Decoding:

Reverse process 🔁

---

**[Code]()**

---

**[Complexity]()**

| Metric | Value    |
| ------ | -------- |
| Time   | **O(n)** |
| Space  | **O(n)** |

---

**[Recap]()**

Core idea

Pattern

---

| ------------------------------------------------------------------------------------------------------------------ |

_Explanation source: [original post](https://leetcode.com/problems/decode-the-slanted-ciphertext/solutions/7770992/)_

```java
import java.util.*;

public class Solution2075_DecodeTheSlantedCiphertext_Approach2 {
    public String decodeCiphertext(String s, int rows) {
        if (s.isEmpty()) return s;

        int n = s.length();
        int cols = (n + rows - 1) / rows;

        StringBuilder res = new StringBuilder();

        for (int start = 0; start < cols; start++) {
            int r = 0, c = start;
            while (r < rows && c < cols) {
                res.append(s.charAt(r * cols + c));
                r++; c++;
            }
        }

        int i = res.length();
        while (i > 0 && res.charAt(i - 1) == ' ') i--;
        return res.substring(0, i);
    }
}
```

### 💡 Approach 3: ✔️ You don't understand? You'll understand NOW! ✔️ — [`Solution2075_DecodeTheSlantedCiphertext_Approach3.java`](./Solution2075_DecodeTheSlantedCiphertext_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**The Essence of the Problem**

We are given `encodedText` — a string produced by placing `originalText` diagonally into a matrix with `rows` rows (top-left → bottom-right), with empty cells filled by `' '`, then reading the matrix row by row.

**Key Insight:** Since the matrix was read row by row to produce `encodedText`, we can reconstruct the exact same matrix by filling it row by row from `encodedText`. After reconstruction, the original text sits along the diagonals — each diagonal starts at `(0, k)` for `k = 0, 1, ..., c-1`, and steps through `(1, k+1)`, `(2, k+2)`, and so on.

The number of columns: `c = ⌈n / rows⌉`, since all `n` characters of `encodedText` must fit across exactly `rows` rows with no empty rightmost column (by the problem's guarantee).

Think of it like a newspaper typesetting trick: words were laid out diagonally, then the whole page was printed left-to-right, line by line. To restore the original layout, you put the printed lines back into the grid and follow the diagonal path again — the original words reappear in order.

---

**Examples of Work**

**◼️ Example 1**

Matrix after filling row by row:

Reading diagonals from each starting column:
- k=0 → `(0,0)=c`, `(1,1)=i`, `(2,2)=p` → `"cip"`
- k=1 → `(0,1)=h`, `(1,2)=e`, `(2,3)=r` → `"her"`
- k=2 → `(0,2)=' '`, `(1,3)=' '` → spaces
- k=3 → `(0,3)=' '` → space

Combined: `"cipher "` → stripTrailing → **`"cipher"`** ✅

**◼️ Example 2**

Edge case: if there is only 1 row, the matrix is just a single row and all diagonals are single characters in order — identical to the input. The code handles this immediately with `if (r == 1) return s`.

**Output:** `"coding"` ✅

**◼️ Example 3**

Matrix (4 rows × 6 cols) filled row by row, then diagonals read:
- k=0: i → e → ' ' → ' '
- k=1: v → e → l → ' '
- ...

After stripping trailing spaces: **`"i love leetcode"`** ✅

---

**Line-by-Line Explanation of the Code**

---

**Step 1: Handle the trivial case**

- If there is only 1 row, the matrix is a single row, every "diagonal" is length 1, and reading them in order gives back the original string unchanged.
- This avoids unnecessary computation and also sidesteps any edge cases in the column calculation.

- Store the total length of `encodedText`. This is also the total number of cells in the matrix (including padding spaces).

- The number of columns is the ceiling of `n / r`.
- This ensures all `n` characters fit into exactly `r` rows, and the rightmost column is not empty (guaranteed by the problem).

> **Why ceiling?** Because if `n` doesn't divide evenly by `r`, we need one extra column to hold the remaining characters. The last few cells in that column were padded with spaces during encoding.

---

**Step 2: Reconstruct the matrix**

- We allocate a 2D character array of size `r × c`.
- `arr` is the character array version of `encodedText` — faster to index than calling `charAt()` repeatedly.
- `p` is a pointer that tracks our position in `arr` as we fill the matrix.

- We fill the matrix row by row, left to right — exactly mirroring how `encodedText` was produced.
- After this loop, the matrix looks exactly like the one used during encoding. Every cell is in its original place.

> **Why row-by-row?** Because during encoding, the matrix was *read* row by row to produce `encodedText`. So to invert that, we *fill* it row by row. The encoding and decoding are mirror images of each other.

---

**Step 3: Read the diagonals**

- For each starting column `k` (from 0 to `c-1`), we start at row 0 and walk diagonally down-right: `(0,k) → (1,k+1) → (2,k+2) → ...`
- We continue while both `x < r` and `y < c` — i.e., we stay inside the matrix bounds.
- Each step appends one character from the diagonal into our result.

> **Why iterate k from 0 to c-1?** Because each diagonal of the original encoding started in a different column of row 0. By visiting each starting column in order, we reconstruct the original text in the correct sequence — character by character, diagonal by diagonal.

---

**Step 4: Strip trailing spaces and return**

- During encoding, the last column may have been partially filled with space characters `' '` as padding.
- When we read diagonals, those padding spaces end up at the very end of our result string.
- `stripTrailing()` removes any trailing spaces to recover the clean `originalText`.

> **Why only trailing?** Because the problem guarantees `originalText` has no trailing spaces. Any spaces at the end of our result must be padding — not real characters. Internal spaces (like in `"i love leetcode"`) are valid and must not be removed.

---

_Explanation source: [original post](https://leetcode.com/problems/decode-the-slanted-ciphertext/solutions/7774504/)_

```java
import java.util.*;

public class Solution2075_DecodeTheSlantedCiphertext_Approach3 {
    public String decodeCiphertext(String s, int r) {
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2075_DecodeTheSlantedCiphertext_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2075_decode_the_slanted_ciphertext/java/Solution2075_DecodeTheSlantedCiphertext_Approach1Test.java)
- [`Solution2075_DecodeTheSlantedCiphertext_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2075_decode_the_slanted_ciphertext/java/Solution2075_DecodeTheSlantedCiphertext_Approach2Test.java)
- [`Solution2075_DecodeTheSlantedCiphertext_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2075_decode_the_slanted_ciphertext/java/Solution2075_DecodeTheSlantedCiphertext_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
