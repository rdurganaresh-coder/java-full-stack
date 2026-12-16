[← Back to Dynamic Programming](../../README.md)

# 🧩 #2999 — Count the Number of Powerful Integers (Python)

## 📖 Problem Statement

You are given three integers `start`, `finish`, and `limit`. You are also given a **0-indexed** string `s` representing a **positive** integer.

A **positive** integer `x` is called **powerful** if it ends with `s` (in other words, `s` is a **suffix** of `x`) and each digit in `x` is at most `limit`.

Return _the**total** number of powerful integers in the range_ `[start..finish]`.

A string `x` is a suffix of a string `y` if and only if `x` is a substring of `y` that starts from some index (**including**`0`) in `y` and extends to the index `y.length - 1`. For example, `25` is a suffix of `5125` whereas `512` is not.

**Example 1:**
    
    
    **Input:** start = 1, finish = 6000, limit = 4, s = "124"
    **Output:** 5
    **Explanation:** The powerful integers in the range [1..6000] are 124, 1124, 2124, 3124, and, 4124. All these integers have each digit <= 4, and "124" as a suffix. Note that 5124 is not a powerful integer because the first digit is 5 which is greater than 4.
    It can be shown that there are only 5 powerful integers in this range.
    

**Example 2:**
    
    
    **Input:** start = 15, finish = 215, limit = 6, s = "10"
    **Output:** 2
    **Explanation:** The powerful integers in the range [15..215] are 110 and 210. All these integers have each digit <= 6, and "10" as a suffix.
    It can be shown that there are only 2 powerful integers in this range.
    

**Example 3:**
    
    
    **Input:** start = 1000, finish = 2000, limit = 4, s = "3000"
    **Output:** 0
    **Explanation:** All integers in the range [1000..2000] are smaller than 3000, hence "3000" cannot be a suffix of any integer in this range.
    

**Constraints:**

  * `1 <= start <= finish <= 10^15`
  * `1 <= limit <= 9`
  * `1 <= s.length <= floor(log_10(finish)) + 1`
  * `s` only consists of numeric digits which are at most `limit`.
  * `s` does not have leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach1_test.py`](../../../../../../test/python/dp/lc_2999_count_the_number_of_powerful_integers/Solution2999_CountTheNumberOfPowerfulIntegers_Approach1_test.py) · [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach2_test.py`](../../../../../../test/python/dp/lc_2999_count_the_number_of_powerful_integers/Solution2999_CountTheNumberOfPowerfulIntegers_Approach2_test.py) · [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach3_test.py`](../../../../../../test/python/dp/lc_2999_count_the_number_of_powerful_integers/Solution2999_CountTheNumberOfPowerfulIntegers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach1.py`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach1.py)

```python
class Solution2999_CountTheNumberOfPowerfulIntegers_Approach1:
    def numberOfPowerfulInt(
        self, start: int, finish: int, limit: int, s: str
    ) -> int:
        low = str(start)
        high = str(finish)
        n = len(high)
        low = low.zfill(n)  # align digits
        pre_len = n - len(s)  # prefix length

        @cache
        def dfs(i, limit_low, limit_high):
            # recursive boundary
            if i == n:
                return 1
            lo = int(low[i]) if limit_low else 0
            hi = int(high[i]) if limit_high else 9
            res = 0
            if i < pre_len:
                for digit in range(lo, min(hi, limit) + 1):
                    res += dfs(
                        i + 1,
                        limit_low and digit == lo,
                        limit_high and digit == hi,
                    )
            else:
                x = int(s[i - pre_len])
                if lo <= x <= min(hi, limit):
                    res = dfs(
                        i + 1, limit_low and x == lo, limit_high and x == hi
                    )

            return res

        return dfs(0, True, True)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach2.py`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach2.py)

```python
class Solution2999_CountTheNumberOfPowerfulIntegers_Approach2:
    def numberOfPowerfulInt(
        self, start: int, finish: int, limit: int, s: str
    ) -> int:
        start_ = str(start - 1)
        finish_ = str(finish)
        return self.calculate(finish_, s, limit) - self.calculate(
            start_, s, limit
        )

    def calculate(self, x: str, s: str, limit: int) -> int:
        if len(x) < len(s):
            return 0
        if len(x) == len(s):
            return 1 if x >= s else 0

        suffix = x[len(x) - len(s) :]
        count = 0
        pre_len = len(x) - len(s)

        for i in range(pre_len):
            if limit < int(x[i]):
                count += (limit + 1) ** (pre_len - i)
                return count
            count += int(x[i]) * (limit + 1) ** (pre_len - 1 - i)

        if suffix >= s:
            count += 1

        return count
```

### 🐍 Python 3: 🔥NARUTO VIDEO 🌀: STEP BY STEP SIMPLE EXPLANATION🧠 — [`Solution2999_CountTheNumberOfPowerfulIntegers_Approach3.py`](./Solution2999_CountTheNumberOfPowerfulIntegers_Approach3.py)

#### 📝 Explanation

**EASIEST FUN EXPLANATION EVER !!!**

**🍥 Mission Name**

**"Find the Powerful Shinobi Numbers (Suffix Chakra Restraint Scroll)"**

---

