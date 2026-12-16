[← Back to Strings](../../README.md)

# 🧩 #3442 — Maximum Difference Between Even and Odd Frequency I (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters.

Your task is to find the **maximum** difference `diff = freq(a_1) - freq(a_2)` between the frequency of characters `a_1` and `a_2` in the string such that:

  * `a_1` has an **odd frequency** in the string.
  * `a_2` has an **even frequency** in the string.



Return this **maximum** difference.

**Example 1:**

**Input:** s = "aaaaabbc"

**Output:** 3

**Explanation:**

  * The character `'a'` has an **odd frequency** of `5`, and `'b'` has an **even frequency** of `2`.
  * The maximum difference is `5 - 2 = 3`.



**Example 2:**

**Input:** s = "abcabcab"

**Output:** 1

**Explanation:**

  * The character `'a'` has an **odd frequency** of `3`, and `'c'` has an **even frequency** of 2.
  * The maximum difference is `3 - 2 = 1`.



**Constraints:**

  * `3 <= s.length <= 100`
  * `s` consists only of lowercase English letters.
  * `s` contains at least one character with an odd frequency and one with an even frequency.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1_test.py`](../../../../../../test/python/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1_test.py) · [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2_test.py`](../../../../../../test/python/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2_test.py) · [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3_test.py`](../../../../../../test/python/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1.py`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1.py)

```python
class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1:
    def maxDifference(self, s: str) -> int:
        c = Counter(s)
        maxOdd = max(x for x in c.values() if x % 2 == 1)
        minEven = min(x for x in c.values() if x % 2 == 0)
        return maxOdd - minEven
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2.py`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2.py)

#### 📝 Explanation

----
-----

---

**Intuition**

The task involves finding the maximum difference between the frequency of a character with the highest **odd** frequency and the **smallest non-zero even** frequency in a string. The goal is to iterate through the characters in the string, count their frequencies, and analyze them based on parity. This is helpful in problems where character parity plays a role in operations like palindromes or string rearrangements.

**Approach**

1. Initialize a frequency array `freq` of size 26 to store the frequency of each lowercase alphabet character.
2. Traverse the string and increment the count in `freq` for each character.
3. Initialize two variables:

   * `odd` to track the **maximum** odd frequency.
   * `even` to track the **minimum** non-zero even frequency, initialized with the string length.
4. Iterate over the frequency array:

   * If the frequency is **odd**, update `odd` to the maximum of its current value and the frequency.
   * If the frequency is **even** and not zero, update `even` to the minimum of its current value and the frequency.
5. Return `odd - even` as the result.

**Complexity**

* **Time complexity:**
  $O(n + 26) = O(n)$

  * Counting frequencies takes $O(n)$ where $n$ is the length of the string.
  * Processing 26 characters in the frequency array takes constant time.

* **Space complexity:**
  $O(1)$

  * The frequency array is fixed at 26 elements regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/solutions/6828194/)_

```python
class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2:
    def maxDifference(self, s: str) -> int:
        from collections import Counter

        freq = Counter(s)
        odd = 0
        even = len(s)

        for count in freq.values():
            if count % 2 == 1:
                odd = max(odd, count)
            elif count != 0:
                even = min(even, count)

        return odd - even
```

### 🐍 Python 3: Very Easy Explanation Using diagrams || You might have stuck at 'tzt' || 2 Approach [Sorting & map] — [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3.py`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3.py)

#### 📝 Explanation

**Video Explanation**

**Lecture Notes**

Note : Sorting Approach discuss below in second half of this page

**Code Explanation & Intution Analogy**

Okay the solution in itself is simple if you have an idea about how to calculate the frequency of characters right !

Now, whenever term 'calculating frequency' comes you have to straight think about the
1. `hashmap` [ i.e. best to store frequency ] , or
2. we can also use `vector` if we know the fix size of elements [ in our case we have 26 size as because of their are atmax 26 character possible ]

Now if we use vector method then you must know that vector indices will represent each character i.e. `'a' -> 0`, `'b' -> 1`, ... , `'z'->25`

To Convert a char in its integer form we use formula `conv = ch - 'a'`

As we read the question our task is simple we need to return the maximum difference between a character with odd and even frequencies,
The trickiest part of this question is its *written style*, You might have tried the below code and get stuck on testcase `'tzt'` and wondering why its answer is `-1` 😆

> I also stuck here for 5 min, No wonder they say to read question carefully

Upon reading question carefully they have mentioned `max_diff = a1 - a2`, where **a1 is odd frequency** and **a2 is even frequency**

And that's why the reason code getting stuck lol 🥲
i.e. `'tzt'` => od max frq = 1, ev min frq = 2, `diff = 1 - 2 = -1`

Now we just need to have a maximum odd frequency and minimum possible even frequency as substracting maximum possible values and minimum possible value will produce max difference possible

**Complexity**

- Time complexity: `O(n)`
- Space complexity: `O(26)`

**Complexity**

- Time complexity: `O(nlogn)`
- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/solutions/6827617/)_

```python
from collections import Counter

class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3:
    def maxDifference(self, s: str) -> int:
        freq = Counter(s)
        odd_max = float('-inf')
        even_min = float('inf')

        for count in freq.values():
            if count % 2 == 1:
                odd_max = max(odd_max, count)
            else:
                even_min = min(even_min, count)

        return odd_max - even_min
```
