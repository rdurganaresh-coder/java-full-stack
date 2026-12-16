[← Back to Strings](../../README.md)

# 🧩 #1737 — Change Minimum Characters to Satisfy One of Three Conditions (Python)

## 📖 Problem Statement

You are given two strings `a` and `b` that consist of lowercase letters. In one operation, you can change any character in `a` or `b` to **any lowercase letter**.

Your goal is to satisfy **one** of the following three conditions:

  * **Every** letter in `a` is **strictly less** than **every** letter in `b` in the alphabet.
  * **Every** letter in `b` is **strictly less** than **every** letter in `a` in the alphabet.
  * **Both** `a` and `b` consist of **only one** distinct letter.



Return _the**minimum** number of operations needed to achieve your goal._

**Example 1:**
    
    
    **Input:** a = "aba", b = "caa"
    **Output:** 2
    **Explanation:** Consider the best way to make each condition true:
    1) Change b to "ccc" in 2 operations, then every letter in a is less than every letter in b.
    2) Change a to "bbb" and b to "aaa" in 3 operations, then every letter in b is less than every letter in a.
    3) Change a to "aaa" and b to "aaa" in 2 operations, then a and b consist of one distinct letter.
    The best way was done in 2 operations (either condition 1 or condition 3).
    

**Example 2:**
    
    
    **Input:** a = "dabadd", b = "cda"
    **Output:** 3
    **Explanation:** The best way is to make condition 1 true by changing b to "eee".
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^5`
  * `a` and `b` consist only of lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1_test.py`](../../../../../../test/python/strings/lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions/Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1_test.py) · [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2_test.py`](../../../../../../test/python/strings/lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions/Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2_test.py) · [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3_test.py`](../../../../../../test/python/strings/lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions/Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3_test.py)

### 🐍 Python 1: Hash Map & Brute-force & Greedy solution, Beats 100% ✔ — [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1.py`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1.py)

#### 📝 Explanation

**Instructions**

<!-- Describe your approach to solving the problem. -->
1. since there are only 26 lower case english characters, we can use brute force
2. iterate through all 26 letters, because the result must have
all char from `a` less or qeual to some letter `x` and all char from `b` larger then `x`, so we pretend the current letter we are iterating through as `x` and greedly count the minimum number of operations needed to satisfy exactly all char from `a` are less or equal to `x` and all char from `b` are greater then `x`
3. however, when really implementing the solution, we use two hash maps to count the occurance of all character from `a` and from `b`, so we can speed up the counting min operation to satisfy `x`  in step 2
4. don't forget the third condition `Both a and b consist of only one distinct letter.` so in the first line use `res = n-max(self.mp1.values()) + m-max(self.mp2.values())` to judge that in O(1) time
5. the time complexity will be `O(n)`, and the space complexity will be `O(1)`
6. also, when iterating through the letters in step 2, `x` will be iterating through **a** to **y**, not **a** to **z**

_Explanation source: [original post](https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/solutions/6675587/)_

```python
class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1:
    def minCharacters(self, a: str, b: str) -> int:
        n, m = len(a), len(b)
        self.mp1, self.mp2 = Counter(a), Counter(b)
        res = n-max(self.mp1.values()) + m-max(self.mp2.values())
        for i in range(ord('a'), ord('z')):
            x = chr(i)
            res = min(res, self.checkMinOp(x, a, b))
        return res

    def checkMinOp(self, x, a, b):
        n, m = len(a), len(b)
        res1, res2 = 0, 0
        for key, val in self.mp1.items():
            if key > x:
                res1 += val
            else:
                res2 += val
        for key, val in self.mp2.items():
            if key <= x:
                res1 += val
            else:
                res2 += val
        return min(res1, res2)
```

### 🐍 Python 2: Easy Python Solution — [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2.py`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2.py)

```python
class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2:
    def minCharacters(self, a: str, b: str) -> int:
        answer = float('inf')

        for char in range(ord('a'), ord('z') + 1):
            c = chr(char)

            # first, making both arrays equal to char
            curr = 0
            for i in a:
                if i == c:
                    continue
                curr += 1
            for j in b:
                if j == c:
                    continue
                curr += 1

            answer = min(answer, curr)

            # the two operations below this line wont work for z
            if c == 'z':
                break

            curr = 0

            # second, making every character in a <= c and in b > c
            for i in a:
                if i <= c:
                    continue
                curr += 1
            for j in b:
                if j > c:
                    continue
                curr += 1

            answer = min(answer, curr)

            curr = 0

            # third, making every character in b <= c and in a > c
            for i in a:
                if i > c:
                    continue
                curr += 1
            for j in b:
                if j <= c:
                    continue
                curr += 1

            answer = min(answer, curr)

        return answer
```

### 🐍 Python 3: Simple Iteration Problem — [`Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3.py`](./Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
iterate over each aplphabet from b to z and assume it to be like a boundary element
Lets say I have to keep String a < String b then all the alphabet in string a should be less than the iteration value and String b will have geater than or equal to iteration value
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(26)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/solutions/7173343/)_

```python
class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3:
    def minCharacters(self, a: str, b: str) -> int:
        freq_a=[0]*26
        freq_b=[0]*26
        for ch in a:
            freq_a[ord(ch)-97]+=1
        for ch in b:
            freq_b[ord(ch)-97]+=1
        ans=float('inf')
        # str_a<str_b
        tmp=0
        for i in range(1,26):
            for j in range(i,26):
                tmp+=freq_a[j]
            for j in range(0,i):
                tmp+=freq_b[j]
            ans=min(ans,tmp)
            tmp=0
        print(ans)
        # str_a>str_b
        tmp=0
        for i in range(1,26):
            for j in range(0,i):
                tmp+=freq_a[j]
            for j in range(i,26):
                tmp+=freq_b[j]
            ans=min(ans,tmp)
            tmp=0
        print(ans)
        #one distinct 
        ans=min(ans,len(a)-max(freq_a)+len(b)-max(freq_b))
        return ans
```
