[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3483 — Unique 3-Digit Even Numbers (Python)

## 📖 Problem Statement

You are given an array of digits called `digits`. Your task is to determine the number of **distinct** three-digit even numbers that can be formed using these digits.

**Note** : Each _copy_ of a digit can only be used **once per number** , and there may **not** be leading zeros.

**Example 1:**

**Input:** digits = [1,2,3,4]

**Output:** 12

**Explanation:** The 12 distinct 3-digit even numbers that can be formed are 124, 132, 134, 142, 214, 234, 312, 314, 324, 342, 412, and 432. Note that 222 cannot be formed because there is only 1 copy of the digit 2.

**Example 2:**

**Input:** digits = [0,2,2]

**Output:** 2

**Explanation:** The only 3-digit even numbers that can be formed are 202 and 220. Note that the digit 2 can be used twice because it appears twice in the array.

**Example 3:**

**Input:** digits = [6,6,6]

**Output:** 1

**Explanation:** Only 666 can be formed.

**Example 4:**

**Input:** digits = [1,3,5]

**Output:** 0

**Explanation:** No even 3-digit numbers can be formed.

**Constraints:**

  * `3 <= digits.length <= 10`
  * `0 <= digits[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3483_Unique3DigitEvenNumbers_Approach1_test.py`](../../../../../../test/python/arrays/lc_3483_unique_3_digit_even_numbers/Solution3483_Unique3DigitEvenNumbers_Approach1_test.py) · [`Solution3483_Unique3DigitEvenNumbers_Approach2_test.py`](../../../../../../test/python/arrays/lc_3483_unique_3_digit_even_numbers/Solution3483_Unique3DigitEvenNumbers_Approach2_test.py) · [`Solution3483_Unique3DigitEvenNumbers_Approach3_test.py`](../../../../../../test/python/arrays/lc_3483_unique_3_digit_even_numbers/Solution3483_Unique3DigitEvenNumbers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3483_Unique3DigitEvenNumbers_Approach1.py`](./Solution3483_Unique3DigitEvenNumbers_Approach1.py)

```python
class Solution3483_Unique3DigitEvenNumbers_Approach1:
    def totalNumbers(self, digits: List[int]) -> int:
        n = len(digits)
        vis = [False] * 1000
        ans = 0

        for i in range(n):
            if digits[i] == 0:
                continue
            for j in range(n):
                if j == i:
                    continue
                for k in range(n):
                    if k == i or k == j or digits[k] % 2 != 0:
                        continue
                    x = digits[i] * 100 + digits[j] * 10 + digits[k]
                    if not vis[x]:
                        vis[x] = True
                        ans += 1

        return ans
```

### 🐍 Python 2: ᯓ★ 100% Beats ⚡︎ O(1) Space • 2 Approach with Visuals ★ Less Theory • Pookie POTD! ✈︎ — [`Solution3483_Unique3DigitEvenNumbers_Approach2.py`](./Solution3483_Unique3DigitEvenNumbers_Approach2.py)

#### 📝 Explanation

***The best preparation for tomorrow is doing your best today!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

We need to form a **three-digit even number**.

So every valid number must follow these rules:

Also, **every digit copy can only be used once**.

Since `digits.length <= 10`, trying all possible choices is completely fine  we don't need anything clever to stay fast.

**⧉ Approach With Visualization!**

**Approach 1 : Try Every Index Combination**

**Step 1 : The Idea**

Choose three **positions** in the array:

We must ensure all three indexes are different:

This guarantees each copy of a digit is used at most once.

**Step 2 : Build the Number**

We only accept the number if:

**Step 3 : Why We Need a Set**

Because different index combinations may create the **same number**, we store every valid number in a set so duplicates are automatically removed.

---

**Approach 2 : Frequency Array**

**Step 1 : The Main Idea**

Instead of selecting *indexes*, count how many **copies** of every digit are available.

Now we build the number digit by digit hundreds, then tens, then units (only trying even values: 0, 2, 4, 6, 8) directly from this frequency table.

**Step 2 : Use and Restore**

Whenever we use a digit, decrease its count:

After we finish exploring that choice, restore it before moving to the next candidate:

This "use then restore" pattern (backtracking) allows a digit to be reused across different combinations, but never lets us use **more copies than actually exist** at the same time.

**Why We Don't Need a Set Here**

In this approach, we choose actual **digit values**  hundreds digit, tens digit, units digit  directly, and the frequency array prevents us from ever using a copy that isn't actually available.

Therefore, every valid three-digit number is counted **exactly once**, with no duplicates possible, and no set needed.

---
**Approach 1: Try Every Index Combination**

**Approach 2: Frequency Array**

---

**ᯓ★ Complexity**

**Approach 1 : Try Every Index Combination**

Since `n <= 10`, this is easily fast enough.

**Approach 2 : Frequency Array**

**Approach 2 is cleaner and more efficient!**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/unique-3-digit-even-numbers/solutions/8514863/)_

```python
class Solution3483_Unique3DigitEvenNumbers_Approach2:
    def totalNumbers(self, digits):
        n = len(digits)
        seen = set()

        for h in range(n):
            if digits[h] == 0:
                continue

            for t in range(n):
                if t == h:
                    continue

                for u in range(n):
                    if u == h or u == t:
                        continue

                    if digits[u] % 2 != 0:
                        continue

                    num = digits[h] * 100 + digits[t] * 10 + digits[u]
                    seen.add(num)

        return len(seen)
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3483_Unique3DigitEvenNumbers_Approach3.py`](./Solution3483_Unique3DigitEvenNumbers_Approach3.py)

#### 📝 Explanation

---

**Approach**

I first create a frequency array where `freq[d]` stores how many times digit `d` appears.

Then I choose the three digits:

1. I choose the hundreds digit from `1` to `9` because a 3-digit number cannot start with `0`.
2. I choose the tens digit from `0` to `9`.
3. I choose the ones digit only from `0, 2, 4, 6, 8` because the number must be even.
4. I temporarily consume those three digits from their frequencies.
5. If all three digits are available, I count the number.
6. I restore the frequencies before checking the next combination.

Because I iterate over the actual digit values instead of array positions, every possible number is checked exactly once. This automatically handles duplicate digits.

For example, for:

I can form:

But:

needs three copies of `2`, while I only have two.

So `202` and `220` are counted, while `222` is rejected.

I can also think of the loops like this:

For every combination, I check the frequency array. Since there are only 9 possible hundreds digits, 10 possible tens digits, and 5 possible even ones digits, the total number of combinations is only:

So I do not need any complicated data structure or permutation generation.

---

_Explanation source: [original post](https://leetcode.com/problems/unique-3-digit-even-numbers/solutions/8515196/)_

```python
class Solution3483_Unique3DigitEvenNumbers_Approach3:
    def totalNumbers(self, digits: List[int]) -> int:
        freq = [0] * 10

        for digit in digits:
            freq[digit] += 1

        answer = 0

        for first in range(1, 10):
            for second in range(10):
                for third in range(0, 10, 2):
                    if freq[first] == 0 or freq[second] == 0 or freq[third] == 0:
                        continue

                    if first == second == third and freq[first] < 3:
                        continue

                    if first == second and freq[first] < 2:
                        continue

                    if first == third and freq[first] < 2:
                        continue

                    if second == third and freq[second] < 2:
                        continue

                    answer += 1

        return answer
```
