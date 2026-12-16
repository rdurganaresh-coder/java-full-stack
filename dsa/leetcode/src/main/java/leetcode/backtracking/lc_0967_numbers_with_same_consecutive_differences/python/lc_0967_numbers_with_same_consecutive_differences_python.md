[← Back to Backtracking](../../README.md)

# 🧩 #967 — Numbers With Same Consecutive Differences (Python)

## 📖 Problem Statement

Given two integers n and k, return _an array of all the integers of length_`n` _where the difference between every two consecutive digits is_`k`. You may return the answer in **any order**.

Note that the integers should not have leading zeros. Integers as `02` and `043` are not allowed.

**Example 1:**
    
    
    **Input:** n = 3, k = 7
    **Output:** [181,292,707,818,929]
    **Explanation:** Note that 070 is not a valid number, because it has leading zeroes.
    

**Example 2:**
    
    
    **Input:** n = 2, k = 1
    **Output:** [10,12,21,23,32,34,43,45,54,56,65,67,76,78,87,89,98]
    

**Constraints:**

  * `2 <= n <= 9`
  * `0 <= k <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0967_numbers_with_same_consecutive_differences/Solution0967_NumbersWithSameConsecutiveDifferences_Approach1_test.py) · [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0967_numbers_with_same_consecutive_differences/Solution0967_NumbersWithSameConsecutiveDifferences_Approach2_test.py) · [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0967_numbers_with_same_consecutive_differences/Solution0967_NumbersWithSameConsecutiveDifferences_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach1.py`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach1.py)

```python
class Solution0967_NumbersWithSameConsecutiveDifferences_Approach1:
    def numsSameConsecDiff(self, N: int, K: int) -> List[int]:

        if N == 1:
            return [i for i in range(10)]

        ans = []
        def DFS(N, num):
            # base case
            if N == 0:
                return ans.append(num)

            tail_digit = num % 10
            # using set() to avoid duplicates when K == 0
            next_digits = set([tail_digit + K, tail_digit - K])

            for next_digit in next_digits:
                if 0 <= next_digit < 10:
                    new_num = num * 10 + next_digit
                    DFS(N-1, new_num)

        for num in range(1, 10):
            DFS(N-1, num)

        return list(ans)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach2.py`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach2.py)

```python
class Solution0967_NumbersWithSameConsecutiveDifferences_Approach2:
    def numsSameConsecDiff(self, N: int, K: int) -> List[int]:

        if N == 1:
            return [i for i in range(10)]

        # initialize the queue with candidates for the first level
        queue = [digit for digit in range(1, 10)]

        for level in range(N-1):
            next_queue = []
            for num in queue:
                tail_digit = num % 10
                # using set() to avoid duplicates when K == 0
                next_digits = set([tail_digit + K, tail_digit - K])

                for next_digit in next_digits:
                    if 0 <= next_digit < 10:
                        new_num = num * 10 + next_digit
                        next_queue.append(new_num)
            # start the next level
            queue = next_queue

        return queue
```

### 🐍 Python 3: Intuitive Backtracking Solution (Python)  — [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach3.py`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach3.py)

#### 📝 Explanation

**Intuition**

The algorithm simulates a decision tree where at each step, it decides between two valid next digits. This ensures all valid numbers are generated efficiently while avoiding unnecessary computations.

**Approach**

IT IS SIMPLE, WE WILL TRY NUMBERS FROM 1-9 AT FIRST DIGIT ONLY AS NUMBER CAN NOT HAVE LEADING ZEROES  AND ADD IT TO A LIST / ARRAY.

NOW AFTER THIS WE CHECK IF (LAST ADDED ELEMENT - K) IS GREATER THAN 0 OR NOT, IF YES THEN ADD IT AND MOVE FURTHER

AFTER THIS , WE SIMILARLY CHECK IF (LAST ADDED ELEMENT + K) IS LESS THAN 10 OR NOT, IF YES THEN ADD IT AND MOVE FURTHER

UPON REACHING THE BASE CASE, THAT IS IF LENGTH OF OUR ANS ARRAY ==N, IMPLIES WE REACHED A SOLUTION , HENCE ADD TO TO THE ARRAY YOU WILL BE RETURNING

NOW I FIRST CREATED A SET OF ARRAY TO BE RETURNED AND THEN LIST AGAIN TO REMOVE DUPLICATES BUT, THIS CAN BE PRUNED.

**Complexity**

- Time complexity:
O(9 * 2^(n-1)), which simplifies to O(2ⁿ) for large n.

- Space complexity:
The space complexity is O(2ⁿ) due to the recursion stack (depth O(n)) and the storage of valid numbers (up to O(2ⁿ)).

_Explanation source: [original post](https://leetcode.com/problems/numbers-with-same-consecutive-differences/solutions/6612571/)_

```python
class Solution0967_NumbersWithSameConsecutiveDifferences_Approach3:
    def numsSameConsecDiff(self, n: int, k: int) -> List[int]:
        Final = []

        def f(ans):

            # IF WE REACHED THE LENGTH, IMPLIES WE GOT AN ANSWER
            if len(ans)==n:
                # APPEND TO FINAL ARRAY
                Final.append(int(''.join(ans)))
                return

            # WE WILL TRY NUMBERS FROM 1-9 AT FIRST DIGIT
            if len(ans)==0:
                for i in range(1,10):

                    ans.append(str(i))
                    f(ans)
                    ans.pop()

            # ELSE, 
            else:
                #  WE WILL CHECK IF LAST ENTERED NUMBER IN (ANS-K) IS >=0 , IF YES THEN APPEND AND MOVE TO NEXT INDEX
                num = int(ans[-1])-k
                if num>=0:
                    ans.append(str(num))
                    f(ans)
                    ans.pop()

                #  WE WILL CHECK IF LAST ENTERED NUMBER IN (ANS+K) IS LESS THAN 10 , IF YES THEN APPEND AND MOVE TO NEXT INDEX
                num = num+(k<<1)
                if num<10:
                    ans.append(str(num))
                    f(ans)
                    ans.pop()

        f([])

        # RETURN THE LIST AFTER CONVERTING IT TO SET TO REMOVE DUPLICATES, I KNOW THIS CAN BE PRUNED BUT I CANT 
        return list(set(Final))
```
