[← Back to Dynamic Programming](../../README.md)

# 🧩 #3337 — Total Characters in String After Transformations II (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters, an integer `t` representing the number of **transformations** to perform, and an array `nums` of size 26. In one **transformation** , every character in `s` is replaced according to the following rules:

  * Replace `s[i]` with the **next** `nums[s[i] - 'a']` consecutive characters in the alphabet. For example, if `s[i] = 'a'` and `nums[0] = 3`, the character `'a'` transforms into the next 3 consecutive characters ahead of it, which results in `"bcd"`.
  * The transformation **wraps** around the alphabet if it exceeds `'z'`. For example, if `s[i] = 'y'` and `nums[24] = 3`, the character `'y'` transforms into the next 3 consecutive characters ahead of it, which results in `"zab"`.



Return the length of the resulting string after **exactly** `t` transformations.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "abcyy", t = 2, nums = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,2]

**Output:** 7

**Explanation:**

  * **First Transformation (t = 1):**

    * `'a'` becomes `'b'` as `nums[0] == 1`
    * `'b'` becomes `'c'` as `nums[1] == 1`
    * `'c'` becomes `'d'` as `nums[2] == 1`
    * `'y'` becomes `'z'` as `nums[24] == 1`
    * `'y'` becomes `'z'` as `nums[24] == 1`
    * String after the first transformation: `"bcdzz"`
  * **Second Transformation (t = 2):**

    * `'b'` becomes `'c'` as `nums[1] == 1`
    * `'c'` becomes `'d'` as `nums[2] == 1`
    * `'d'` becomes `'e'` as `nums[3] == 1`
    * `'z'` becomes `'ab'` as `nums[25] == 2`
    * `'z'` becomes `'ab'` as `nums[25] == 2`
    * String after the second transformation: `"cdeabab"`
  * **Final Length of the string:** The string is `"cdeabab"`, which has 7 characters.




**Example 2:**

**Input:** s = "azbk", t = 1, nums = [2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2]

**Output:** 8

**Explanation:**

  * **First Transformation (t = 1):**

    * `'a'` becomes `'bc'` as `nums[0] == 2`
    * `'z'` becomes `'ab'` as `nums[25] == 2`
    * `'b'` becomes `'cd'` as `nums[1] == 2`
    * `'k'` becomes `'lm'` as `nums[10] == 2`
    * String after the first transformation: `"bcabcdlm"`
  * **Final Length of the string:** The string is `"bcabcdlm"`, which has 8 characters.




**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.
  * `1 <= t <= 10^9`
  * `nums.length == 26`
  * `1 <= nums[i] <= 25`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1_test.py`](../../../../../../test/python/dp/lc_3337_total_characters_in_string_after_transformations_ii/Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1_test.py) · [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2_test.py`](../../../../../../test/python/dp/lc_3337_total_characters_in_string_after_transformations_ii/Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2_test.py) · [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3_test.py`](../../../../../../test/python/dp/lc_3337_total_characters_in_string_after_transformations_ii/Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1.py`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1.py)

```python
MOD = 10**9 + 7
L = 26


class Mat:
    def __init__(self, copy_from: "Mat" = None) -> None:
        self.a: List[List[int]] = [[0] * L for _ in range(L)]
        if copy_from:
            for i in range(L):
                for j in range(L):
                    self.a[i][j] = copy_from.a[i][j]

    def __mul__(self, other: "Mat") -> "Mat":
        result = Mat()
        for i in range(L):
            for j in range(L):
                for k in range(L):
                    result.a[i][j] = (
                        result.a[i][j] + self.a[i][k] * other.a[k][j]
                    ) % MOD
        return result


# identity matrix
def I() -> Mat:
    m = Mat()
    for i in range(L):
        m.a[i][i] = 1
    return m


# matrix exponentiation by squaring
def quickmul(x: Mat, y: int) -> Mat:
    ans = I()
    cur = x
    while y:
        if y & 1:
            ans = ans * cur
        cur = cur * cur
        y >>= 1
    return ans


class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach1:
    def lengthAfterTransformations(
        self, s: str, t: int, nums: List[int]
    ) -> int:
        T = Mat()
        for i in range(26):
            for j in range(1, nums[i] + 1):
                T.a[(i + j) % 26][i] = 1

        res = quickmul(T, t)

        f = [0] * 26
        for ch in s:
            f[ord(ch) - ord("a")] += 1

        ans = 0
        for i in range(26):
            for j in range(26):
                ans = (ans + res.a[i][j] * f[j]) % MOD

        return ans
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2.py`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2.py)

