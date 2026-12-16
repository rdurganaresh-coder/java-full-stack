[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3272 — Find the Count of Good Integers (Python)

## 📖 Problem Statement

You are given two **positive** integers `n` and `k`.

An integer `x` is called **k-palindromic** if:

  * `x` is a palindrome.
  * `x` is divisible by `k`.



An integer is called **good** if its digits can be _rearranged_ to form a **k-palindromic** integer. For example, for `k = 2`, 2020 can be rearranged to form the _k-palindromic_ integer 2002, whereas 1010 cannot be rearranged to form a _k-palindromic_ integer.

Return the count of **good** integers containing `n` digits.

**Note** that _any_ integer must **not** have leading zeros, **neither** before **nor** after rearrangement. For example, 1010 _cannot_ be rearranged to form 101.

**Example 1:**

**Input:** n = 3, k = 5

**Output:** 27

**Explanation:**

_Some_ of the good integers are:

  * 551 because it can be rearranged to form 515.
  * 525 because it is already k-palindromic.



**Example 2:**

**Input:** n = 1, k = 4

**Output:** 2

**Explanation:**

The two good integers are 4 and 8.

**Example 3:**

**Input:** n = 5, k = 6

**Output:** 2468

**Constraints:**

  * `1 <= n <= 10`
  * `1 <= k <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3272_FindTheCountOfGoodIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3272_find_the_count_of_good_integers/Solution3272_FindTheCountOfGoodIntegers_Approach1_test.py) · [`Solution3272_FindTheCountOfGoodIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3272_find_the_count_of_good_integers/Solution3272_FindTheCountOfGoodIntegers_Approach2_test.py) · [`Solution3272_FindTheCountOfGoodIntegers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3272_find_the_count_of_good_integers/Solution3272_FindTheCountOfGoodIntegers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3272_FindTheCountOfGoodIntegers_Approach1.py`](./Solution3272_FindTheCountOfGoodIntegers_Approach1.py)

```python
class Solution3272_FindTheCountOfGoodIntegers_Approach1:
    def countGoodIntegers(self, n: int, k: int) -> int:
        dictionary = set()
        base = 10 ** ((n - 1) // 2)
        skip = n & 1
        # Enumerate the number of palindrome numbers of n digits
        for i in range(base, base * 10):
            s = str(i)
            s += s[::-1][skip:]
            palindromicInteger = int(s)
            # If the current palindrome number is a k-palindromic integer
            if palindromicInteger % k == 0:
                sorted_s = "".join(sorted(s))
                dictionary.add(sorted_s)

        fac = [factorial(i) for i in range(n + 1)]
        ans = 0
        for s in dictionary:
            cnt = [0] * 10
            for c in s:
                cnt[int(c)] += 1
            # Calculate permutations and combinations
            tot = (n - cnt[0]) * fac[n - 1]
            for x in cnt:
                tot //= fac[x]
            ans += tot

        return ans
```

### 🐍 Python 2: 🔥🌀 NARUTO  VIDEO - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution3272_FindTheCountOfGoodIntegers_Approach2.py`](./Solution3272_FindTheCountOfGoodIntegers_Approach2.py)

#### 📝 Explanation

> ⏳ A lot of time and effort were carefully spent to ensure this solution is clean, detailed, and easy for all to follow! 💡✨ I hope you find it helpful! 🙌😊

**📌 Watch Full Solution on YouTube**

**🎯 This video is beginner-friendly and explains everything step-by-step with full clarity.**

---
**📝 Written Solution on LeetCode**

**👤 Assigned to: You, rookie genin of the Hidden Leaf 🌿**

📜 **Mission Brief by Kakashi-sensei**:

"Keh... I hope you're ready for today’s challenge.
This isn’t just another D-rank mission picking up trash."

👉 **You're up against:** `LeetCode 3272 – Count of Good Integers`

🎯 Given:
- `n` = number of digits
- `k` = number must be divisible by

