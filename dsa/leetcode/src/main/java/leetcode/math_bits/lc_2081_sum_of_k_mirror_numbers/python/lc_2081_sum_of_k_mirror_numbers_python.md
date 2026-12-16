[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2081 — Sum of k-Mirror Numbers (Python)

## 📖 Problem Statement

A **k-mirror number** is a **positive** integer **without leading zeros** that reads the same both forward and backward in base-10 **as well as** in base-k.

  * For example, `9` is a 2-mirror number. The representation of `9` in base-10 and base-2 are `9` and `1001` respectively, which read the same both forward and backward.
  * On the contrary, `4` is not a 2-mirror number. The representation of `4` in base-2 is `100`, which does not read the same both forward and backward.



Given the base `k` and the number `n`, return _the**sum** of the_ `n` _**smallest** k-mirror numbers_.

**Example 1:**
    
    
    **Input:** k = 2, n = 5
    **Output:** 25
    **Explanation:** The 5 smallest 2-mirror numbers and their representations in base-2 are listed as follows:
      base-10    base-2
        1          1
        3          11
        5          101
        7          111
        9          1001
    Their sum = 1 + 3 + 5 + 7 + 9 = 25. 
    

**Example 2:**
    
    
    **Input:** k = 3, n = 7
    **Output:** 499
    **Explanation:** The 7 smallest 3-mirror numbers are and their representations in base-3 are listed as follows:
      base-10    base-3
        1          1
        2          2
        4          11
        8          22
        121        11111
        151        12121
        212        21212
    Their sum = 1 + 2 + 4 + 8 + 121 + 151 + 212 = 499.
    

**Example 3:**
    
    
    **Input:** k = 7, n = 17
    **Output:** 20379000
    **Explanation:** The 17 smallest 7-mirror numbers are:
    1, 2, 3, 4, 5, 6, 8, 121, 171, 242, 292, 16561, 65656, 2137312, 4602064, 6597956, 6958596
    

**Constraints:**

  * `2 <= k <= 9`
  * `1 <= n <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2081_SumOfKMirrorNumbers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2081_sum_of_k_mirror_numbers/Solution2081_SumOfKMirrorNumbers_Approach1_test.py) · [`Solution2081_SumOfKMirrorNumbers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2081_sum_of_k_mirror_numbers/Solution2081_SumOfKMirrorNumbers_Approach2_test.py) · [`Solution2081_SumOfKMirrorNumbers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2081_sum_of_k_mirror_numbers/Solution2081_SumOfKMirrorNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2081_SumOfKMirrorNumbers_Approach1.py`](./Solution2081_SumOfKMirrorNumbers_Approach1.py)

```python
class Solution2081_SumOfKMirrorNumbers_Approach1:
    def kMirror(self, k: int, n: int) -> int:
        def isPalindrome(x: int) -> bool:
            digit = list()
            while x:
                digit.append(x % k)
                x //= k
            return digit == digit[::-1]

        left, cnt, ans = 1, 0, 0
        while cnt < n:
            right = left * 10
            # op = 0 indicates enumerating odd-length palindromes
            # op = 1 indicates enumerating even-length palindromes
            for op in [0, 1]:
                # enumerate i'
                for i in range(left, right):
                    if cnt == n:
                        break

                    combined = i
                    x = i // 10 if op == 0 else i
                    while x:
                        combined = combined * 10 + x % 10
                        x //= 10
                    if isPalindrome(combined):
                        cnt += 1
                        ans += combined
            left = right

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2081_SumOfKMirrorNumbers_Approach2.py`](./Solution2081_SumOfKMirrorNumbers_Approach2.py)

