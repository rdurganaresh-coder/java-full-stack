[← Back to Strings](../../README.md)

# 🧩 #205 — Isomorphic Strings (Python)

## 📖 Problem Statement

Given two strings `s` and `t`, _determine if they are isomorphic_.

Two strings `s` and `t` are isomorphic if the characters in `s` can be replaced to get `t`.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

**Example 1:**

**Input:** s = "egg", t = "add"

**Output:** true

**Explanation:**

The strings `s` and `t` can be made identical by:

  * Mapping `'e'` to `'a'`.
  * Mapping `'g'` to `'d'`.



**Example 2:**

**Input:** s = "f11", t = "b23"

**Output:** false

**Explanation:**

The strings `s` and `t` can not be made identical as `'1'` needs to be mapped to both `'2'` and `'3'`.

**Example 3:**

**Input:** s = "paper", t = "title"

**Output:** true

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `t.length == s.length`
  * `s` and `t` consist of any valid ascii character.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0205_IsomorphicStrings_Approach1_test.py`](../../../../../../test/python/strings/lc_0205_isomorphic_strings/Solution0205_IsomorphicStrings_Approach1_test.py) · [`Solution0205_IsomorphicStrings_Approach2_test.py`](../../../../../../test/python/strings/lc_0205_isomorphic_strings/Solution0205_IsomorphicStrings_Approach2_test.py) · [`Solution0205_IsomorphicStrings_Approach3_test.py`](../../../../../../test/python/strings/lc_0205_isomorphic_strings/Solution0205_IsomorphicStrings_Approach3_test.py)

### 🐍 Python 1: 【Video】Keep pairs in HashMap - 2 solutions + Bonus idea. — [`Solution0205_IsomorphicStrings_Approach1.py`](./Solution0205_IsomorphicStrings_Approach1.py)

#### 📝 Explanation

**Intuition**

Keep pairs in `HashMap`.

---

**Solution Video**

**[⭐️ #205 Isomorphic Strings video is available from here](https://youtu.be/5oAh7aopNZ0)**

Thank you for your support!

**Solution 1  - Two HashMaps**

Simply, each character of both strings should be a pair, that means their indices should be the same.

To keep character and its index, we use two hashMaps.

First of all

Next compare the indices of `e` and `a`. They are the same which is no porblem.

Move next

Compare the indices of `g` and `d`. They are the same which is no porblem.

Move next

`g` and `d` should be index `1`, because we already found the characters at index `1`. To prove that, we have `g` and `d` in `HashMaps`.

Compare `g` and `d`. They are index `1` which is no problem.

Now we reach end of strings.

Let's see false case. You will understand algorithm deeply. What if the last characters are `a` and `d`.

In that case, `a` is a new character, so add `a` to `HashMap` with index `2`. We already found `d` at index `1`, so we don't add this time.

Next, compare indices of `a` and `d`.

They are different indices, **that means we already use `d` with other character.**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

This is based on Python. Ohter might be different.

- Time complexity: $$O(n)$$
`n` is length of input string

- Space complexity: $$O(1)$$
`s` and `t` consist of any valid ascii character.

**Step by Step Algorithm**

1. **Initialization**:

   - **Explanation**: Two empty dictionaries (`char_index_s` and `char_index_t`) are initialized. These dictionaries will store the first index at which each character appears in the strings `s` and `t`, respectively.

2. **Loop Through the Characters**:

   - **Explanation**: A for loop iterates over the range of the length of the string `s`. The variable `i` represents the current index of the characters being processed from both strings.

3. **Check for Characters in `s`**:

   - **Explanation**: For the character at index `i` in string `s`, the code checks if that character is already a key in `char_index_s`. If it is not, it adds the character as a key and sets its value to the current index `i`. This records the first occurrence of the character in `s`.

4. **Check for Characters in `t`**:

   - **Explanation**: Similarly, for the character at index `i` in string `t`, the code checks if it is not already a key in `char_index_t`. If it is not present, the character is added to the dictionary with its index `i`. This records the first occurrence of the character in `t`.

5. **Compare Indices**:

   - **Explanation**: The code checks whether the index of the current character from `s` in `char_index_s` matches the index of the corresponding character from `t` in `char_index_t`. If they do not match, it means that the characters are not isomorphic (i.e., they do not maintain the same character mapping), so the function returns `False`.

6. **Final Return**:

   - **Explanation**: If the loop completes without finding any discrepancies, it means that the strings `s` and `t` are isomorphic. The function returns `True`, indicating that there is a one-to-one mapping of characters between the two strings.

---

**Solution 2 - One HashMap**

In solution 2, we use one `HashMap`. We keep characters in `s` as a key and characters in `t` as a value.

First of all, we found `e` and `a`. Since we don't have any data in `char_map`, just add `e` and `a` to it.

Next, we found `g` and `d`.

Finish iteration.

**Why do we check all values?**

Somebody is wondering why we check all values? Let's see this example quickly.

Let's iterate throguh one by one without checking values.

That's wrong. `d` created two pairs.

That happened because we didn't check values. Let's check them.

That's how we know `d` created two pairs which is not allowed.

---

**Complexity**

This is based on Python. Ohter might be different.

- Time complexity: $$O(n)$$
`n` is length of input string. For values(), it's $$O(128)$$ in the worst case.

- Space complexity: $$O(1)$$
`s` and `t` consist of any valid ascii character.

**Step by Step Algorithm**

1. **Initialize an Empty Dictionary**

   - This line creates an empty dictionary called `char_map`.
   - This dictionary will store character mappings between the strings `s` and `t`.
   - `char_map` is used to track how characters in `s` are being mapped to corresponding characters in `t`.

2. **Iterate Through Both Strings Simultaneously**

   - The `zip(s, t)` function pairs corresponding characters from `s` and `t` into tuples.
   - For each tuple `(sc, tc)`, `sc` represents a character from `s` and `tc` represents the corresponding character from `t`.
   - The `for` loop iterates through each character pair one-by-one.

3. **Check if `sc` (Character from `s`) is Already Mapped**

   - This line checks if `sc` (the character from `s`) is already a key in the `char_map`.
   - If `sc` is found in `char_map`, it means there is an existing mapping between `sc` and some character from `t`.

4. **Verify the Existing Mapping**

   - If `sc` is already mapped, this line checks if the existing mapping (`char_map[sc]`) matches the current character from `t` (`tc`).
   - If it doesn’t match, the function returns `False` because this means the same character from `s` is trying to map to a different character in `t`, violating the isomorphism property.

5. **Check if the Character `tc` (from `t`) is Already Mapped by Another Character**

   - This line checks if the current character from `t` (`tc`) is already a value in `char_map`.
   - If `tc` is already mapped to some other character from `s`, it means a character from `t` is mapped by more than one character from `s`.
   - This also violates the isomorphism property, so the function returns `False`.

6. **Create a New Mapping Between `sc` and `tc`**

   - If neither of the above conditions is met, it means `sc` is not in `char_map` and `tc` is not already mapped by another character.
   - This line creates a new mapping from `sc` to `tc` in the dictionary.

7. **If No Violations are Found, the Strings are Isomorphic**

   - If the function successfully iterates through all the character pairs without finding any violations, it returns `True`.
   - This indicates that `s` and `t` are isomorphic.

---

**Bonus**

If number of unique characters are the same and number of unqiue pairs are the same, we can return true.

For eaxample,

**Why do we need set(zip(s,t))?**

There are cases where number of unique characters are the same but unique pairs are invalid.

Let's see this example.

We use `b` for `a`(= (b,a)) and `b` (= (b,b)) when we create unique pairs. That is invalid.

If we check only

We will return `true` but expected return value should be `false`.

---

**⭐️ Subscribe URL**

---

**Related question**

**[⭐️ #290 Word Pattern video is available from here](https://youtu.be/YsRiS4xqUso)**

_Explanation source: [original post](https://leetcode.com/problems/isomorphic-strings/solutions/6743940/)_

```python
class Solution0205_IsomorphicStrings_Approach1:
    def isIsomorphic(self, s: str, t: str) -> bool:
        char_index_s = {}
        char_index_t = {}

        for i in range(len(s)):
            if s[i] not in char_index_s:
                char_index_s[s[i]] = i

            if t[i] not in char_index_t:
                char_index_t[t[i]] = i

            if char_index_s[s[i]] != char_index_t[t[i]]:
                return False

        return True
