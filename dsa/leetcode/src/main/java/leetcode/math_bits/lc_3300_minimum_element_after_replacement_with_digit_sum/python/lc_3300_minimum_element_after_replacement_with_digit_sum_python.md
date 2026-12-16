[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3300 — Minimum Element After Replacement With Digit Sum (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

You replace each element in `nums` with the **sum** of its digits.

Return the **minimum** element in `nums` after all replacements.

**Example 1:**

**Input:** nums = [10,12,13,14]

**Output:** 1

**Explanation:**

`nums` becomes `[1, 3, 4, 5]` after all replacements, with minimum element 1.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 1

**Explanation:**

`nums` becomes `[1, 2, 3, 4]` after all replacements, with minimum element 1.

**Example 3:**

**Input:** nums = [999,19,199]

**Output:** 10

**Explanation:**

`nums` becomes `[27, 10, 19]` after all replacements, with minimum element 10.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1_test.py) · [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2_test.py) · [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1.py`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1.py)

```python
class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1:
    def minElement(self, nums: List[int]) -> int:
        ans = 37
        for num in nums:
            dig = 0
            while num > 0:
                dig += num % 10
                num //= 10
            ans = min(ans, dig)
        return ans
```

### 🐍 Python 2: 🔥 NARUTO BEATS 100% VIDEO | SEE IT IN ACTION 🔥 — [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2.py`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2.py)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)

---

**⚔️ [Naruto Analogy](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)**

> Skip if not interested‼️

[](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)

**[Naruto's Chakra Number Training](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum) 🔥**

<details>
<summary> 👈 Tap to open </summary>

<br>

Tsunade gives Naruto a strange training challenge.

Every ninja scroll has a huge number written on it:

Naruto asks:

> “What am I supposed to do with these numbers? 😭”

Tsunade replies:

> “Break every number into individual digits.”
>
> “Then combine the digits.”

Example:

Naruto:

> “OHHHH so like chakra pieces!”

Then:

And:

Now Kakashi asks:

> “Among all transformed values…”
>
> “Which one is the SMALLEST?”

Naruto checks:

Smallest:

Naruto proudly screams:

> “THE TINY NUMBER WINS DATTEBAYO 🔥”

</details>

---

**[What Are We Actually Doing?](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

For every number:

Then:

Goal:

---

**[Key Insight](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

To extract digits:

To remove the last digit:

This lets us process numbers like:

while collecting:

---

**[Pattern](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

| Signal                         | Technique             |
| ------------------------------ | --------------------- |
| Transform every element        | Element Processing    |
| Repeated digit extraction      | Math Simulation       |
| Need smallest final value      | Running Minimum       |
| Independent element operations | Single Pass Traversal |

Pattern →

---

**[Visual Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)**

> [SEE IT IN ACTION‼️](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)

Processing:

Current minimum:

---

New minimum:

---

Minimum stays:

Final answer:

---

**[Why Running Minimum?](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

Instead of storing all digit sums:

we immediately compare while scanning.

Using:

saves memory and keeps the solution clean.

---

**[Code](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

---

**[Complexity](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

| Metric | Value               |
| ------ | ------------------- |
| Time   | **O(n × log₁₀(M))** |
| Space  | **O(1)**            |

---

**[Recap](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

Core idea:

Then:

Digit extraction trick:

Pattern:

---

| ------------------------------------------------------------------------------------------------------------------------------------- |                                                                                                                           |

_Explanation source: [original post](https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/solutions/8299815/)_

```python
class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2:
    def minElement(self, nums: list[int]) -> int:
        min_val = float('inf')

        for num in nums:
            current_sum = 0

            while num > 0:
                current_sum += num % 10
                num //= 10

            min_val = min(min_val, current_sum)

        return min_val
```

### 🐍 Python 3: Python3 || 2 lines, map  || — [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3.py`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3.py)

#### 📝 Explanation

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*M*), in which *N* ~ the number of digits in the maximum of `nums`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/solutions/5844573/)_

```python
class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3:
    def minElement(self, nums: List[int]) -> int:

        add_digits = lambda num: sum(int(x) for x in str(num))

        return min(map(add_digits, nums))
```