```python
class Solution2081_SumOfKMirrorNumbers_Approach2:

    ANS = [
        [
            1,
            3,
            5,
            7,
            9,
            33,
            99,
            313,
            585,
            717,
            7447,
            9009,
            15351,
            32223,
            39993,
            53235,
            53835,
            73737,
            585585,
            1758571,
            1934391,
            1979791,
            3129213,
            5071705,
            5259525,
            5841485,
            13500531,
            719848917,
            910373019,
            939474939,
        ],
        [
            1,
            2,
            4,
            8,
            121,
            151,
            212,
            242,
            484,
            656,
            757,
            29092,
            48884,
            74647,
            75457,
            76267,
            92929,
            93739,
            848848,
            1521251,
            2985892,
            4022204,
            4219124,
            4251524,
            4287824,
            5737375,
            7875787,
            7949497,
            27711772,
            83155138,
        ],
        [
            1,
            2,
            3,
            5,
            55,
            373,
            393,
            666,
            787,
            939,
            7997,
            53235,
            55255,
            55655,
            57675,
            506605,
            1801081,
            2215122,
            3826283,
            3866683,
            5051505,
            5226225,
            5259525,
            5297925,
            5614165,
            5679765,
            53822835,
            623010326,
            954656459,
            51717171715,
        ],
        [
            1,
            2,
            3,
            4,
            6,
            88,
            252,
            282,
            626,
            676,
            1221,
            15751,
            18881,
            10088001,
            10400401,
            27711772,
            30322303,
            47633674,
            65977956,
            808656808,
            831333138,
            831868138,
            836131638,
            836181638,
            2512882152,
            2596886952,
            2893553982,
            6761551676,
            12114741121,
            12185058121,
        ],
        [
            1,
            2,
            3,
            4,
            5,
            7,
            55,
            111,
            141,
            191,
            343,
            434,
            777,
            868,
            1441,
            7667,
            7777,
            22022,
            39893,
            74647,
            168861,
            808808,
            909909,
            1867681,
            3097903,
            4232324,
            4265624,
            4298924,
            4516154,
            4565654,
        ],
        [
            1,
            2,
            3,
            4,
            5,
            6,
            8,
            121,
            171,
            242,
            292,
            16561,
            65656,
            2137312,
            4602064,
            6597956,
            6958596,
            9470749,
            61255216,
            230474032,
            466828664,
            485494584,
            638828836,
            657494756,
            858474858,
            25699499652,
            40130703104,
            45862226854,
            61454945416,
            64454545446,
        ],
        [
            1,
            2,
            3,
            4,
            5,
            6,
            7,
            9,
            121,
            292,
            333,
            373,
            414,
            585,
            3663,
            8778,
            13131,
            13331,
            26462,
            26662,
            30103,
            30303,
            207702,
            628826,
            660066,
            1496941,
            1935391,
            1970791,
            4198914,
            55366355,
        ],
        [
            1,
            2,
            3,
            4,
            5,
            6,
            7,
            8,
            191,
            282,
            373,
            464,
            555,
            646,
            656,
            6886,
            25752,
            27472,
            42324,
            50605,
            626626,
            1540451,
            1713171,
            1721271,
            1828281,
            1877781,
            1885881,
            2401042,
            2434342,
            2442442,
        ],
    ]

    def kMirror(self, k: int, n: int) -> int:
        return sum(Solution2081_SumOfKMirrorNumbers_Approach2.ANS[k - 2][:n])
```

### 🐍 Python 3: 🔥💯Beginner Friendly | 🪜Step-by-Step | ✅Example Walkthrough | C++ | Java | Py3 | Js 🔥⚔️ — [`Solution2081_SumOfKMirrorNumbers_Approach3.py`](./Solution2081_SumOfKMirrorNumbers_Approach3.py)

#### 📝 Explanation

**Key Concepts**

1. **Palindrome Generation**:
   - `createPalindrome` generates both even-length (`odd=false`) and odd-length (`odd=true`) palindromes from a seed number.
2. **Base Conversion Check**:
   - `isPalindrome` converts a number to another base and checks if it's a palindrome.
3. **Iterative Search**:
   - `kMirror` searches for numbers that are palindromic in both base 10 and base `k`.

---

**Step-by-Step Example**

**Input:** `k = 2` (binary), `n = 3` (find 3 such numbers)

**Step 1: Initialize**