#### 📝 Explanation

----
----

---

**🧠 **Intuition**

Instead of simulating transformations step by step (which becomes inefficient for large `t`), we use **matrix exponentiation**. Each transformation step can be represented as a matrix multiplication, and raising this transformation matrix to the power `t` simulates all `t` steps efficiently.

---

**🧭 **Approach**

1. **Matrix Representation of Rules:**
   Build a `26x26` matrix `T` where `T[i][j]` indicates how character `i` contributes to character `j` after **one transformation**. This is built based on the `nums` list, where `nums[i]` tells how many positions ahead `i` can go.

2. **Matrix Exponentiation:**
   Compute `T^t` using fast exponentiation (divide-and-conquer) to simulate all `t` transformation steps efficiently.

3. **Count Initial Characters:**
   Count how many times each character appears in the original string `s`.

4. **Final Transformation:**
   Multiply the initial frequency vector with the powered transformation matrix to get the final count of each character after `t` transformations.

5. **Sum Resulting Lengths:**
   Add up all the transformed character counts to get the final length of the string after transformations.

---

**Purpose of each function**

---

**1. `getTransformationMatrix(List<int> nums)`**

**Purpose**

Creates a **26×26 transformation matrix `T`**, where each row corresponds to a position (0 to 25), and the number at each position indicates how many ways one can reach another position using the steps allowed by `nums`.

**Logic**

* For each index `i` in the input list `nums`:

  * It loops through all valid steps from 1 to `nums[i]`.
  * For each step, it increments the count of transitions from index `i` to `(i + step) % 26`.

**Code Explanation**

**Example**

If `nums = [2, 0, 1, ...]`, for index `0`, we can go to:

* `(0 + 1) % 26 = 1`
* `(0 + 2) % 26 = 2`

So `T[0][1]++` and `T[0][2]++`.

---

**2. `getIdentityMatrix(int size)`**

**Purpose**

Creates a square **identity matrix** of the given size.

**Identity Matrix Definition**

A square matrix `I` is an identity matrix if:

* `I[i][i] = 1` for all `i`
* All other entries are 0

**3. `matrixMult(List<List<int>> A, List<List<int>> B)`**

**Purpose**

Performs **matrix multiplication** between matrices `A` and `B`, both of size `N × N`, and returns the result modulo `MOD`.

**Formula**

For matrix `C = A × B`:

**4. `matrixPow(List<List<int>> M, int n)`**

**Purpose**

Computes the **n-th power of matrix `M`** using **fast exponentiation** (a divide-and-conquer approach), modulo `MOD`.

**Key Idea**

* If `n == 0`, return identity matrix.
* If `n` is odd, return `M * matrixPow(M, n - 1)`
* If `n` is even, compute `half = matrixPow(M, n / 2)` and return `half * half`

**🧠 Summary**

| Function                        | Description                                                                            |
| ------------------------------- | -------------------------------------------------------------------------------------- |
| `getTransformationMatrix(nums)` | Builds a 26×26 matrix showing how steps can move from index to index, based on `nums`. |
| `getIdentityMatrix(size)`       | Generates an identity matrix of given size.                                            |
| `matrixMult(A, B)`              | Multiplies two matrices modulo `MOD`.                                                  |
| `matrixPow(M, n)`               | Raises matrix `M` to the power `n` using fast exponentiation.                          |

---

**⏱️ **Complexity**

