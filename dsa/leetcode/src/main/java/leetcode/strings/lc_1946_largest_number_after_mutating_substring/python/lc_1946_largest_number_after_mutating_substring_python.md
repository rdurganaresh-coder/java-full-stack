[← Back to Strings](../../README.md)

# 🧩 #1946 — Largest Number After Mutating Substring (Python)

## 📖 Problem Statement

You are given a string `num`, which represents a large integer. You are also given a **0-indexed** integer array `change` of length `10` that maps each digit `0-9` to another digit. More formally, digit `d` maps to digit `change[d]`.

You may **choose** to **mutate a single substring** of `num`. To mutate a substring, replace each digit `num[i]` with the digit it maps to in `change` (i.e. replace `num[i]` with `change[num[i]]`).

Return _a string representing the**largest** possible integer after **mutating** (or choosing not to) a **single substring** of _`num`.

A **substring** is a contiguous sequence of characters within the string.

**Example 1:**
    
    
    **Input:** num = "_1_ 32", change = [9,8,5,0,3,6,4,2,6,8]
    **Output:** "_8_ 32"
    **Explanation:** Replace the substring "1":
    - 1 maps to change[1] = 8.
    Thus, "_1_ 32" becomes "_8_ 32".
    "832" is the largest number that can be created, so return it.
    

**Example 2:**
    
    
    **Input:** num = "_021_ ", change = [9,4,3,5,7,2,1,9,0,6]
    **Output:** "_934_ "
    **Explanation:** Replace the substring "021":
    - 0 maps to change[0] = 9.
    - 2 maps to change[2] = 3.
    - 1 maps to change[1] = 4.
    Thus, "_021_ " becomes "_934_ ".
    "934" is the largest number that can be created, so return it.
    

**Example 3:**
    
    
    **Input:** num = "5", change = [1,4,7,5,3,2,5,6,9,4]
    **Output:** "5"
    **Explanation:** "5" is already the largest number that can be created, so return it.
    

**Constraints:**

  * `1 <= num.length <= 10^5`
  * `num` consists of only digits `0-9`.
  * `change.length == 10`
  * `0 <= change[d] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1946_LargestNumberAfterMutatingSubstring_Approach1_test.py`](../../../../../../test/python/strings/lc_1946_largest_number_after_mutating_substring/Solution1946_LargestNumberAfterMutatingSubstring_Approach1_test.py) · [`Solution1946_LargestNumberAfterMutatingSubstring_Approach2_test.py`](../../../../../../test/python/strings/lc_1946_largest_number_after_mutating_substring/Solution1946_LargestNumberAfterMutatingSubstring_Approach2_test.py) · [`Solution1946_LargestNumberAfterMutatingSubstring_Approach3_test.py`](../../../../../../test/python/strings/lc_1946_largest_number_after_mutating_substring/Solution1946_LargestNumberAfterMutatingSubstring_Approach3_test.py)

### 🐍 Python 1: Easy and Simple Solution for Beginners — [`Solution1946_LargestNumberAfterMutatingSubstring_Approach1.py`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-mutating-substring/solutions/7694363/)_

```python
class Solution1946_LargestNumberAfterMutatingSubstring_Approach1:
    def maximumNumber(self, num: str, change: List[int]) -> str:
        a=list(num)
        flag=False
        for i in range(len(a)):
            b=int(a[i])
            if b<change[b]:
                a[i]=str(change[b])
                flag=True
            elif b==change[b] or not flag:
                continue
            else:
                break
        return "".join(a)
```

### 🐍 Python 2: Intuitive and easy solution. — [`Solution1946_LargestNumberAfterMutatingSubstring_Approach2.py`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to maintain some sort of state to track mutations.

**Approach**

<!-- Describe your approach to solving the problem. -->
I use started and ended as two states to track when the mutation starts and ends.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-mutating-substring/solutions/7552067/)_

```python
class Solution1946_LargestNumberAfterMutatingSubstring_Approach2:
    def maximumNumber(self, num: str, change: List[int]) -> str:
        started = False
        ended = False

        result = []   # new array to build answer

        for d in num:
            digit = int(d)

            if change[digit] > digit and not ended:
                started = True
                result.append(str(change[digit]))

            elif change[digit] == digit:
                result.append(d)

            elif change[digit] < digit and not started:
                result.append(d)

            elif change[digit] < digit and started:
                ended = True
                result.append(d)
            elif change[digit] > digit and ended:
                result.append(d)

        return "".join(result)
```

### 🐍 Python 3: 🔥 Greedy + Dry Run | Simple Python Solution — [`Solution1946_LargestNumberAfterMutatingSubstring_Approach3.py`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach3.py)

#### 📝 Explanation

**Intuition**

- To maximize the number, we should mutate digits as early as possible.
- As soon as we find a digit where `change[d] > d`, we start mutating.
- Once mutation starts, we must keep mutating as long as `change[d] >= d`.
- If `change[d] < d` after mutation has started, we must stop because only one contiguous substring is allowed.

**Approach**

1. Convert the input string into a list of characters for easy mutation.
2. Use a flag `c` to track whether mutation has started.
3. Traverse each digit:
    - If `change[d] > d`, mutate and set `c = True`.
    - If `change[d] == d` and `c == True`, keep mutating.
    - If `c == True` and `change[d] < d`, stop mutating (break).
4. Return the mutated list as a string.

**Complexity**

- Time Complexity: O(n), where n = len(num), since we traverse once.
- Space Complexity: O(n), to store the list of digits (or O(1) extra if we consider the output as necessary storage).

**Dry Run Example**

Input:
num = "132"
change = [9,8,5,0,3,6,4,2,6,8]

Step-by-step:
num = ["1","3","2"], c = False

i=0 -> a=1, change[1]=8 > 1 => mutate
num = ["8","3","2"], c=True

i=1 -> a=3, change[3]=0 < 3 => stop (break)

Result: "832"

**Dry Run Example 2**

Input:
num = "214"
change = [9,8,5,0,3,6,4,2,6,8]

Step-by-step:
num = ["2","1","4"], c = False

i=0 -> a=2, change[2]=5 > 2 => mutate
num = ["5","1","4"], c=True

i=1 -> a=1, change[1]=8 > 1 => mutate
num = ["5","8","4"]

i=2 -> a=4, change[4]=3 < 4 => stop (break)

Result: "584"

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-mutating-substring/solutions/7121009/)_

```python
class Solution1946_LargestNumberAfterMutatingSubstring_Approach3:
    def maximumNumber(self, num: str, change: List[int]) -> str:
        num=list(num)
        c=False
        for i in range(len(num)):
            a=int(num[i])
            if change[a]>a:
                num[i]=str(change[a])
                c=True
            elif change[a]==a and c:
                continue
            elif c:
                break
        return "".join(num)
```
