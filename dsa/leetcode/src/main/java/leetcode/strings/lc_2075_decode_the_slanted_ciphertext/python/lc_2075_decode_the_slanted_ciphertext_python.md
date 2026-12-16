[← Back to Strings](../../README.md)

# 🧩 #2075 — Decode the Slanted Ciphertext (Python)

## 📖 Problem Statement

A string `originalText` is encoded using a **slanted transposition cipher** to a string `encodedText` with the help of a matrix having a **fixed number of rows** `rows`.

`originalText` is placed first in a top-left to bottom-right manner.

![](../java/images/lc_2075_decode_the_slanted_ciphertext_img1.png)

The blue cells are filled first, followed by the red cells, then the yellow cells, and so on, until we reach the end of `originalText`. The arrow indicates the order in which the cells are filled. All empty cells are filled with `' '`. The number of columns is chosen such that the rightmost column will **not be empty** after filling in `originalText`.

`encodedText` is then formed by appending all characters of the matrix in a row-wise fashion.

![](../java/images/lc_2075_decode_the_slanted_ciphertext_img2.png)

The characters in the blue cells are appended first to `encodedText`, then the red cells, and so on, and finally the yellow cells. The arrow indicates the order in which the cells are accessed.

For example, if `originalText = "cipher"` and `rows = 3`, then we encode it in the following manner:

![](../java/images/lc_2075_decode_the_slanted_ciphertext_img3.png)

The blue arrows depict how `originalText` is placed in the matrix, and the red arrows denote the order in which `encodedText` is formed. In the above example, `encodedText = "ch ie pr"`.

Given the encoded string `encodedText` and number of rows `rows`, return _the original string_ `originalText`.

**Note:** `originalText` **does not** have any trailing spaces `' '`. The test cases are generated such that there is only one possible `originalText`.

**Example 1:**
    
    
    **Input:** encodedText = "ch   ie   pr", rows = 3
    **Output:** "cipher"
    **Explanation:** This is the same example described in the problem description.
    

**Example 2:**

![](../java/images/lc_2075_decode_the_slanted_ciphertext_img4.png)
    
    
    **Input:** encodedText = "iveo    eed   l te   olc", rows = 4
    **Output:** "i love leetcode"
    **Explanation:** The figure above denotes the matrix that was used to encode originalText. 
    The blue arrows show how we can find originalText from encodedText.
    

**Example 3:**

![](../java/images/lc_2075_decode_the_slanted_ciphertext_img5.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution2075_DecodeTheSlantedCiphertext_Approach1_test.py`](../../../../../../test/python/strings/lc_2075_decode_the_slanted_ciphertext/Solution2075_DecodeTheSlantedCiphertext_Approach1_test.py) · [`Solution2075_DecodeTheSlantedCiphertext_Approach2_test.py`](../../../../../../test/python/strings/lc_2075_decode_the_slanted_ciphertext/Solution2075_DecodeTheSlantedCiphertext_Approach2_test.py) · [`Solution2075_DecodeTheSlantedCiphertext_Approach3_test.py`](../../../../../../test/python/strings/lc_2075_decode_the_slanted_ciphertext/Solution2075_DecodeTheSlantedCiphertext_Approach3_test.py)

### 🐍 Python 1: ⚡️Solution of the Day || 0ms runtime ||🎯99.78% Beats || ✅ Step by Step Explanation — [`Solution2075_DecodeTheSlantedCiphertext_Approach1.py`](./Solution2075_DecodeTheSlantedCiphertext_Approach1.py)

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

```python
class Solution2075_DecodeTheSlantedCiphertext_Approach1:
    def decodeCiphertext(self, encodedText: str, rows: int) -> str:
        if rows == 1:
            return encodedText

        n = len(encodedText)
        cols = n // rows
        res = []

        for c in range(cols):
            r, j = 0, c
            while r < rows and j < cols:
                res.append(encodedText[r * cols + j])
                r += 1
                j += 1

        return "".join(res).rstrip()
```

### 🐍 Python 2: 🔥 AOT Beats 100% | SEE IT IN ACTION 🔥 — [`Solution2075_DecodeTheSlantedCiphertext_Approach2.py`](./Solution2075_DecodeTheSlantedCiphertext_Approach2.py)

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

```python
class Solution2075_DecodeTheSlantedCiphertext_Approach2:
    def decodeCiphertext(self, s: str, rows: int) -> str:
        if not s:
            return s

        cols = math.ceil(len(s) / rows)
        res = []

        for start in range(cols):
            r, c = 0, start
            while r < rows and c < cols:
                res.append(s[r * cols + c])
                r += 1
                c += 1

        return ''.join(res).rstrip()
```

### 🐍 Python 3: solved using two different approaches | video solution available — [`Solution2075_DecodeTheSlantedCiphertext_Approach3.py`](./Solution2075_DecodeTheSlantedCiphertext_Approach3.py)

#### 📝 Explanation

**Intuition**

**Approach 1: By Reconstructing the matrix**

steps:
1. cols = n/rows
2. construct the matrix using the encodedText
3. traverse diagonally from every col of row 0
4. remove the trailing zreroes

**Without constructing matrix**

steps:
1. cols = n/rows
2. instead of constructing the matrix, we use a trick where index = (i) X (cols)+j
how index = (i) X (cols)+j ??
first row contains cols character of encodedText
2nd row contain next cols character of encodedText

so every row contains cols character, so in ith row we have (i) X (cols) char and then j for the column
3. mat[i][j] = encodedText[index]
4. so we use this to get the final answer

_Explanation source: [original post](https://leetcode.com/problems/decode-the-slanted-ciphertext/solutions/7770999/)_

```python
class Solution2075_DecodeTheSlantedCiphertext_Approach3:
    def decodeCiphertext(self, encodedText: str, rows: int) -> str:
        if rows == 0:
            return ""

        n = len(encodedText)
        if n == 0:
            return ""

        cols = n // rows

        # Step 1: Build matrix
        mat = []
        idx = 0
        for i in range(rows):
            row = []
            for j in range(cols):
                row.append(encodedText[idx])
                idx += 1
            mat.append(row)

        # Step 2: Diagonal traversal
        result = []

        for startCol in range(cols):
            i, j = 0, startCol
            while i < rows and j < cols:
                result.append(mat[i][j])
                i += 1
                j += 1

        # Step 3: Remove trailing spaces
        return "".join(result).rstrip()
```