```

### 🐍 Python 2: simple solution — [`Solution0205_IsomorphicStrings_Approach2.py`](./Solution0205_IsomorphicStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Given two strings s and t, determine if they are isomorphic.
Two strings s and t are isomorphic if the characters in s can be replaced to get t.
All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

**Approach**

<!-- Describe your approach to solving the problem. -->
So our approach is simple.
we would maintain a single hash map and check for each character and map them with their respective code.
Initially we would check that if the hash map already contains that character, if yes then we would check that have we encountered the correct code in the second string or not, if not then we would return false.

Then we have the second case where we may not have that key but if we have the value present in our hash map then it means that the value is been associated with a incorrect key so we would return false.
If none of the cases are true then it means that the letter is not yet got its entry and we then put that value.
Lets see a example:-
s = "foo"
t = "bar"
Step-by-step execution:

'f' → 'b': Map 'f' → 'b'

'o' → 'a': Map 'o' → 'a'

'o' → 'r': 'o' is already mapped to 'a', which is not equal to 'r' → mismatch

 Returns false

s = "egg"
t = "add"
Step-by-step execution:

Compare characters at each index:

'e' → 'a': Not in the map yet, map 'e' → 'a'

'g' → 'd': Not in the map, map 'g' → 'd'

'g' → 'd': 'g' is already mapped to 'd' — valid

Returns true

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/isomorphic-strings/solutions/7023790/)_

```python
class Solution0205_IsomorphicStrings_Approach2:
    def isIsomorphic(self, s: str, t: str) -> bool:
        map_s_t = {}
        map_t_s = {}

        for sc, tc in zip(s, t):
            if sc in map_s_t and map_s_t[sc] != tc:
                return False
            if tc in map_t_s and map_t_s[tc] != sc:
                return False
            map_s_t[sc] = tc
            map_t_s[tc] = sc

        return True
```

### 🐍 Python 3: NeetCode Python — [`Solution0205_IsomorphicStrings_Approach3.py`](./Solution0205_IsomorphicStrings_Approach3.py)

```python
class Solution0205_IsomorphicStrings_Approach3:
    def isIsomorphic(self, s: str, t: str) -> bool:
        mapST, mapTS = {}, {}

        for c1, c2 in zip(s, t):
            if (c1 in mapST and mapST[c1] != c2) or (c2 in mapTS and mapTS[c2] != c1):
                return False
            mapST[c1] = c2
            mapTS[c2] = c1

        return True
```
