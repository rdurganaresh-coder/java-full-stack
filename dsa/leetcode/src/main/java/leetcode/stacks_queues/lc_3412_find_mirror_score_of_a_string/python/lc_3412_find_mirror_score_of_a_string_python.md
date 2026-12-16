[← Back to Stacks & Queues](../../README.md)

# 🧩 #3412 — Find Mirror Score of a String (Python)

## 📖 Problem Statement

You are given a string `s`.

We define the **mirror** of a letter in the English alphabet as its corresponding letter when the alphabet is reversed. For example, the mirror of `'a'` is `'z'`, and the mirror of `'y'` is `'b'`.

Initially, all characters in the string `s` are **unmarked**.

You start with a score of 0, and you perform the following process on the string `s`:

  * Iterate through the string from left to right.
  * At each index `i`, find the closest **unmarked** index `j` such that `j < i` and `s[j]` is the mirror of `s[i]`. Then, **mark** both indices `i` and `j`, and add the value `i - j` to the total score.
  * If no such index `j` exists for the index `i`, move on to the next index without making any changes.



Return the total score at the end of the process.

**Example 1:**

**Input:** s = "aczzx"

**Output:** 5

**Explanation:**

  * `i = 0`. There is no index `j` that satisfies the conditions, so we skip.
  * `i = 1`. There is no index `j` that satisfies the conditions, so we skip.
  * `i = 2`. The closest index `j` that satisfies the conditions is `j = 0`, so we mark both indices 0 and 2, and then add `2 - 0 = 2` to the score.
  * `i = 3`. There is no index `j` that satisfies the conditions, so we skip.
  * `i = 4`. The closest index `j` that satisfies the conditions is `j = 1`, so we mark both indices 1 and 4, and then add `4 - 1 = 3` to the score.



**Example 2:**

**Input:** s = "abcdef"

**Output:** 0

**Explanation:**

For each index `i`, there is no index `j` that satisfies the conditions.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3412_FindMirrorScoreOfAString_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3412_find_mirror_score_of_a_string/Solution3412_FindMirrorScoreOfAString_Approach1_test.py) · [`Solution3412_FindMirrorScoreOfAString_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3412_find_mirror_score_of_a_string/Solution3412_FindMirrorScoreOfAString_Approach2_test.py) · [`Solution3412_FindMirrorScoreOfAString_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3412_find_mirror_score_of_a_string/Solution3412_FindMirrorScoreOfAString_Approach3_test.py)

### 🐍 Python 1: [Python3] stacks — [`Solution3412_FindMirrorScoreOfAString_Approach1.py`](./Solution3412_FindMirrorScoreOfAString_Approach1.py)

#### 📝 Explanation

**Intuition**

Use 26 stacks to keep track of the positions of each character.

**Approach**

Traverse the string `s`. At index `i`, find its mirror character. If the corresponding stack is not empty, pop the last index `j` and update answer. If the stack is empty, push the character to its stack.

**Complexity**

- Time complexity: `O(N)`
- Space complexity: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/find-mirror-score-of-a-string/solutions/6232072/)_

```python
class Solution3412_FindMirrorScoreOfAString_Approach1:
    def calculateScore(self, s: str) -> int:
        ans = 0 
        stacks = [[] for _ in range(26)]
        for i, ch in enumerate(s): 
            v = ord(ch)-97
            if stacks[25-v]: ans += i-stacks[25-v].pop()
            else: stacks[v].append(i)
        return ans
```

### 🐍 Python 2: Python solution beats 100%😎🤩 easy to understand simple with hashing — [`Solution3412_FindMirrorScoreOfAString_Approach2.py`](./Solution3412_FindMirrorScoreOfAString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Keep a dictionary to track if the mirror of the character is already appeared.and to find closest accesing from -1 and poping the already marked indexes.
**Approach**

<!-- Describe your approach to solving the problem. -->
***Mirror Character Mapping:***
    1. For each character in the string, calculate its mirror using the formula.
    2. **mirror(c)=chr(122−(ord(c)-97)).**

***Checking  if the mirror is present:***
    1. Check the mirror is present in dictionary if yes traversing from reversing to find the closest one.
    2. Also check if it is marked if marked pop that and move to next element.
    3. If we got any unmarked indexes update the score with j-i and mark those indexes.

**Updating the dictionary:**
    1. At each step update the chracter with its index to the dictionary.

**Complexity**

- Time complexity:*O(n)*
    - Each character is processed once, and operations on the dictionary and set (append, pop, membership check) are 𝑂(1) .So *O(1)* on average.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:*O(n)*
    - The dictionary (dict1) and the set (marked) together require linear space relative to the length of the string.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-mirror-score-of-a-string/solutions/6232225/)_

```python
class Solution3412_FindMirrorScoreOfAString_Approach2:
    def calculateScore(self, s: str) -> int:
        score=0
        dict1={}
        marked=set()

        for i in range(len(s)):
            mirror=chr(122-(ord(s[i])-97))

            if mirror in dict1:

                while dict1[mirror] and dict1[mirror][-1] in marked:
                    dict1[mirror].pop()

                if dict1[mirror]:
                    j = dict1[mirror].pop()  # Get the closest available index
                    score += i - j
                    marked.add(i)
                    marked.add(j)

            if s[i] in dict1:
                dict1[s[i]].append(i)
            else:
                dict1[s[i]]=[i]

        return score
```

### 🐍 Python 3: Hashmap with explanation — [`Solution3412_FindMirrorScoreOfAString_Approach3.py`](./Solution3412_FindMirrorScoreOfAString_Approach3.py)

#### 📝 Explanation

**Approach**

1. Create a map for each character to its mirror (this is derived using ascii and pattern recognition)
2. We can then iterate from left to right and keep track of the number of letters on the left side along with their latest index.
We can use a hashmap to map each letter to a list of indices where we saw them (the latest one will be the last element in the list).
3. Upon seeing a mirrored letter on the list, we can pop it from the list, otherwise add the new index to the lists

**Complexity**

- Time complexity: O(N) where N = len(s)

- Space complexity: O(1) extra space
Since we only hash letters (there are 26 letters in total), this is constant space

_Explanation source: [original post](https://leetcode.com/problems/find-mirror-score-of-a-string/solutions/6232219/)_

```python
class Solution3412_FindMirrorScoreOfAString_Approach3:
    def calculateScore(self, s: str) -> int:
        mirror = {}
        aAscii = ord("a")
        zAscii = ord("z")
        iteration = 0
        for asciiVal in range(aAscii, zAscii+1):
            mirror[chr(asciiVal)] = chr(asciiVal + 25 - iteration*2)
            iteration += 1

        leftLetterCount = collections.defaultdict(list)
        score = 0
        for idx, letter in enumerate(s):
            if mirror[letter] in leftLetterCount:
                leftIdx = leftLetterCount[mirror[letter]].pop()
                if leftLetterCount[mirror[letter]] == []:
                    del leftLetterCount[mirror[letter]]
                score += idx - leftIdx
            else:
                leftLetterCount[letter].append(idx)

        return score
```
