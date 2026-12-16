[← Back to Dynamic Programming](../../README.md)

# 🧩 #118 — Pascal's Triangle (Python)

## 📖 Problem Statement

You are given an integer `numRows`.

Return the first `numRows` of **Pascal's triangle**.

In **Pascal's triangle** , each number is the sum of the two numbers directly above it and the first and last number on each row must be equal to 1, as shown below:

![](../java/images/lc_0118_pascal_s_triangle_img1.gif)

**Example 1:**
    
    
    **Input:** numRows = 5
    **Output:** [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
    

**Example 2:**
    
    
    **Input:** numRows = 1
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= numRows <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0118_PascalSTriangle_Approach1_test.py`](../../../../../../test/python/dp/lc_0118_pascal_s_triangle/Solution0118_PascalSTriangle_Approach1_test.py) · [`Solution0118_PascalSTriangle_Approach2_test.py`](../../../../../../test/python/dp/lc_0118_pascal_s_triangle/Solution0118_PascalSTriangle_Approach2_test.py) · [`Solution0118_PascalSTriangle_Approach3_test.py`](../../../../../../test/python/dp/lc_0118_pascal_s_triangle/Solution0118_PascalSTriangle_Approach3_test.py)

### 🐍 Python 1: 【Video】Adding 0 at the both sides - Python, JavaScript, Java, C++ — [`Solution0118_PascalSTriangle_Approach1.py`](./Solution0118_PascalSTriangle_Approach1.py)

#### 📝 Explanation

**Main point of the Solution**

The main point of this solution is to generate Pascal's triangle, up to a specified number of rows, by iteratively constructing each row based on the previous one. It initializes with the first row containing a single "1," then iterates through the desired number of rows, creating each row by adding zeros at both ends of the previous row, and calculating the inner values as sums of adjacent elements.

---

**Solution Video**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**[⭐️ Pascal's Triangle video is available from here](https://youtu.be/oiO0ov9SSF8)**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize the result list `res` with a single row containing the value 1.
   - Explanation: The `res` list will store the generated Pascal's triangle.

2. Use a for loop to iterate `numRows - 1` times.
   - Explanation: We need to generate a total of `numRows` rows in Pascal's triangle, so we start with one row already added in `res`.

3. Create a `dummy_row` by adding a 0 at the beginning and end of the last row in `res`.
   - Explanation: In Pascal's triangle, each row begins and ends with a 1, so we add a 0 on both sides of the previous row to calculate the values for the current row.

4. Initialize an empty list `row` to store the values of the current row.

5. Use a for loop to iterate over the indices of `dummy_row`.
   - Explanation: We iterate through `dummy_row` to calculate the values of the current row by adding pairs of adjacent values from `dummy_row`.

6. Inside the loop, calculate the sum of `dummy_row[i]` and `dummy_row[i+1]` and append it to the `row` list.
   - Explanation: Each value in the current row is the sum of the two values directly above it in the `dummy_row`.

7. After the loop completes, append the `row` list to the `res` list.
   - Explanation: The calculated values for the current row are added to the `res` list.

8. Repeat steps 3-7 for a total of `numRows - 1` times to generate the required number of rows.

9. Once the loop finishes, return the `res` list containing Pascal's triangle.

In summary, this code generates Pascal's triangle up to the specified number of rows by iteratively calculating each row based on the previous row using the principle that each value in a row is the sum of the two values directly above it.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- **Time complexity: O(n^2)** where n is numRows

    - The outer for loop iterates numRows - 1 times.
    - Inside the loop, we perform operations that depend on the length of the current row (which increases with each iteration).
    - The inner loop iterates over the elements of the `dummy_row`, which has a length equal to the length of the last row in `res` plus 2 (due to the added zeros at both ends).
    - In the worst case, the length of the last row in `res` would be numRows - 1 (e.g., for the 5th row, it would be [1, 4, 6, 4, 1]).
    - So, the inner loop runs a number of times proportional to numRows.

Considering the outer and inner loops, the overall time complexity is O(numRows^2).

- **Space complexity: O(n^2)**, where n is numRows

    - The `res` list stores the entire Pascal's triangle, which has numRows rows and a total of (numRows^2)/2 elements (since each row has an increasing number of elements).
    - The `dummy_row` list is created in each iteration of the loop and has a length equal to the length of the last row in `res` plus 2.
    - The `row` list is created in each iteration and has a length equal to the length of the current `dummy_row`.

    Considering the space used by `res`, `dummy_row`, and `row`, the space complexity is O(numRows^2).

In summary, both the time and space complexity of this code are O(n^2), meaning they grow quadratically with the input parameter `numRows`.

---

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ #119 Pascal's Triangle Ⅱ video is available from here](https://youtu.be/1162hVzZ3sM)**

**[](https://youtu.be/1162hVzZ3sM)**

_Explanation source: [original post](https://leetcode.com/problems/pascals-triangle/solutions/7360411/)_

```python
class Solution0118_PascalSTriangle_Approach1:
    def generate(self, numRows: int) -> List[List[int]]:
        res = [[1]]

        for _ in range(numRows - 1):
            dummy_row = [0] + res[-1] + [0]
            row = []

            for i in range(len(res[-1]) + 1):
                row.append(dummy_row[i] + dummy_row[i+1])
            res.append(row)

        return res
```

### 🐍 Python 2: Pedro Pascal Triangle || OPTIMAL APPROACH — [`Solution0118_PascalSTriangle_Approach2.py`](./Solution0118_PascalSTriangle_Approach2.py)

#### 📝 Explanation

$\color{lightgreen}\textbf{O(n) SOLUTION:}$

<details>
<summary>
<strong>O(n) TIME | O(n) SPACE COMPLEXITY</strong> [show]
</summary>

</details>

---

$\large\color{orange}\textbf{Approach 1: Binomial Expansion}$

**We can observe the pattern**

<div align='center'>

</div>

Essentially, Pascal's Triangle represents the coefficients in the binomial expansion.

---

**Recall the combinatorics formula**

<div align=center>

</div>

$$
\begin{aligned}
\tag{1}\text{n}\textbf{C}\text{r} = \text{C}(n,r) = \frac{n!}{r!\times{(n-r)!}}
\end{aligned}
$$

where factorial $(!)$:

$$
\begin{aligned}
n!=n\times(n-1)\times(n-2)\times...\times3\times2\times1
\end{aligned}
$$

To generate an element $(E)$, given column ($col$) , and row ($row$) using eq. $(1)$:

$$
\begin{aligned}
\tag{2}E =\text{C}(row,col) =  \frac{row!}{col!\times{(row-col)!}}
\end{aligned}
$$

---
- First, we generate each element in the current row
- Then we compute the combinatorial value using the formula eq. $(2)$ .
- We repeat this process for each row up to the specified numRows
- Finally, we assemble all rows to construct the complete Pascal’s Triangle
---
To beat 100%. I already precomputed the factorials from $1$ to $30$ to save a of lot runtime computations. (but only some interpreted languages can handle large numbers).

> In this way, we can avoid  expensive factorial computations.
---

---

**Time Complexity: $O(r \times c)$**
**Space Complexity: $O(r \times c)$**

---

$\color{orange}\large\textbf{Approach 2: Dynamic Programming}$

<div align='center'>

</div>

By observation, if we have the a row of Pascal's triangle, we can easily compute the next row by each pair of adjacent values.

The algorithm is very simple, however, since we construct each row based on the previous row, the iterative approach to constructing Pascal's triangle can be classified as dynamic programming.

---

First, we generate the overall triangle list, which will store each row as a sublist.

Then, we check for the special case of $0$, as we would otherwise return $[1]$.

Since $numRows$ is always greater than $0$, we can initialize $triangle$ with $[1]$ as its first row, and proceed to fill the rows:

---

<div align='center'>

</div>

---

**Time Complexity: $O(n^2)$**
**Space Complexity: $O(n^2)$**

---

$\color{orange}\large\textbf{Approach 3: Row Offset Summation (DP)}$

<div align='center'>

</div>

We observe that each row in Pascal's Triangle can be derived by computing the offset sum of the preceding row.

The procedure is as follows:
- Begin with the previous row.
- Create a version by appending a zero to the end.
- Create another version by prepending a zero to the beginning.
- Perform element-wise addition of the two modified rows.

This produces the next row in the triangle, where each element corresponds to the sum of two adjacent values directly above it.

---

Ex: compute the next row after `[1, 3, 3, 1]`:

Thus, the next row is `[1, 4, 6, 4, 1]`.

---
**Time Complexity: $O(n^2)$**
**Space Complexity: $O(n^2)$**

---

<div align='center'>

</div>

---

_Explanation source: [original post](https://leetcode.com/problems/pascals-triangle/solutions/7029788/)_

```python
class Solution0118_PascalSTriangle_Approach2:

    def generate(self, numRows: int) -> List[List[int]]:

        numRows30 = [

            [1],

            [1, 1],

            [1, 2, 1],

            [1, 3, 3, 1],

            [1, 4, 6, 4, 1],

            [1, 5, 10, 10, 5, 1],

            [1, 6, 15, 20, 15, 6, 1],

            [1, 7, 21, 35, 35, 21, 7, 1],

            [1, 8, 28, 56, 70, 56, 28, 8, 1],

            [1, 9, 36, 84, 126, 126, 84, 36, 9, 1],

            [1, 10, 45, 120, 210, 252, 210, 120, 45, 10, 1],

            [1, 11, 55, 165, 330, 462, 462, 330, 165, 55, 11, 1],

            [1, 12, 66, 220, 495, 792, 924, 792, 495, 220, 66, 12, 1],

            [1, 13, 78, 286, 715, 1287, 1716, 1716, 1287, 715, 286, 78, 13, 1],

            [1, 14, 91, 364, 1001, 2002, 3003, 3432, 3003, 2002, 1001, 364, 91, 14, 1],

            [1, 15, 105, 455, 1365, 3003, 5005, 6435, 6435, 5005, 3003, 1365, 455, 105, 15, 1],

            [1, 16, 120, 560, 1820, 4368, 8008, 11440, 12870, 11440, 8008, 4368, 1820, 560, 120, 16, 1],

            [1, 17, 136, 680, 2380, 6188, 12376, 19448, 24310, 24310, 19448, 12376, 6188, 2380, 680, 136, 17, 1],

            [1, 18, 153, 816, 3060, 8568, 18564, 31824, 43758, 48620, 43758, 31824, 18564, 8568, 3060, 816, 153, 18, 1],

            [1, 19, 171, 969, 3876, 11628, 27132, 50388, 75582, 92378, 92378, 75582, 50388, 27132, 11628, 3876, 969, 171, 19, 1],

            [1, 20, 190, 1140, 4845, 15504, 38760, 77520, 125970, 167960, 184756, 167960, 125970, 77520, 38760, 15504, 4845, 1140, 190, 20, 1],

            [1, 21, 210, 1330, 5985, 20349, 54264, 116280, 203490, 293930, 352716, 352716, 293930, 203490, 116280, 54264, 20349, 5985, 1330, 210, 21, 1],

            [1, 22, 231, 1540, 7315, 26334, 74613, 170544, 319770, 497420, 646646, 705432, 646646, 497420, 319770, 170544, 74613, 26334, 7315, 1540, 231, 22, 1],

            [1, 23, 253, 1771, 8855, 33649, 100947, 245157, 490314, 817190, 1144066, 1352078, 1352078, 1144066, 817190, 490314, 245157, 100947, 33649, 8855, 1771, 253, 23, 1],

            [1, 24, 276, 2024, 10626, 42504, 134596, 346104, 735471, 1307504, 1961256, 2496144, 2704156, 2496144, 1961256, 1307504, 735471, 346104, 134596, 42504, 10626, 2024, 276, 24, 1],

            [1, 25, 300, 2300, 12650, 53130, 177100, 480700, 1081575, 2042975, 3268760, 4457400, 5200300, 5200300, 4457400, 3268760, 2042975, 1081575, 480700, 177100, 53130, 12650, 2300, 300, 25, 1],

            [1, 26, 325, 2600, 14950, 65780, 230230, 657800, 1562275, 3124550, 5311735, 7726160, 9657700, 10400600, 9657700, 7726160, 5311735, 3124550, 1562275, 657800, 230230, 65780, 14950, 2600, 325, 26, 1],

            [1, 27, 351, 2925, 17550, 80730, 296010, 888030, 2220075, 4686825, 8436285, 13037895, 17383860, 20058300, 20058300, 17383860, 13037895, 8436285, 4686825, 2220075, 888030, 296010, 80730, 17550, 2925, 351, 27, 1],

            [1, 28, 378, 3276, 20475, 98280, 376740, 1184040, 3108105, 6906900, 13123110, 21474180, 30421755, 37442160, 40116600, 37442160, 30421755, 21474180, 13123110, 6906900, 3108105, 1184040, 376740, 98280, 20475, 3276, 378, 28, 1],

            [1, 29, 406, 3654, 23751, 118755, 475020, 1560780, 4292145, 10015005, 20030010, 34597290, 51895935, 67863915, 77558760, 77558760, 67863915, 51895935, 34597290, 20030010, 10015005, 4292145, 1560780, 475020, 118755, 23751, 3654, 406, 29, 1]

        ]

        return numRows30[:numRows]
```

### 🐍 Python 3: NeetCode Python — [`Solution0118_PascalSTriangle_Approach3.py`](./Solution0118_PascalSTriangle_Approach3.py)

```python
class Solution0118_PascalSTriangle_Approach3:
    def generate(self, rowIndex) -> List[List[int]]:
        if rowIndex == 0:
            return [[1]]
        else:
            return self.getAllRow(rowIndex - 1)

    def getAllRow(self, rowIndex):
        if rowIndex == 0:
            return [[1]]
        ListPrec = self.getAllRow(rowIndex - 1)
        Len = len(ListPrec[-1])
        ListPrec.append([1])
        for i in range(0, Len - 1):
            ListPrec[-1].append(ListPrec[-2][i] + ListPrec[-2][i + 1])
        ListPrec[-1].append(1)
        return ListPrec
```
