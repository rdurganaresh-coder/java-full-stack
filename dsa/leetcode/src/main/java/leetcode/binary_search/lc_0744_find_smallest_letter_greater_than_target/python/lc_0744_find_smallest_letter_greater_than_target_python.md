[← Back to Binary Search](../../README.md)

# 🧩 #744 — Find Smallest Letter Greater Than Target (Python)

## 📖 Problem Statement

You are given an array of characters `letters` that is sorted in **non-decreasing order** , and a character `target`. There are **at least two different** characters in `letters`.

Return _the smallest character in_`letters` _that is lexicographically greater than_`target`. If such a character does not exist, return the first character in `letters`.

**Example 1:**
    
    
    **Input:** letters = ["c","f","j"], target = "a"
    **Output:** "c"
    **Explanation:** The smallest character that is lexicographically greater than 'a' in letters is 'c'.
    

**Example 2:**
    
    
    **Input:** letters = ["c","f","j"], target = "c"
    **Output:** "f"
    **Explanation:** The smallest character that is lexicographically greater than 'c' in letters is 'f'.
    

**Example 3:**
    
    
    **Input:** letters = ["x","x","y","y"], target = "z"
    **Output:** "x"
    **Explanation:** There are no characters in letters that is lexicographically greater than 'z' so we return letters[0].
    

**Constraints:**

  * `2 <= letters.length <= 10^4`
  * `letters[i]` is a lowercase English letter.
  * `letters` is sorted in **non-decreasing** order.
  * `letters` contains at least two different characters.
  * `target` is a lowercase English letter.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0744_find_smallest_letter_greater_than_target/Solution0744_FindSmallestLetterGreaterThanTarget_Approach1_test.py) · [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0744_find_smallest_letter_greater_than_target/Solution0744_FindSmallestLetterGreaterThanTarget_Approach2_test.py) · [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0744_find_smallest_letter_greater_than_target/Solution0744_FindSmallestLetterGreaterThanTarget_Approach3_test.py)

### 🐍 Python 1: Easy Solution | Beats 100% | Time: O(n) — [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach1.py`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach1.py)

```python
class Solution0744_FindSmallestLetterGreaterThanTarget_Approach1:
    def nextGreatestLetter(self, letters: List[str], target: str) -> str:
        res = letters[0]
        flag = False

        for ch in letters:
            if not flag:
                if ch > target:
                    res = ch
                    flag = not flag
            else:
                if ch > target and ch < res:
                    res = ch

        return res
```

### 🐍 Python 2: simple explanation — [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach2.py`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It finds the smallest letter in the sorted array letters that is strictly greater than the given target letter. If no such letter exists meaning all letters are less than or equal to target, it returns the first letter in the array .

**Approach**

<!-- Describe your approach to solving the problem. -->
You have a list of letters sorted in order. You want to find the smallest letter that is bigger than a given letter called target.

The way the code works is:

It looks in the middle of the list.

If the middle letter is bigger than target, it remembers this letter and then looks to the left side to see if there’s a smaller letter that is still bigger than target.

If the middle letter is not bigger, it looks to the right side.

It keeps doing this until it can’t search anymore.

If it found a letter bigger than target, it returns that letter.

If it didn’t find any bigger letter, it returns the first letter in the list.

**Complexity**

- Time complexity:uses binary search, which divides the search space in half every step.
So, the time complexity is O(log n), where n is the length of the letters array.

- Space complexity:  space complexity is O(1) constant space
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-smallest-letter-greater-than-target/solutions/6985721/)_

```python
class Solution0744_FindSmallestLetterGreaterThanTarget_Approach2:
    def nextGreatestLetter(self, letters: List[str], target: str) -> str:
        low, high = 0, len(letters) - 1
        pos = -1

        while low <= high:
            mid = low + (high - low) // 2
            if letters[mid] > target:
                pos = mid
                high = mid - 1
            else:
                low = mid + 1

        return letters[0] if pos == -1 else letters[pos]
```

### 🐍 Python 3: 2 lines->1 line|beats 100% — [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach3.py`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
binary search
**Approach**

<!-- Describe your approach to solving the problem. -->

C++ upper_bound is the real least upper bound w.r.t '<'.
bisect_right has the same function in Python.

Add a custom binary search version which uses 3 pointers r,l, ans.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Codes |0ms**

**Py3 1-liner|0ms**

**C++ 1-liner|0ms**

**custom binary search|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-smallest-letter-greater-than-target/solutions/7537866/)_

```python
class Solution0744_FindSmallestLetterGreaterThanTarget_Approach3:
    def nextGreatestLetter(self, L: List[str], target: str) -> str:
        i=bisect_right(L, target)
        return L[i] if i<len(L) else L[0]
```