* **Time Complexity:**

  * Building the matrix: **O(26 × max(nums))**
  * Matrix exponentiation: **O(26³ × log t)**
  * Final multiplication: **O(26²)**
  * So overall: **O(26³ × log t) ≈ constant** for practical purposes

* **Space Complexity:**

  * **O(26²)** for storing matrices

> This approach is highly optimized for large `t`, making it preferable over brute-force simulation.

---

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-ii/solutions/6742827/)_

```python
MOD = 10**9 + 7

class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2:
    def lengthAfterTransformations(self, s: str, t: int, nums: list[int]) -> int:
        T = self.getTransformationMatrix(nums)
        poweredT = self.matrixPow(T, t)

        count = [0] * 26
        lengths = [0] * 26

        for c in s:
            count[ord(c) - ord('a')] += 1

        for i in range(26):
            for j in range(26):
                lengths[j] = (lengths[j] + count[i] * poweredT[i][j]) % MOD

        return sum(lengths) % MOD

    def getTransformationMatrix(self, nums):
        T = [[0] * 26 for _ in range(26)]
        for i in range(len(nums)):
            for step in range(1, nums[i] + 1):
                T[i][(i + step) % 26] += 1
        return T

    def getIdentityMatrix(self, size):
        I = [[0] * size for _ in range(size)]
        for i in range(size):
            I[i][i] = 1
        return I

    def matrixMult(self, A, B):
        size = len(A)
        C = [[0] * size for _ in range(size)]
        for i in range(size):
            for j in range(size):
                for k in range(size):
                    C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD
        return C

    def matrixPow(self, M, n):
        if n == 0:
            return self.getIdentityMatrix(len(M))
        if n % 2 == 1:
            return self.matrixMult(M, self.matrixPow(M, n - 1))
        half = self.matrixPow(M, n // 2)
        return self.matrixMult(half, half)
```

### 🐍 Python 3: 📌✅🧠COMPLETE WALKTHROUGH 💭🚀 MATRIX EXPONENTIATION 🧩|| OPTIMIZED 🅰️✅||【C++/Py3/Java/JS】💌 — [`Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3.py`](./Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3.py)

#### 📝 Explanation

**📘 Problem Summary**

We are given a string `s` of lowercase English letters, an integer `t` representing the number of transformations, and an array `nums` of size 26. In each transformation, every character `s[i]` is replaced as follows:
- Replace `s[i]` with the next `nums[s[i] - 'a']` consecutive characters in the alphabet.
  - Example: If `s[i] = 'a'` and `nums[0] = 3`, `'a'` transforms to `"bcd"`.
  - The alphabet wraps around: If `s[i] = 'y'` and `nums[24] = 3`, `'y'` transforms to `"zab"`.
Our goal is to find the length of the resulting string after exactly `t` transformations, returned modulo `10^9 + 7`.

**Example 1** 🔍:

**INPUT** 📥:
`s = "abcyy"`, `t = 2`, `nums = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,2]`

**OUTPUT** 📤: 7

**Explanation** 💬:
- **First Transformation (t=1)**:
  - `'a'` → `'b'` (`nums[0] = 1`)
  - `'b'` → `'c'` (`nums[1] = 1`)
  - `'c'` → `'d'` (`nums[2] = 1`)
  - `'y'` → `'z'` (`nums[24] = 1`)
  - `'y'` → `'z'` (`nums[24] = 1`)
  String becomes: `"bcdzz"`
- **Second Transformation (t=2)**:
  - `'b'` → `'c'` (`nums[1] = 1`)
  - `'c'` → `'d'` (`nums[2] = 1`)
  - `'d'` → `'e'` (`nums[3] = 1`)
  - `'z'` → `"ab"` (`nums[25] = 2`)
  - `'z'` → `"ab"` (`nums[25] = 2`)
  String becomes: `"cdeabab"`
- **Final Length**: `"cdeabab"` has 7 characters.

**Example 2** 🔍:

**INPUT** 📥:
`s = "azbk"`, `t = 1`, `nums = [2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2]`

**OUTPUT** 📤: 8

