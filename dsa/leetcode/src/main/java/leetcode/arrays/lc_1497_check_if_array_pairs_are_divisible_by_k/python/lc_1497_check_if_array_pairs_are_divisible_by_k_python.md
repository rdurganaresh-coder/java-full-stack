[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1497 — Check If Array Pairs Are Divisible by k (Python)

## 📖 Problem Statement

Given an array of integers `arr` of even length `n` and an integer `k`.

We want to divide the array into exactly `n / 2` pairs such that the sum of each pair is divisible by `k`.

Return `true` _If you can find a way to do that or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4,5,10,6,7,8,9], k = 5
    **Output:** true
    **Explanation:** Pairs are (1,9),(2,8),(3,7),(4,6) and (5,10).
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3,4,5,6], k = 7
    **Output:** true
    **Explanation:** Pairs are (1,6),(2,5) and(3,4).
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3,4,5,6], k = 10
    **Output:** false
    **Explanation:** You can try all possible pairs to see that there is no way to divide arr into 3 pairs each with sum divisible by 10.
    

**Constraints:**

  * `arr.length == n`
  * `1 <= n <= 10^5`
  * `n` is even.
  * `-10^9 <= arr[i] <= 10^9`
  * `1 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1_test.py`](../../../../../../test/python/arrays/lc_1497_check_if_array_pairs_are_divisible_by_k/Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1_test.py) · [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2_test.py`](../../../../../../test/python/arrays/lc_1497_check_if_array_pairs_are_divisible_by_k/Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2_test.py) · [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3_test.py`](../../../../../../test/python/arrays/lc_1497_check_if_array_pairs_are_divisible_by_k/Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1.py`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1.py)

```python
class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1:
    def canArrange(self, arr, k):
        remainder_count = {}

        # Store the count of remainders in a map.
        for i in arr:
            remainder_count[(i % k + k) % k] = (
                remainder_count.get((i % k + k) % k, 0) + 1
            )

        for i in arr:
            rem = (i % k + k) % k

            # If the remainder for an element is 0, then the count of numbers that give this remainder must be even.
            if rem == 0:
                if remainder_count[rem] % 2 == 1:
                    return False

            # If the remainder rem and k-rem do not have the same count then pairs cannot be made.
            elif remainder_count[rem] != remainder_count.get(k - rem, 0):
                return False
        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2.py`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2.py)

```python
class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2:
    def canArrange(self, arr: List[int], k: int) -> bool:
        # Custom comparator to sort based on mod values.
        arr = sorted(arr, key=lambda x: (k + x % k) % k)

        # Assign the pairs with modulo 0 first.
        start = 0
        end = len(arr) - 1
        while start < end:
            if arr[start] % k != 0:
                break
            if arr[start + 1] % k != 0:
                return False
            start = start + 2

        # Now, pick one element from the beginning and one element from the
        # end.
        while start < end:
            if (arr[start] + arr[end]) % k != 0:
                return False
            start += 1
            end -= 1

        return True
```

### 🐍 Python 3: ✅ One Line Solution — [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3.py`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1 - Counting**

Time complexity: $$O(n)$$. Space complexity: $$O(k)$$.

**Code #1.2 - Unwrapped**

**Code #2.1 - Sorting**

Time complexity: $$O(n*log(n))$$. Space complexity: $$O(n)$$.

**Code #2.2 - Unwrapped**

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/solutions/5421383/)_

```python
class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3:
    def canArrange(self, a: List[int], k: int) -> bool:
        return (c:=Counter(v%k for v in a))[0]%2==0 and all(c[r]==c[k-r] for r in c if r)
```
