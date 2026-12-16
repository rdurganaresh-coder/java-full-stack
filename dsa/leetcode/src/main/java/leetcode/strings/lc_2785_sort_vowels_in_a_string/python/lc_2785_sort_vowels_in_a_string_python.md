[← Back to Strings](../../README.md)

# 🧩 #2785 — Sort Vowels in a String (Python)

## 📖 Problem Statement

Given a **0-indexed** string `s`, **permute** `s` to get a new string `t` such that:

  * All consonants remain in their original places. More formally, if there is an index `i` with `0 <= i < s.length` such that `s[i]` is a consonant, then `t[i] = s[i]`.
  * The vowels must be sorted in the **nondecreasing** order of their **ASCII** values. More formally, for pairs of indices `i`, `j` with `0 <= i < j < s.length` such that `s[i]` and `s[j]` are vowels, then `t[i]` must not have a higher ASCII value than `t[j]`.



Return _the resulting string_.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in lowercase or uppercase. Consonants comprise all letters that are not vowels.

**Example 1:**
    
    
    **Input:** s = "lEetcOde"
    **Output:** "lEOtcede"
    **Explanation:** 'E', 'O', and 'e' are the vowels in s; 'l', 't', 'c', and 'd' are all consonants. The vowels are sorted according to their ASCII values, and the consonants remain in the same places.
    

**Example 2:**
    
    
    **Input:** s = "lYmpH"
    **Output:** "lYmpH"
    **Explanation:** There are no vowels in s (all characters in s are consonants), so we return "lYmpH".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of letters of the English alphabet in **uppercase and lowercase**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2785_SortVowelsInAString_Approach1_test.py`](../../../../../../test/python/strings/lc_2785_sort_vowels_in_a_string/Solution2785_SortVowelsInAString_Approach1_test.py) · [`Solution2785_SortVowelsInAString_Approach2_test.py`](../../../../../../test/python/strings/lc_2785_sort_vowels_in_a_string/Solution2785_SortVowelsInAString_Approach2_test.py) · [`Solution2785_SortVowelsInAString_Approach3_test.py`](../../../../../../test/python/strings/lc_2785_sort_vowels_in_a_string/Solution2785_SortVowelsInAString_Approach3_test.py)

### 🐍 Python 1: Clean & Simple ✅ | Easy Explanation 💡 | Efficient ⚡ | Beginner-Friendly 👶 | Optimized ⚡ — [`Solution2785_SortVowelsInAString_Approach1.py`](./Solution2785_SortVowelsInAString_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to sort all vowels in a string while keeping consonants in their original positions. The approach is to extract all vowels, sort them independently, then place the sorted vowels back into their original vowel positions. This preserves the overall structure while organizing vowels alphabetically.

**Approach**

We'll use a three-phase extraction-sort-replacement strategy:
1. **Vowel extraction**: Scan the string and collect all vowels (both uppercase and lowercase) in order
2. **Vowel sorting**: Sort the extracted vowels alphabetically (uppercase before lowercase due to ASCII)
3. **Replacement phase**: Iterate through the string again, replacing each vowel position with the next sorted vowel
4. **Position tracking**: Use a counter to track which sorted vowel to use next
5. **Edge case handling**: If no vowels exist, return the original string unchanged

This approach maintains the consonant structure while reorganizing only the vowel characters.

**Complexity**

- Time complexity: $$O(n \log v)$$
  Where n is string length and v is the number of vowels, dominated by the vowel sorting step.

- Space complexity: $$O(n)$$
  We create a list copy of the string and store extracted vowels separately.

**Code (My Approach)**

**Code (Optimised)**

_Explanation source: [original post](https://leetcode.com/problems/sort-vowels-in-a-string/solutions/7176762/)_

```python
class Solution2785_SortVowelsInAString_Approach1(object):
    def sortVowels(self, s):
        vowels = []

        s_list = list(s)

        # collect all vowels
        for i in s_list:
            if i in "AEIOUaeiou":
                vowels.append(i)

        if vowels == []:
            return s

        # sort the vowels
        vowels.sort()

        count = 0

        # replace original vowels with sorted ones
        for j in range(len(s)):
            if s_list[j] in "AEIOUaeiou":
                s_list[j] = vowels[count]
                count += 1

        return "".join(s_list)
