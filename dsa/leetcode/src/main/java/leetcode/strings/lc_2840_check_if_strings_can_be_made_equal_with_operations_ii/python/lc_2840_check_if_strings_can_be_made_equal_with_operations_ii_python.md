[← Back to Strings](../../README.md)

# 🧩 #2840 — Check if Strings Can be Made Equal With Operations II (Python)

## 📖 Problem Statement

You are given two strings `s1` and `s2`, both of length `n`, consisting of **lowercase** English letters.

You can apply the following operation on **any** of the two strings **any** number of times:

  * Choose any two indices `i` and `j` such that `i < j` and the difference `j - i` is **even** , then **swap** the two characters at those indices in the string.



Return `true` _if you can make the strings_`s1` _and_`s2` _equal, and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s1 = "abcdba", s2 = "cabdab"
    **Output:** true
    **Explanation:** We can apply the following operations on s1:
    - Choose the indices i = 0, j = 2. The resulting string is s1 = "cbadba".
    - Choose the indices i = 2, j = 4. The resulting string is s1 = "cbbdaa".
    - Choose the indices i = 1, j = 5. The resulting string is s1 = "cabdab" = s2.
    

**Example 2:**
    
    
    **Input:** s1 = "abe", s2 = "bea"
    **Output:** false
    **Explanation:** It is not possible to make the two strings equal.
    

**Constraints:**

  * `n == s1.length == s2.length`
  * `1 <= n <= 10^5`
  * `s1` and `s2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1_test.py`](../../../../../../test/python/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1_test.py) · [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2_test.py`](../../../../../../test/python/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2_test.py) · [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3_test.py`](../../../../../../test/python/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1.py`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1.py)

```python
class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1:
    def checkStrings(self, s1: str, s2: str) -> bool:
        return Counter(s1[::2]) == Counter(s2[::2]) and Counter(
            s1[1::2]
        ) == Counter(s2[1::2])
```

### 🐍 Python 2: 1 Freq Array|beats 100% — [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2.py`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It 's the medium one for the [2839. Check if Strings Can be Made Equal With Operations I](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/solutions/7712057/o1-solutionbeats-100-by-anwendeng-vd6l/).
The very crucial fact, a permutation $T$ of $S$ can be decomposed as a composite of sequence of swaps. It's known that $T$ is a permutation of $S$ :
$\iff$ $freq_S(x)=freq_T(x)\ \forall x$
So just consider difference of freq in  even & in odd positions.
2 variants are provided: 1 uses a 2D array; other useds a 1D flattened array.

Implementations: C++, C &Python
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `array<array<int, 26>, 2> freq{}` where `freq[0]` counts the difference of freq of s1 & freq s2 in even pos, `freq[1]` counts the difference of freq of s1 & freq s2 in odd pos.
2. let `array<array<int, 26>, 2> zero{}` be the zero array.
3. let `n=|s1|`
4. Proceed the loop:

5. return `freq==zero`
6. 2 variant uses flattened array `array<int, 52> freq{}`
7. In loop consider `freq[iOdd*26+s1[i]-'a']++;
            freq[iOdd*26+s2[i]-'a']--;`
8. Instead of using a zero array, use `all_of(freq.begin(), freq.end(), [](int x){return x==0;})` to return.
9. Add a Python code similar to 2nd C++.
10. Add C code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+26)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(52)$
**Code|C++ 0ms**

**Flattend 1D arry|C, C++ & Python**

**logic used is similar for sovling [1347. Minimum Number of Steps to Make Two Strings Anagram](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/solutions/4555476/freq-count-o-26-space-1-line-8ms-beats-100/)**

[Please turn on the English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/solutions/7717141/)_

```python
class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2:
    def checkStrings(self, s1: str, s2: str) -> bool:
        freq=[0]*52
        n=len(s1)
        for i in range(n):
            iOdd=i&1
            freq[iOdd*26+ord(s1[i])-97]+=1
            freq[iOdd*26+ord(s2[i])-97]-=1
        return all(x==0 for x in freq)
```

### 🐍 Python 3: Solved using frequency counting without sorting  |video solution available — [`Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3.py`](./Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

Steps:
1. j-i should be even that means we can swap 0,2,4.. and 1,3,5 ... values with each other and we can swap them at any index that means we can swap same parity elements independently
2. now to make s1=s2 we should have same elements at even positions and same elements at odd positions

**Please upvote if you get the solution**

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/solutions/7712116/)_

```python
class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3:
    def checkStrings(self, s1: str, s2: str) -> bool:
        even = [0] * 26
        odd = [0] * 26

        for i in range(len(s1)):
            if i % 2 == 0:
                even[ord(s1[i]) - ord('a')] += 1
                even[ord(s2[i]) - ord('a')] -= 1
            else:
                odd[ord(s1[i]) - ord('a')] += 1
                odd[ord(s2[i]) - ord('a')] -= 1

        for i in range(26):
            if even[i] != 0 or odd[i] != 0:
                return False

        return True
```