**Explanation** 💬:
- **First Transformation (t=1)**:
  - `'a'` → `"bc"` (`nums[0] = 2`)
  - `'z'` → `"ab"` (`nums[25] = 2`)
  - `'b'` → `"cd"` (`nums[1] = 2`)
  - `'k'` → `"lm"` (`nums[10] = 2`)
  String becomes: `"bcabcdlm"`
- **Final Length**: `"bcabcdlm"` has 8 characters.

**Constraints** 📏:
- `1 <= s.length <= 10^5`
- `s` consists only of lowercase English letters.
- `1 <= t <= 10^9`
- `nums.length == 26`
- `1 <= nums[i] <= 25`

---

**🧠 Building the Intuition: Walkthrough Step-by-Step**

Let’s systematically break down the problem to develop an efficient solution. We’ll explore the transformation rules, identify patterns, and optimize for the large constraints on `t` and string length.

**🔍 Step 1: Understand the Transformation Rules**

Each character in the string transforms as follows in one step:
- For a character `c` (index `c - 'a'`), it is replaced by the next `nums[c - 'a']` consecutive characters in the alphabet, wrapping around if necessary.
  - Example: If `c = 'a'` and `nums[0] = 3`, `'a'` → `"bcd"`.
  - If `c = 'y'` and `nums[24] = 3`, `'y'` → `"zab"`.
We need the length of the string after `t` transformations, modulo `10^9 + 7`. The challenges are:
- The string length grows exponentially (each character can produce up to 25 characters).
- `t` can be very large (`10^9`), making direct simulation infeasible.

**Key Observations 📋**

- **Length Growth**:
  - A character `c` contributes `nums[c - 'a']` characters to the new string.
  - If the initial string has length `n`, after one transformation, the length becomes `n * nums[c - 'a']` for each character, summed up.
- **Character Propagation**:
  - A character `c` produces characters `(c+1)%26` to `(c+nums[c-'a'])%26`.
  - Each of these new characters will transform again in the next step.
- **Only Length Matters**:
  - We don’t need the actual string, just its length.
  - The length depends on how many characters of each type (`'a'` to `'z'`) exist after `t` transformations.

**🚀 Step 2: Naive Approach – Simulate Transformations**

Let’s try simulating the transformations directly:
- Start with string `s`.
- For each of the `t` transformations:
  - Build a new string by applying the rules to each character.
  - Update the string and compute its length.

**Challenges with Naive Approach ⚠️**

1. **Exponential Growth**:
   - Each character can produce up to 25 characters (`nums[i] <= 25`).
   - After `t` transformations, the length could grow to `n * (25^t)`, which is infeasible for `t <= 10^9`.
2. **Time Complexity**:
   - Building a new string each time takes `O(current length)` time.
   - With exponential growth, this approach is impractical.
3. **Space Complexity**:
   - Storing the string after each transformation is infeasible due to exponential growth.

**Insight** 💡:
Direct simulation won’t work due to the large `t` and exponential length growth. We need a way to compute the length without building the string.

**🛤️ Step 3: Reframe the Problem – Focus on Character Frequencies**

Since we only need the length, let’s track the frequency of each character (`'a'` to `'z'`) after each transformation:
- Initially, count the frequency of each character in `s`.
- In each transformation:
  - Each character `c` produces `nums[c - 'a']` new characters, ranging from `(c+1)%26` to `(c+nums[c-'a'])%26`.
  - Update the frequencies accordingly.
- The length of the string after `t` transformations is the sum of all frequencies.

**Frequency Transition 🔄**

- Let `cnt[i]` be the frequency of character `i` (`0` for `'a'`, ..., `25` for `'z'`).
- After one transformation:
  - Character `i` produces `nums[i]` characters: `(i+1)%26`, `(i+2)%26`, ..., `(i+nums[i])%26`.
  - For each character `i`, increment the frequency of these new characters by `cnt[i]`.
- Total length = sum of all `cnt[i]`.

**Challenge ⚠️**

- Simulating `t` transformations directly still takes `O(t * 26)` operations per character, leading to `O(t * 26 * 26)` total time per transformation cycle, which is too slow for `t <= 10^9`.
- We need a faster way to compute the frequencies after `t` transformations.

