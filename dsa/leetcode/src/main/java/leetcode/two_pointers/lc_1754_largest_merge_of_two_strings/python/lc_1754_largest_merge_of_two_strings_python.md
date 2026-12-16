[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1754 — Largest Merge Of Two Strings (Python)

## 📖 Problem Statement

You are given two strings `word1` and `word2`. You want to construct a string `merge` in the following way: while either `word1` or `word2` are non-empty, choose **one** of the following options:

  * If `word1` is non-empty, append the **first** character in `word1` to `merge` and delete it from `word1`. 
    * For example, if `word1 = "abc" `and `merge = "dv"`, then after choosing this operation, `word1 = "bc"` and `merge = "dva"`.
  * If `word2` is non-empty, append the **first** character in `word2` to `merge` and delete it from `word2`. 
    * For example, if `word2 = "abc" `and `merge = ""`, then after choosing this operation, `word2 = "bc"` and `merge = "a"`.



Return _the lexicographically**largest** _`merge` _you can construct_.

A string `a` is lexicographically larger than a string `b` (of the same length) if in the first position where `a` and `b` differ, `a` has a character strictly larger than the corresponding character in `b`. For example, `"abcd"` is lexicographically larger than `"abcc"` because the first position they differ is at the fourth character, and `d` is greater than `c`.

**Example 1:**
    
    
    **Input:** word1 = "cabaa", word2 = "bcaaa"
    **Output:** "cbcabaaaaa"
    **Explanation:** One way to get the lexicographically largest merge is:
    - Take from word1: merge = "c", word1 = "abaa", word2 = "bcaaa"
    - Take from word2: merge = "cb", word1 = "abaa", word2 = "caaa"
    - Take from word2: merge = "cbc", word1 = "abaa", word2 = "aaa"
    - Take from word1: merge = "cbca", word1 = "baa", word2 = "aaa"
    - Take from word1: merge = "cbcab", word1 = "aa", word2 = "aaa"
    - Append the remaining 5 a's from word1 and word2 at the end of merge.
    

**Example 2:**
    
    
    **Input:** word1 = "abcabc", word2 = "abdcaba"
    **Output:** "abdcabcabcaba"
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 3000`
  * `word1` and `word2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1754_LargestMergeOfTwoStrings_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1754_largest_merge_of_two_strings/Solution1754_LargestMergeOfTwoStrings_Approach1_test.py) · [`Solution1754_LargestMergeOfTwoStrings_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1754_largest_merge_of_two_strings/Solution1754_LargestMergeOfTwoStrings_Approach2_test.py)

### 🐍 Python 1: [Python] Long solution (AC without using slice) + DP (TLE) solution — [`Solution1754_LargestMergeOfTwoStrings_Approach1.py`](./Solution1754_LargestMergeOfTwoStrings_Approach1.py)

#### 📝 Explanation

Approach1.1: O(M^2+N^2) runtime (each append iteration will look at at most the min of the rest of word1 and rest of word2 lengths) O(1) space - where M=len(word1) N=len(word2)
(I implemented the following without realizing that we could just use string slice compare XD)
Have to look ahead because the problem comes when both letters are the same for word1 and word2
but we want to know which one will eventually have the higher letter, so we can look forward to see
which one eventually has the bigger lex.

Approach0.1: TLE O(N\*M\*(N+M)) runtime O(M) space
(I actually did this during the weekly contest thinking that it would provide a decent runtime)
DP - This implementation is even slower than the iterative look ahead in the previous approach.
Diagram: https://drive.google.com/file/d/1ciNdKms2xi_3fG4nRRbAl_zjFTjdI8cG/view?usp=sharing
FAIL - TLE - we're concatenating strings for N\*M times which is O(N\*M\*(N+M)) and too slow.

_Explanation source: [original post](https://leetcode.com/problems/largest-merge-of-two-strings/solutions/1130087/)_

```python
class Solution1754_LargestMergeOfTwoStrings_Approach1:
    def largestMerge(self, word1: str, word2: str) -> str:
        M = len(word1)
        N = len(word2)

        #pointers for word1 and word2
        p1 = 0
        p2 = 0

        mergeList = []
        while p1 < M and p2 < N:
            #print("mergeList: {}".format(mergeList))
            if word1[p1] > word2[p2]:
                mergeList.append(word1[p1])
                p1 += 1
            elif word1[p1] < word2[p2]:
                mergeList.append(word2[p2])
                p2 += 1
            else: #equal, so check ahead to see which one eventually has higher lex
                temp1,temp2 = p1,p2
                while word1[temp1] == word2[temp2]:
                    temp1 += 1
                    temp2 += 1
                    if temp2 == N:
                        #word2 reached the end without seeing different char from word1, so take word1's chars up till (and excluding) this point
                        #first make sure the next char in word1 is greater than word2's p2 char, otherwise we will take all of word2 first
                        if temp1 == M:
                            #both the same, take word1 char
                            mergeList.append(word1[p1])
                            p1 += 1
                            break
                        else:
                            if word1[temp1] < word2[p2]:
                                #take word2 char first
                                mergeList.append(word2[p2])
                                p2 += 1
                            else:
                                #take word1 first
                                mergeList.append(word1[p1])
                                p1 += 1
                        break
                    elif temp1 == M:
                        #similarly as the previous if
                        if temp2 == N:
                            #both the same - take word1 char first
                            mergeList.append(word1[p1])
                            p1 += 1
                        else:
                            if word2[temp2] < word1[p1]:
                                #take word1 char first
                                mergeList.append(word1[p1])
                                p1 += 1
                            else:
                                #take word2 char first
                                mergeList.append(word2[p2])
                                p2 += 1
                        break
                    elif word1[temp1] != word2[temp2]:
                        if word1[temp1] > word2[temp2]:
                            #char of word1 is bigger so take p1 char from word1
                            mergeList.append(word1[p1])
                            p1 += 1
                        else:
                            #char of word2 is bigger so take p2 char from word2
                            mergeList.append(word2[p2])
                            p2 += 1
                        break
        #done with at least one string, add the rest of the other
        if p1 == M and p2 != N:
            mergeList.append(word2[p2:])
        elif p1 != M and p2 == N:
            mergeList.append(word1[p1:])

        return "".join(mergeList)
```

### 🐍 Python 2: Lexicographically Largest Merge of Two Strings — [`Solution1754_LargestMergeOfTwoStrings_Approach2.py`](./Solution1754_LargestMergeOfTwoStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

- We need to construct the lexicographically largest merge while maintaining the order of characters from word1 and word2.
- Instead of comparing individual characters, we compare the remaining substrings (word1[point1:] and word2[point2:]).
- The string with the larger suffix is preferred to ensure a lexicographically greater result.
**Approach**

- Initialize result as an empty string and two pointers point1 and point2 to traverse word1 and word2.
- While at least one of the pointers is within bounds:
        - If word1[point1:] > word2[point2:], append word1[point1] to result and increment point1.
        - Otherwise, append word2[point2] to result and increment point2.
- Return result after merging both words.

**Complexity**

- Time complexity:
    - Time Complexity: $$O(n)$$
> In the worst case, substring comparisons (word1[point1:] > word2[point2:]) take O(n) each.
Since we make O(n) comparisons, the worst-case complexity is O(n²).
However, in practice, Python optimizes string comparisons, making it closer to O(n) on average.
- Space complexity:
    - Space Complexity : $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/largest-merge-of-two-strings/solutions/6481267/)_

```python
class Solution1754_LargestMergeOfTwoStrings_Approach2:
    def largestMerge(self, word1: str, word2: str) -> str:
        result = ""
        point1 = 0
        point2 = 0
        while point1 < len(word1) or point2 < len(word2) :
            if word1[point1:] > word2[point2:] :
                result += word1[point1]
                point1 += 1
            else :
                result += word2[point2]
                point2 += 1
        return result
```