**🗺️ Mission Scroll (a.k.a. The Strategy)**

**Mission Objective:**
Find all numbers between `start` and `finish` that:
1. End with a specific suffix `s` (like having a clan symbol at the end 🌀),
2. Every digit in the number is ≤ `limit` (chakra control level),
3. Return how many such shinobi numbers exist.

We'll use a **two-phase plan**, like how Naruto first powers up his Rasengan, then releases it.

---

**⚔️ Shikamaru's Strategy Log**

“Troublesome… but here’s the simplest way to handle it.”

- Break the number into two parts:
  1. **Prefix Chakra Control** – digits before the suffix `s`.
  2. **Suffix Validation** – check if the number ends with the clan symbol `s`.

- Convert `finish` and `start - 1` into strings (our chakra flow),
- Count how many numbers up to `finish` are valid,
- Subtract how many are valid up to `start - 1`.

---

**Let’s break it down Naruto-style with a **real example** before diving into the code. Think of this as **Kakashi-sensei** walking us through a secret mission step by step! 🐺⚔️**

🎯 **Problem Recap (Mission Goal):**
We are given:

- `start = 123`
- `finish = 789`
- `limit = 5`
- `s = "34"`

✅ We need to count how many numbers in the range **[123, 789]**:

- All digits ≤ 5 (chakra control limit ⚡)
- Ends with `"34"` (suffix match)

---

🧠 **Step-by-Step Example Walkthrough:**
We'll use the method:

Which calls:

---

🔎 **Step 1: `countPowerful(789, 5, "34")`**

- `val = 789`
- `valStr = "789"`
- Suffix = `"34"` (length = 2)
- Prefix length = `3 - 2 = 1` → we need to generate **1-digit prefixes** using digits ≤ 5

✅ Valid prefixes = `0, 1, 2, 3, 4, 5`
👉 Combine with `"34"` → `034, 134, ..., 534`

Let’s check them:

| Prefix | Full Number | ≤ 789? | Chakra Limit | Range Valid? |
|--------|-------------|--------|--------------|--------------|
| 0      | 034 (→ 34)  | ✅     | ✅           | ❌ (34 < 123) |
| 1      | 134         | ✅     | ✅           | ✅            |
| 2      | 234         | ✅     | ✅           | ✅            |
| 3      | 334         | ✅     | ✅           | ✅            |
| 4      | 434         | ✅     | ✅           | ✅            |
| 5      | 534         | ✅     | ✅           | ✅            |

➡️ `countPowerful(789, 5, "34") = 6` (includes `034`)

---

🔎 **Step 2: `countPowerful(122, 5, "34")`**

- `val = 122`
- We again form: `034, 134, 234, ..., 534`

Now, check which ones are **≤ 122**:

✅ Only `034` (aka `34`) fits
❌ But `34 < 123`, so it’s **not in our desired range**

➡️ `countPowerful(122, 5, "34") = 1`, but it won’t count toward the final answer.

---

🧮 **Final Calculation:**

📌 **Final Answer: 5**

---

**📝 Summary (Naruto-style)**

> Imagine the Hokage says: “Only shinobi whose **chakra level** is ≤ 5 and who wear the **‘34’ clan symbol** at the end are allowed.”

- You go scouting from 1 to 789 → find 6 potential ninjas (034 to 534)
- You remove anyone born before 123 (start of our search) → only 5 remain

Those 5? They’re your powerful shinobi.

**💻 Code of the Hidden Java Village (with Chakra-Based Variables)**

---

**🧠 Chakra Complexity Breakdown (Nara-style Analysis)**

| Phase | Chakra Cost |
|-------|-------------|
| Time  | `O(N)` where N = digits in finish |
| Space | `O(N)` for the scroll (DP table) |

---

**🎙️ Naruto-Style Final Words**

> “Just like a shinobi who knows their limits but never backs down…
> These numbers stay within chakra bounds, hold onto their clan's suffix,
> and rise up in the range to shine as **Powerful Integers**.”

**PLEASE UPVOTE 👍🏻**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-powerful-integers/solutions/6634808/)_

```python
class Solution2999_CountTheNumberOfPowerfulIntegers_Approach3:
    def numberOfPowerfulInt(self, start: int, finish: int, limit: int, s: str) -> int:
        def count(val: int) -> int:
            chakra = str(val)  # Chakra flow string
            n = len(chakra) - len(s)  # How much room left for chakra prefix

            if n < 0:
                return 0  # Not enough space to include suffix

            # dp[i][tight] = number of valid chakra flows from index i
            dp = [[0] * 2 for _ in range(n + 1)]

            # Base case: formed entire prefix, check suffix compatibility
            dp[n][0] = 1
            dp[n][1] = int(chakra[n:] >= s)

            # Fill DP table from back to front
            for i in range(n - 1, -1, -1):
                digit = int(chakra[i])

                # Not tight → any digit from 0 to limit
                dp[i][0] = (limit + 1) * dp[i + 1][0]

                # Tight case → we must respect current digit
                if digit <= limit:
                    dp[i][1] = digit * dp[i + 1][0] + dp[i + 1][1]
                else:
                    dp[i][1] = (limit + 1) * dp[i + 1][0]

            return dp[0][1]

        return count(finish) - count(start - 1)
```