**🧩 Step 4: Model as a Linear Transformation – Use a Transition Matrix**

Notice that the frequency update is a linear transformation:
- Let `cnt` be a vector of size 26, where `cnt[i]` is the frequency of character `i`.
- Each transformation can be represented as a matrix `transition[26][26]`, where `transition[i][j]` is the number of character `j` produced by one character `i`.
- For each character `i`:
  - It produces `nums[i]` characters: `(i+1)%26` to `(i+nums[i])%26`.
  - So, `transition[i][(i+j)%26] = 1` for `j` from 1 to `nums[i]`.
- After one transformation, the new frequency vector is `cnt * transition`.

**Matrix Representation 📊**

- `transition[i][j]`: Number of character `j` produced by one character `i`.
- For character `i`, set `transition[i][(i+j)%26] = 1` for `j = 1 to nums[i]`.
- New frequencies after one transformation:
  - `new_cnt[j] = Σ (cnt[i] * transition[i][j])` for all `i`.

**Key Insight 💡**

- Applying one transformation is equivalent to multiplying the frequency vector by the transition matrix.
- Applying `t` transformations is equivalent to multiplying by the matrix `t` times, i.e., `cnt * (transition^t)`.

**⚙️ Step 5: Optimize with Matrix Exponentiation**

Since `t` can be up to `10^9`, computing `transition^t` by multiplying the matrix `t` times is too slow (`O(t * 26^3)`). We can use **matrix exponentiation** to compute `transition^t` efficiently:
- Matrix exponentiation uses the fact that `mat^(2k) = (mat^k) * (mat^k)`.
- We can compute `transition^t` in `O(log t)` matrix multiplications.
- Each matrix multiplication (for 26x26 matrices) takes `O(26^3)` time.
- Total time for `transition^t` is `O(26^3 * log t)`.

**Steps 🔄**

1. Build the transition matrix based on `nums`.
2. Compute `transition^t` using matrix exponentiation.
3. Multiply the initial frequency vector by `transition^t` to get the final frequencies.
4. Sum the frequencies to get the total length.

**🔄 Step 6: Handle Large Numbers with Modulo**

Since the frequencies and length can grow exponentially, we need to apply modulo `10^9 + 7` at each step:
- During matrix multiplication, compute each element modulo `MOD`.
- When summing frequencies, compute the sum modulo `MOD`.
- Ensure all intermediate calculations use `long long` to avoid overflow before applying modulo.

**🏁 Step 7: Finalize the Approach**

- Build the transition matrix based on `nums`.
- Use matrix exponentiation to compute `transition^t`.
- Compute the initial frequency vector from `s`.
- Multiply the frequency vector by `transition^t` to get the final frequencies.
- Sum the frequencies to get the total length, modulo `10^9 + 7`.

---

**🧩 Detailed Approach**

**🛠️ Step 1: Initialize Data Structures**

- **Transition Matrix** 📊:
  - `transition[26][26]`: For each character `i`, set `transition[i][(i+j)%26] = 1` for `j` from 1 to `nums[i]`.
- **Frequency Vector** 📏:
  - `cnt[26]`: Count of each character in the initial string `s`.
- **Modulo Constant** 🔢:
  - `MOD = 10^9 + 7` to handle large results.

**🚀 Step 2: Matrix Exponentiation**

- **Matrix Multiplication**:
  - For two 26x26 matrices `a` and `b`, compute `res[i][j] = Σ (a[i][k] * b[k][j]) % MOD`.
  - Time: `O(26^3)`.
- **Matrix Power**:
  - Compute `transition^t` using fast exponentiation.
  - If `t` is odd, multiply the result by `transition`.
  - Square the matrix in each step.
  - Time: `O(26^3 * log t)`.

**🔄 Step 3: Compute Final Frequencies**

- Multiply the initial `cnt` vector by `transition^t`:
  - `new_cnt[j] = Σ (cnt[i] * transition^t[i][j]) % MOD`.
