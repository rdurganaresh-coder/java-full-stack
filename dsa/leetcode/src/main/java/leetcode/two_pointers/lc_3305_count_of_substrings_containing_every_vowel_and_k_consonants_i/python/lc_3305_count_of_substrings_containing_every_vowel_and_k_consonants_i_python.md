[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3305 — Count of Substrings Containing Every Vowel and K Consonants I (Python)

## 📖 Problem Statement

You are given a string `word` and a **non-negative** integer `k`.

Return the total number of substrings of `word` that contain every vowel (`'a'`, `'e'`, `'i'`, `'o'`, and `'u'`) **at least** once and **exactly** `k` consonants.

**Example 1:**

**Input:** word = "aeioqq", k = 1

**Output:** 0

**Explanation:**

There is no substring with every vowel.

**Example 2:**

**Input:** word = "aeiou", k = 0

**Output:** 1

**Explanation:**

The only substring with every vowel and zero consonants is `word[0..4]`, which is `"aeiou"`.

**Example 3:**

**Input:** word = "ieaouqqieaouqq", k = 1

**Output:** 3

**Explanation:**

The substrings with every vowel and one consonant are:

  * `word[0..5]`, which is `"ieaouq"`.
  * `word[6..11]`, which is `"qieaou"`.
  * `word[7..12]`, which is `"ieaouq"`.



**Constraints:**

  * `5 <= word.length <= 250`
  * `word` consists only of lowercase English letters.
  * `0 <= k <= word.length - 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3305_count_of_substrings_containing_every_vowel_and_k_consonants_i/Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach1_test.py) · [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3305_count_of_substrings_containing_every_vowel_and_k_consonants_i/Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach2_test.py) · [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3305_count_of_substrings_containing_every_vowel_and_k_consonants_i/Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach3_test.py)

### 🐍 Python 1: Straight Forward Sliding window (3305 , 3306) — [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach1.py`](./Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach1.py)

#### 📝 Explanation

**Approach**

- Two-Pointer and Sliding Window Technique: Use two pointers, l_left and l_right, to create a sliding window that maintains the number of consonants and checks if all vowels are present.
- Dictionary for Vowel Count: Maintain a dictionary map to count the number of each vowel in the current window.
- Count Consonants: Keep track of the number of consonants in the window using the variable cons_count.
- Move r Pointer to Expand the Window: As we move the r pointer to the right, add vowels to the map and increment cons_count for consonants.
- Adjust Window Using l_right: When the number of consonants exceeds k, move l_right to the right until cons_count is equal to k again at this point it is stored in l_left (because its actually l_left). Now extra vowels at the left end are removed from map l_right is moved further.
- Check Valid Substring: Once cons_count == k and all vowels are present (len(map) == 5), add the number of valid substrings between l_left and l_right to the result.
- Output the Final Count: The final answer will be the number of such valid substrings found.

_Explanation source: [original post](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/solutions/5847569/)_

```python
class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach1:
    def countOfSubstrings(self, w: str, k: int) -> int:
        n = len(w)
        cons_count = 0 # count of constants
        ans = 0

        vowels = ("a", "e", "i", "o", "u")
        map = defaultdict(int)

        l_right = 0
        l_left = 0
        for r in range(n):

            if w[r] in vowels:
                map[w[r]] += 1
            else:
                cons_count += 1

            while cons_count > k and l_right < r:# lets make cons_count ==k
                if w[l_right] in vowels:
                    map[w[l_right]] -= 1
                    if map[w[l_right]] == 0:
                        del map[w[l_right]]

                else:
                    cons_count -= 1
                l_right += 1
                l_left = l_right # l_left is extreme left at which cons_count==k

            # even if cons_count==k , some vowels at left side can be removed 
            # l_right is extreme right at which cons_count==k 
            while cons_count == k and l_right < r:
                if w[l_right] in vowels:
                    if map[w[l_right]] - 1 > 0:
                        map[w[l_right]] -= 1
                        l_right += 1
                    else:
                        break
                else:
                    break

            if len(map) == 5 and cons_count == k:
                ans += (l_right - l_left + 1)  # number sub strings between l_right , l_left

        return ans
```

### 🐍 Python 2: Python 🔥 || Nested Loops & Hash Set 🧠 || Break Early Optimization 😊 || Beginner Friendly ⛳️ — [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach2.py`](./Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find substrings with exactly `k` consonants and all 5 unique vowels. The most straightforward way to solve this is to manually test all possible substrings. By checking substrings starting from each letter and expanding to the right one by one, we can easily track the count of consonants and unique vowels on the fly. The smart trick here is that if we ever exceed `k` consonants, we can immediately stop expanding our current substring because adding more letters will only make the consonant count go higher!

**Approach**

1. **Initialize the Total:** We start with an `ans` variable set to `0` to keep track of all valid substrings we find.
2. **Iterate Starting Points:** We use an outer loop `i` to fix the starting index of our sequence. Every time we move to a new starting point, we reset an empty `vowels` set and a `consonants` counter back to `0`.
3. **Expand to the Right:** We use an inner loop `j` to stretch our sequence from our starting point `i` all the way to the end of the word `n`.
4. **Classify Characters:** As we add each new character `word[j]`, we check if it is a vowel (`in "aeiou"`). If it is, we toss it into our `vowels` set to track its uniqueness. If it is not, we increment our `consonants` counter.
5. **Early Exit (Optimization):** Since the problem requires *exactly* `k` consonants, the moment our `consonants` count becomes strictly greater than `k`, the current sequence is ruined. We immediately `break` out of the inner loop to save time and move to the next starting point.
6. **Check for Success:** If our `consonants` count is exactly `k` and our `vowels` set has collected all `5` unique vowels, we found a winning substring! We increment `ans += 1`.
7. **Return:** Once both loops finish exploring every valid combination, we simply return the total `ans`.

**Complexity**

* Time complexity:

$$O(n^2)$$

*We use two nested loops to explore the substrings. The outer loop runs $n$ times, and the inner loop runs up to $n$ times. Checking vowel membership and adding to a set takes $O(1)$ constant time. Thus, the overall time complexity is quadratic.*
* Space complexity:

$$O(1)$$

*Our `vowels` set will only ever store a maximum of 5 characters (the unique English vowels), meaning it takes a tiny, constant amount of extra memory regardless of how massive the string gets.*

_Explanation source: [original post](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/solutions/8299287/)_

```python
class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach2:
    def countOfSubstrings(self, word: str, k: int) -> int:
        n = len(word)
        ans = 0

        for i in range(n):
            vowels = set()
            consonants = 0
            for j in range(i, n):
                if word[j] in "aeiou":
                    vowels.add(word[j])
                else:
                    consonants += 1

                if consonants > k:
                    break

                if consonants == k and len(vowels) == 5:
                    ans += 1
        return ans
```

### 🐍 Python 3: Easy Solution — [`Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach3.py`](./Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach3.py)

```python
class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI_Approach3:
    def countOfSubstrings(self, word: str, k: int) -> int:

        vowels = set("aeiou")
        ans = 0
        n = len(word)

        for i in range(n):

            counter = Counter()
            consonants = 0

            for j in range(i,n):
                c = word[j]
                counter[c] += 1

                if c not in vowels:
                    consonants += 1

                if consonants > k:
                    break

                valid = True
                for v in vowels:

                    if counter[v] == 0:
                        valid = False
                        break

                if valid and consonants == k:
                    ans += 1

        return ans
```