```

### 🐍 Python 2: Vowel mask+ freq count+ counting sort||0ms Beats 100% — [`Solution2785_SortVowelsInAString_Approach2.py`](./Solution2785_SortVowelsInAString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
LC:
> vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in lowercase or uppercase.

So, use a vowel mask to judge whether a letter is a vowel or not.
Count the vowels & store their positions, use a variant of counting sort to sort the vowels.

Thanks to comments by @Jordinario, 2nd variant reorganizes the code; 1st pass counts vowel frequence; 2nd  pass uses variant of counting sort.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `vowMask=(1<<('A'&31))+(1<<('E'&31))+(1<<('I'&31))+(1<<('O'&31))+(1<<('U'&31))` which is computed in the compling time , in fact `0x208222`
2. let `n=|s|`
3. declare the array `int freq[53]={0}` since 'u'-'A'+1=53
4. declare `vector<int> pos` to store the positions for vowels
5. Proceed a loop for c in s do the following:

6. Use a variant for counting sort to sort the vowels
7. Add C version which has the same structure & elapsed time 3ms
8. Add 2nd variant which does not use the extra container `pos`; but just enlarge `freq` for 128 printable ascii code chars.
9. Add a Python code. It's to mention that the vowel mask method brings no advantage for Python implementation. A similar Python implementation is much faster without using this vowel mask.
**Why bitmask method works?**

Vowel mask method can solve also other LC's questions, in fact many [LC 3136. Valid Word](https://leetcode.com/problems/valid-word/solutions/6959558/bitmask-for-vowel-bitset-beats-100/)

The ascii code for `AEIOUaeiou` is

c is a vowel $\iff$ (c & 0x1f)= 1,5,9,15,21
and `0x208222=0b1000001000001000100010`

Use the condition `(0x208222 >> (c & 31)) & 1`!!!

Let's see the testcase `s="lEetcOde"`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(53+n)\to O(128)$
**Code|C++ 3ms|C 3ms**

**2nd variant|C++ 0ms| Python using vowel mask 75ms| Python without vowel mask 58ms**

_Explanation source: [original post](https://leetcode.com/problems/sort-vowels-in-a-string/solutions/7176799/)_

```python
class Solution2785_SortVowelsInAString_Approach2:
    def sortVowels(self, s: str) -> str:
        freq=Counter(s)
        vowel='AEIOUaeiou'
        count, v, j=0, freq['A'], 0
        s=list(s)
        for i, c in enumerate(s):
            if ((0x208222>>(ord(c)&31))&1)==0: continue
            while count>=v:
                j+=1
                v+=freq[vowel[j]]
            s[i]=vowel[j]
            count+=1
        return "".join(s)
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2785_SortVowelsInAString_Approach3.py`](./Solution2785_SortVowelsInAString_Approach3.py)

#### 📝 Explanation

----
-----

**Intuition**

The problem requires sorting only the vowels of a given string while keeping consonants and other characters in their original positions.
The idea is to extract all vowels, sort them, and then place them back in the string in the same order they originally appeared.

---

**Approach**

1. Define a set of vowels (`a, e, i, o, u` in both lowercase and uppercase).
2. Traverse the string and collect all vowels into a list.
3. Sort this list of vowels using ASCII order.
4. Traverse the string again, and whenever a vowel is encountered, replace it with the next sorted vowel from the list.
5. Return the rebuilt string.

---

**Complexity**

* **Time complexity:**

  * Extracting vowels → **O(n)**
  * Sorting vowels → **O(m log m)**, where *m* is the number of vowels.
  * Rebuilding string → **O(n)**
  * Overall: **O(n + m log m)**
* **Space complexity:**

  * Storing extracted vowels → **O(m)**
  * Result string → **O(n)**

---

_Explanation source: [original post](https://leetcode.com/problems/sort-vowels-in-a-string/solutions/7177676/)_

```python
class Solution2785_SortVowelsInAString_Approach3:
    def sortVowels(self, s: str) -> str:
        vowels = set("aeiouAEIOU")

        # Extract vowels
        extracted_vowels = [c for c in s if c in vowels]

        # Sort vowels by ASCII value
        extracted_vowels.sort()

        # Rebuild string
        result = []
        vowel_index = 0
        for c in s:
            if c in vowels:
                result.append(extracted_vowels[vowel_index])
                vowel_index += 1
            else:
                result.append(c)

        return "".join(result)
```