- Time: `O(26^2)`.

**🛑 Step 4: Compute the Total Length**

- Sum all values in `new_cnt` to get the total length, modulo `MOD`.
- Time: `O(26)`.

**Edge Cases 🔍**

- **Single Character**: If `s` has length 1, the approach still works.
- **Large t**: Matrix exponentiation handles `t <= 10^9` efficiently.
- **All nums[i] = 1**: The transformation becomes a simple shift, but the approach generalizes.

---

**🖼️ Canvas Visualization**

**⏱️ Complexity**

**Time Complexity ⏳: `O(|s| + 26^3 * log t)`**

**Initialization 🧩:** Compute cnt in `O(|s|)` time.
**Matrix Exponentiation 🔄:** `O(26^3 * log t)` for computing `transition^t`.
**Final Multiplication 📍:** `O(26^2)` to compute new frequencies.
**Total 📊:** `O(|s| + 26^3 * log t)`.

**Space Complexity 💾: `O(26^2)`**

**Transition Matrix 📈:** `O(26^2)` space.
**Frequency Vectors 📍:** `O(26)` space.

**💻 Code Implementation**

---
**✅ Example Walkthrough**

---

**🛠️ Deep Workaround Thinking Process**

**🔍 Initial Exploration**

**Naive Simulation 🤔:**
Simulate each transformation by building the new string?
Fails because the string length grows exponentially `(25^t)`, infeasible for `t <= 10^9`.

**Character Tracking 🔄:**
Track each character’s evolution over `t` steps?
Complex due to wrapping alphabet and large `t`.

**Length Focus 🗺️:**
Focus on character frequencies to compute length?
Promising, as we can compute the length via frequencies.

**Matrix Approach 🌟:**
Model transformations as a linear system using a transition matrix?
Efficient, as we can use matrix exponentiation for large `t`.

**🔧 Refining the Logic**

**Transition Matrix 🧩:**
Build a matrix where transition[i][j] is the number of j produced by i. Captures the transformation rules accurately.

**Matrix Exponentiation 🏁:**
Use fast exponentiation to compute transition^t in O(log t) steps.Handles large t efficiently.

**Modulo Handling ⏳:**
Apply MOD at each step to manage large numbers.Ensures the result fits within constraints.

**Frequency Summation 📈:**
Multiply initial frequencies by transition^t to get final frequencies.Sum to get the length, avoiding string construction.

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-ii/solutions/6742692/)_

```python
class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach3:
    def lengthAfterTransformations(self, s: str, t: int, nums: List[int]) -> int:
        MOD = 10**9 + 7

        # Initialize the transition matrix
        transition = [[0] * 26 for _ in range(26)]
        for c in range(26):
            num = nums[c]
            for j in range(1, num + 1):
                next_char = (c + j) % 26
                transition[c][next_char] += 1

        # Matrix multiplication
        def multiply(a, b):
            res = [[0] * 26 for _ in range(26)]
            for i in range(26):
                for k in range(26):
                    if a[i][k] == 0:
                        continue
                    for j in range(26):
                        res[i][j] = (res[i][j] + a[i][k] * b[k][j]) % MOD
            return res

        # Matrix exponentiation
        def matrix_pow(mat, power):
            result = [[1 if i == j else 0 for j in range(26)] for i in range(26)]
            while power > 0:
                if power % 2 == 1:
                    result = multiply(result, mat)
                mat = multiply(mat, mat)
                power //= 2
            return result

        # Compute transition^t
        mat_pow = matrix_pow(transition, t)

        # Initialize the count vector
        cnt = [0] * 26
        for c in s:
            cnt[ord(c) - ord('a')] += 1

        # Multiply the count vector by the matrix^t
        new_cnt = [0] * 26
        for i in range(26):
            for j in range(26):
                new_cnt[j] = (new_cnt[j] + cnt[i] * mat_pow[i][j]) % MOD

        # Sum all the counts
        total = 0
        for x in new_cnt:
            total = (total + x) % MOD
        return total
```
