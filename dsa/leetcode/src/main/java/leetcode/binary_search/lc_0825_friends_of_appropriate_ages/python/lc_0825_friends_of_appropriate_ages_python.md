[← Back to Binary Search](../../README.md)

# 🧩 #825 — Friends Of Appropriate Ages (Python)

## 📖 Problem Statement

There are `n` persons on a social media website. You are given an integer array `ages` where `ages[i]` is the age of the `i^th` person.

A Person `x` will not send a friend request to a person `y` (`x != y`) if any of the following conditions is true:

  * `age[y] <= 0.5 * age[x] + 7`
  * `age[y] > age[x]`
  * `age[y] > 100 && age[x] < 100`



Otherwise, `x` will send a friend request to `y`.

Note that if `x` sends a request to `y`, `y` will not necessarily send a request to `x`. Also, a person will not send a friend request to themself.

Return _the total number of friend requests made_.

**Example 1:**
    
    
    **Input:** ages = [16,16]
    **Output:** 2
    **Explanation:** 2 people friend request each other.
    

**Example 2:**
    
    
    **Input:** ages = [16,17,18]
    **Output:** 2
    **Explanation:** Friend requests are made 17 -> 16, 18 -> 17.
    

**Example 3:**
    
    
    **Input:** ages = [20,30,100,110,120]
    **Output:** 3
    **Explanation:** Friend requests are made 110 -> 100, 120 -> 110, 120 -> 100.
    

**Constraints:**

  * `n == ages.length`
  * `1 <= n <= 2 * 10^4`
  * `1 <= ages[i] <= 120`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0825_FriendsOfAppropriateAges_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0825_friends_of_appropriate_ages/Solution0825_FriendsOfAppropriateAges_Approach1_test.py) · [`Solution0825_FriendsOfAppropriateAges_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0825_friends_of_appropriate_ages/Solution0825_FriendsOfAppropriateAges_Approach2_test.py)

### 🐍 Python 1: ✅ Two Simple Lines of Code — [`Solution0825_FriendsOfAppropriateAges_Approach1.py`](./Solution0825_FriendsOfAppropriateAges_Approach1.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training)

**Code #1 - Three Lines**

Time complexity: $$O(n+maxAge^2)$$. Space complexity: $$O(maxAge)$$.

**Code #2 - Two Lines**

Time complexity: $$O(n+maxAge^2)$$. Space complexity: $$O(maxAge)$$.
```python
class Solution:
    def numFriendRequests(self, a: List[int]) -> int:
        z = itemgetter(*range(max(a)+1))(Counter(a))
        return sum(f*sum(z[i//2+8:i+1])-f for i,f in enumerate(z) if i>14)

_Explanation source: [original post](https://leetcode.com/problems/friends-of-appropriate-ages/solutions/7020002/)_

```python
class Solution0825_FriendsOfAppropriateAges_Approach1:
    def numFriendRequests(self, a: List[int]) -> int:
        z = itemgetter(*range(max(a)+1))(Counter(a))
        return sum(fx*(fy-(x==y)) for x,fx in enumerate(z) 
            for y,fy in enumerate(z) if not (y<=0.5*x+7 or y>x))
```

### 🐍 Python 2: Python3 | Binary Search + Sorting 🔥🔥🔥 — [`Solution0825_FriendsOfAppropriateAges_Approach2.py`](./Solution0825_FriendsOfAppropriateAges_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used sorting + binary search to complete this problem.

We used binary search here in the context of bisect left and bisect right. Bisect left finds the first element that is greater or equal to the target, and bisect right finds the first element that is greater than the target. So in between the two indices that the two function return, is the range of elements that satisify our requirement in our problem. Also, apparently I didn't catch this part in the problem statement, but age lower than 15 cannot send friend requests. The increment of `res` needs to subtract one, because we don't want to include the current user itself.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(Nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/friends-of-appropriate-ages/solutions/7312054/)_

```python
class Solution0825_FriendsOfAppropriateAges_Approach2:
    def numFriendRequests(self, ages: List[int]) -> int:
        ages.sort()
        res = 0
        for i in range(len(ages)):
            if ages[i] <= 14:
                continue
            lowest_valid = ages[i] // 2 + 7
            low = self.bisect_left(ages, lowest_valid+1)
            high = self.bisect_right(ages, ages[i])
            res += high - low - 1
        return res

    def bisect_left(self, arr, target):
        left, right = 0, len(arr)
        while left < right:
            mid = (left+right) // 2
            if arr[mid] < target:
                left = mid + 1
            else:
                right = mid
        return left

    def bisect_right(self, arr, target):
        left, right = 0, len(arr)
        while left < right:
            mid = (left+right) // 2
            if arr[mid] <= target:
                left = mid + 1
            else:
                right = mid
        return left
```