- `sum = 0`, `len = 1` (start with 1-digit seeds)

**Step 2: Generate Odd-Length Palindromes**

- **Seed `i = 1`**:
  - `createPalindrome(1, true)`:
    - Start with `num = 1` → `x = 1 / 10 = 0` (no reversal needed)
    - **Result:** `1` (palindrome "1" in base 10 and base 2: "1")
  - **Check:** `isPalindrome(1, 2)` → `true`
  - **Update:** `sum = 1`, `n = 2`

- **Seed `i = 2`**:
  - `createPalindrome(2, true)` → `2` (binary "10" → not a palindrome)
  - **Skipped.**

**Step 3: Generate Even-Length Palindromes**

- **Seed `i = 1`**:
  - `createPalindrome(1, false)`:
    - `num = 1`, `x = 1` → reverse `x` and append: `1 * 10 + 1 % 10 = 11`
    - **Result:** `11` (base 10: "11", base 2: "1011" → not a palindrome)
  - **Skipped.**

- **Seed `i = 2`**:
  - `createPalindrome(2, false)` → `22` (binary "10110" → not a palindrome)
  - **Skipped.**

**Step 4: Increase Seed Length (`len = 10`)**

- **Odd-Length Seeds (`i = 10` to `99`)**:
  - **Seed `i = 10`**:
    - `createPalindrome(10, true)`:
      - `num = 10` → `x = 1` → append reversed `x`: `10 * 10 + 1 = 101`
      - **Result:** `101` (base 10: "101", base 2: "1100101" → palindrome!)
    - **Update:** `sum = 1 + 101 = 102`, `n = 1`

  - **Seed `i = 11`**:
    - `createPalindrome(11, true)` → `111` (binary "1101111" → not a palindrome)
    - **Skipped.**

- **Even-Length Seeds (`i = 10` to `99`)**:
  - **Seed `i = 10`**:
    - `createPalindrome(10, false)` → `1001` (binary "1111101001" → not a palindrome)
    - **Skipped.**

**Step 5: Terminate (Found `n = 3` Numbers)**

- **Final Numbers:** `[1, 101, ...]` (continues until `n` reaches 0)
- **Output:** `sum = 102` (sum of first 2 numbers; third would be added similarly).

---

**Visualization**

**Palindrome Generation (Seed = 10, Odd-Length)**

**Base Conversion Check (101 in Base 2)**

---

**Algorithm Summary**

1. **Generate Palindromes**:
   - For each seed length (1-digit, 2-digits, etc.):
     - Create odd/even-length palindromes in base 10.
2. **Check Base `k`**:
   - Convert the palindrome to base `k` and verify if it remains a palindrome.
3. **Sum Valid Numbers**:
   - Add valid numbers to the sum until `n` numbers are found.

---

**Complexity**

- **Time**: O(n * d), where `d` is the average number of digits in the palindromes.
- **Space**: O(1) (no extra storage beyond variables).

**Please upvote , it will motivate me to bring out such interview simulation solutions daily**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-mirror-numbers/solutions/6874488/)_

```python
class Solution2081_SumOfKMirrorNumbers_Approach3:
    def createPalindrome(self, num: int, odd: bool) -> int:
        x = num
        if odd:
            x //= 10
        while x > 0:
            num = num * 10 + x % 10
            x //= 10
        return num

    def isPalindrome(self, num: int, base: int) -> bool:
        digits = []
        while num > 0:
            digits.append(num % base)
            num //= base
        return digits == digits[::-1]

    def kMirror(self, k: int, n: int) -> int:
        total = 0
        length = 1
        while n > 0:
            for i in range(length, length * 10):
                if n <= 0:
                    break
                p = self.createPalindrome(i, True)
                if self.isPalindrome(p, k):
                    total += p
                    n -= 1
            for i in range(length, length * 10):
                if n <= 0:
                    break
                p = self.createPalindrome(i, False)
                if self.isPalindrome(p, k):
                    total += p
                    n -= 1
            length *= 10
        return total
```
