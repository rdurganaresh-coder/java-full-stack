[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3591 — Check if Any Element Has Prime Frequency (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Return `true` if the frequency of any element of the array is **prime** , otherwise, return `false`.

The **frequency** of an element `x` is the number of times it occurs in the array.

A prime number is a natural number greater than 1 with only two factors, 1 and itself.

**Example 1:**

**Input:** nums = [1,2,3,4,5,4]

**Output:** true

**Explanation:**

4 has a frequency of two, which is a prime number.

**Example 2:**

**Input:** nums = [1,2,3,4,5]

**Output:** false

**Explanation:**

All elements have a frequency of one.

**Example 3:**

**Input:** nums = [2,2,2,4,4]

**Output:** true

**Explanation:**

Both 2 and 4 have a prime frequency.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3591_check_if_any_element_has_prime_frequency/Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1_test.py) · [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3591_check_if_any_element_has_prime_frequency/Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2_test.py) · [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3591_check_if_any_element_has_prime_frequency/Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3_test.py)

### 🐍 Python 1: Easy code 😁 in python 💯% beats  very easy to understand ---->beginner friendly   — [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1.py`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
first count and then check count is prime
**Approach**

<!-- Describe your approach to solving the problem. -->
1. count the elements in array ising Counter()
2. walk through values i.e walk through count
3. if any prime count is exist return True
4. if not return False
**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/solutions/6870885/)_

```python
class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        d=Counter(nums) # counting elements using Counter
        for i in d.values():
            if i==1: # if one count pass because it is not prime
                pass
            elif i==2: # if two count return True because it is prime
                return True
            else: # check prime or not from 3 counts 
                for j in range(2,i):
                    if i%j==0:
                        break
                else: # if no breaks it is prime so returned True
                    return True
# if no returns of true then only case to return False😁
        return False
```

### 🐍 Python 2: PERFECT SOLUTION BEATS 100%ms and 97% MEMORY !!! — [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2.py`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2.py)

#### 📝 Explanation

**Approach**

 1.	Count frequencies:
	•	We create a dictionary where each key is a number from the array, and the value is the number of times it appears.
2.	Check for prime counts:
	•	A helper function is_prime checks if a number is prime.
	•	For efficiency, it only checks divisors up to the square root of the number.
3.	Return the result:
	•	If any frequency is prime, the function returns True.
	•	Otherwise, it returns False.

_Explanation source: [original post](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/solutions/7185791/)_

```python
class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        def check(n):
            if n == 1:
                return False
            for i in range(2, n//2 + 1):
                if n % i == 0:
                    return False
            return True

        mapp = {}

        for i in nums:
            mapp[i] = mapp.get(i, 0) + 1

        for j in mapp.values():
            if check(j) == True:
                return True
        return False
```

### 🐍 Python 3: Optimal Solution T.C O(N) & S.C O(N)  — [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3.py`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/solutions/6872917/)_

```python
class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        cntr=Counter(nums) 
        for val in cntr.values():
            if val in (2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89 , 97):
                return True
        return False
```