👀 You must find how many `n`-digit numbers:
1. Can **rearrange into a palindrome**
2. Are **divisible by `k`**

---

**🧠 Shinobi Squad Plan**

👦 **Naruto:**
"Palindromes are like `121`, `1331`, `505` right?"

🧑‍🏫 **Kakashi:**
"Exactly. But only keep those divisible by `k`."

🧍‍♂️ **Sasuke:**
“You’ll need **backtracking** to form palindromes and **combinatorics** to count valid permutations.”

🧠 **Shikamaru:**
“Troublesome... but we can simplify.”

---

**⚔️ Strategy Using Backtracking + Combinatorics**

**✅ Step 1: Use **backtracking** to generate **only palindromes of length `n`**

- Try digits `0-9` symmetrically
- Avoid starting with `0`

**✅ Step 2: For each palindrome**

- Check divisibility by `k`

**✅ Step 3: Count permutations of its digits using **combinatorics**

- Use `n! / (freq[d1]! * freq[d2]! * ...)`
- Subtract those that start with `0`

**✅ Step 4: Add them to the final answer**

---

**🧪 Example: `n = 3`, `k = 5`**

| Number | Palindrome? | %k==0? | Keep? |
|--------|-------------|--------|-------|
| 121    | ✅           | ❌      | ❌    |
| 151    | ✅           | ✅      | ✅    |
| 505    | ✅           | ✅      | ✅    |

🔁 `505` → Digits: `5`, `0`, `5`
📊 Freq: 5 → 2, 0 → 1
🔢 Perms = `3! / (2! * 1!) = 3`
❌ Remove `055` (starts with 0)
✅ Valid: `505`, `550`

✅ Count = **2**

---

**🧪 Let’s Summon Code🍥🔥**

**🧮 Complexity Analysis Table**

| Metric                   | Value                        | Reason / Description                         | 🧠 Naruto Reaction |
|--------------------------|------------------------------|-----------------------------------------------|--------------------|
| Time Complexity          | `O(9^(n/2) * n)`             | Generating palindromes recursively (half digits) + checking divisibility | 😵 "That’s a LOT of numbers..." |
| Space Complexity         | `O(1)` (excluding output)     | Constant space for freq counts (fixed size 10) | 🧘 "At least memory’s safe..." |
| Frequency Set Size       | ≤ 10^n                       | Based on digit frequency combinations         | 😳 "This grows fast!"         |
| Invalid Perm Removal     | `O(n)` per freq              | Check if first digit is 0 using math          | 😅 "Almost forgot about 0s!"  |

---

**🎬 Summary**

**Kakashi-sensei:** "You’ve learned how to use **strategy over brute force**, how to count **combinations**, and avoid pitfalls like **leading zeros**.
Well done, Genin... but this is just the beginning."

**Naruto:** - “Man, that was tougher than a Rasengan without chakra control… But we did it!”

---

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

**PLEASE UPVOTE 🌀👍🏻🍜**

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-good-integers/solutions/6641380/)_

