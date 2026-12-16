[← Back to Strings](../../README.md)

# 🧩 #2287 — Rearrange Characters to Make Target String (Python)

## 📖 Problem Statement

You are given two **0-indexed** strings `s` and `target`. You can take some letters from `s` and rearrange them to form new strings.

Return _the**maximum** number of copies of _`target` _that can be formed by taking letters from_`s` _and rearranging them._

**Example 1:**
    
    
    **Input:** s = "ilovecodingonleetcode", target = "code"
    **Output:** 2
    **Explanation:**
    For the first copy of "code", take the letters at indices 4, 5, 6, and 7.
    For the second copy of "code", take the letters at indices 17, 18, 19, and 20.
    The strings that are formed are "ecod" and "code" which can both be rearranged into "code".
    We can make at most two copies of "code", so we return 2.
    

**Example 2:**
    
    
    **Input:** s = "abcba", target = "abc"
    **Output:** 1
    **Explanation:**
    We can make one copy of "abc" by taking the letters at indices 0, 1, and 2.
    We can make at most one copy of "abc", so we return 1.
    Note that while there is an extra 'a' and 'b' at indices 3 and 4, we cannot reuse the letter 'c' at index 2, so we cannot make a second copy of "abc".
    

**Example 3:**
    
    
    **Input:** s = "abbaccaddaeea", target = "aaaaa"
    **Output:** 1
    **Explanation:**
    We can make one copy of "aaaaa" by taking the letters at indices 0, 3, 6, 9, and 12.
    We can make at most one copy of "aaaaa", so we return 1.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `1 <= target.length <= 10`
  * `s` and `target` consist of lowercase English letters.



**Note:** This question is the same as [ 1189: Maximum Number of Balloons.](https://leetcode.com/problems/maximum-number-of-balloons/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2287_RearrangeCharactersToMakeTargetString_test.py`](../../../../../../test/python/strings/lc_2287_rearrange_characters_to_make_target_string/Solution2287_RearrangeCharactersToMakeTargetString_test.py)

### 🐍 Python 1: easiest two liner - Python — [`Solution2287_RearrangeCharactersToMakeTargetString.py`](./Solution2287_RearrangeCharactersToMakeTargetString.py)

#### 📝 Explanation

**🔤 Problem: Maximum Number of Words You Can Form (LeetCode 2287)**

**🧱 Step 1: Count Characters in the Source String**

Use `collections.Counter` to count the frequency of each character in the string `s`.

This gives you how many times each character is available for forming the target word.

**🧮 Step 2: Count Characters Needed for the Target Word**

Use another `Counter` on `target` to count how many times each character is **required** to form one instance of the target word.

**🔁 Step 3: Calculate Maximum Target Words Formable**

For each unique character in the `target`, divide the number of times it occurs in `s` by the number of times it is needed in the `target`.

Store these quotients in a list.

Use `min()` on this list to get the maximum number of complete target words that can be formed.

**⏱️ Time Complexity: O(n + m)**

- O(n) to count characters in `s`
- O(m) to count and iterate over characters in `target`

**📦 Space Complexity: O(1)**

- Since the alphabet size is fixed, space used by the counters is constant.

---

_Explanation source: [original post](https://leetcode.com/problems/rearrange-characters-to-make-target-string/solutions/6840957/)_

```python
class Solution2287_RearrangeCharactersToMakeTargetString:
    def rearrangeCharacters(self, s: str, target: str) -> int:
        counter = collections.Counter(s)
        return min([counter[t]//count for t,count in Counter(target).items()])
```