```python
class Solution3272_FindTheCountOfGoodIntegers_Approach2:
    def factorial(self, number):
        chakra = 1
        for i in range(1, number + 1):
            chakra *= i
        return chakra

    def generatePalindromes(self, cloneID, index, validPalindromes, k):
        if index >= (len(cloneID) + 1) // 2:
            if int(cloneID) % k == 0:
                validPalindromes.append(cloneID)
            return

        if index != 0:
            temp = cloneID
            temp = temp[:index] + '0' + temp[index+1:]
            temp = temp[:len(temp) - index - 1] + '0' + temp[len(temp) - index:]
            self.generatePalindromes(temp, index + 1, validPalindromes, k)

        for digit in range(1, 10):
            temp = cloneID
            temp = temp[:index] + str(digit) + temp[index+1:]
            temp = temp[:len(temp) - index - 1] + str(digit) + temp[len(temp) - index:]
            self.generatePalindromes(temp, index + 1, validPalindromes, k)

    def countGoodIntegers(self, n, k):
        validPalindromes = []
        baseForm = "0" * n
        self.generatePalindromes(baseForm, 0, validPalindromes, k)

        chakraPatterns = set()

        for shadowClone in validPalindromes:
            frequency = ['0'] * 10
            for chakra in shadowClone:
                idx = int(chakra)
                if frequency[idx] == '9':
                    frequency[idx] = 'A'  # beyond 9 digits (special case)
                else:
                    frequency[idx] = str(int(frequency[idx]) + 1)
            chakraPatterns.add(''.join(frequency))

        basePermutations = self.factorial(n)
        totalCount = 0

        for pattern in chakraPatterns:
            permutation = basePermutations
            for freq in pattern:
                divisor = 10 if freq == 'A' else int(freq)
                permutation //= self.factorial(divisor)

            if pattern[0] != '0':
                zeroCount = int(pattern[0]) - 1
                zeroRestrictedPerm = self.factorial(n - 1)
                for freq in pattern[1:]:
                    divisor = 10 if freq == 'A' else int(freq)
                    zeroRestrictedPerm //= self.factorial(divisor)
                zeroRestrictedPerm //= self.factorial(zeroCount)
                permutation -= zeroRestrictedPerm

            totalCount += permutation

        return int(totalCount)
```

### 🐍 Python 3: ✅ Python | easy solution uwu — [`Solution3272_FindTheCountOfGoodIntegers_Approach3.py`](./Solution3272_FindTheCountOfGoodIntegers_Approach3.py)

```python
from collections import Counter
from math import factorial
from itertools import product

class Solution3272_FindTheCountOfGoodIntegers_Approach3:
    def countGoodIntegers(self, num_digits: int, divisor: int) -> int:
        valid_digit_frequencies = set()

        def frequency_to_tuple(freq_dict):
            return tuple(freq_dict.get(str(digit), 0) for digit in range(10))

        def construct_palindrome(left_half, middle_digit=""):
            return "".join(left_half) + middle_digit + "".join(reversed(left_half))

        if num_digits == 1:
            for single_digit in range(1, 10):
                if single_digit % divisor == 0:
                    valid_digit_frequencies.add(frequency_to_tuple(Counter(str(single_digit))))
        else:
            half_length = num_digits // 2
            all_digits = '0123456789'

            left_half_combinations = product(all_digits, repeat=half_length)

            if num_digits % 2 == 0:
                for left_half in left_half_combinations:
                    if left_half[0] == '0':
                        continue  
                    palindrome_str = construct_palindrome(left_half)
                    palindrome_value = int(palindrome_str)
                    if palindrome_value % divisor == 0:
                        valid_digit_frequencies.add(frequency_to_tuple(Counter(palindrome_str)))
            else:

                for left_half in left_half_combinations:
                    if left_half[0] == '0':
                        continue 
                    for middle_digit in all_digits:
                        palindrome_str = construct_palindrome(left_half, middle_digit)
                        palindrome_value = int(palindrome_str)
                        if palindrome_value % divisor == 0:
                            valid_digit_frequencies.add(frequency_to_tuple(Counter(palindrome_str)))


        total_valid_permutations = 0
        for freq_tuple in valid_digit_frequencies:
            digit_counts = list(freq_tuple)


            total_permutations = factorial(num_digits)
            for count in digit_counts:
                total_permutations //= factorial(count)

            invalid_permutations = 0
            if digit_counts[0] > 0:
                remaining_counts = digit_counts.copy()
                remaining_counts[0] -= 1
                invalid_permutations = factorial(num_digits - 1)
                for count in remaining_counts:
                    invalid_permutations //= factorial(count)

            valid_permutations = total_permutations - invalid_permutations
            total_valid_permutations += valid_permutations

        return total_valid_permutations
```
