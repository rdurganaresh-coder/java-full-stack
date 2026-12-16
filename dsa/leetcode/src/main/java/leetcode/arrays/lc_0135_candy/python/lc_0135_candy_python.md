[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #135 — Candy (Python)

## 📖 Problem Statement

There are `n` children standing in a line.

Each child is assigned a rating value given in the integer array `ratings`.

You are giving candies to these children subjected to the following requirements:

  * Each child must have **at least** one candy.
  * Children with a **higher** rating get more candies than their neighbors.



Return the **minimum** number of candies you need to have to distribute the candies to the children.

**Example 1:**
    
    
    **Input:** ratings = [1,0,2]
    **Output:** 5
    **Explanation:** You can allocate to the first, second and third child with 2, 1, 2 candies respectively.
    

**Example 2:**
    
    
    **Input:** ratings = [1,2,2]
    **Output:** 4
    **Explanation:** You can allocate to the first, second and third child with 1, 2, 1 candies respectively.
    The third child gets 1 candy because it satisfies the above two conditions.
    

**Constraints:**

  * `1 <= n == ratings.length <= 5 * 10^4`
  * `0 <= ratings[i] <= 5 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0135_Candy_Approach1_test.py`](../../../../../../test/python/arrays/lc_0135_candy/Solution0135_Candy_Approach1_test.py) · [`Solution0135_Candy_Approach2_test.py`](../../../../../../test/python/arrays/lc_0135_candy/Solution0135_Candy_Approach2_test.py) · [`Solution0135_Candy_Approach3_test.py`](../../../../../../test/python/arrays/lc_0135_candy/Solution0135_Candy_Approach3_test.py)

### 🐍 Python 1: 【Video】O(n) Time, O(1) Space Solution - Python, JavaScript, Java, C++ — [`Solution0135_Candy_Approach1.py`](./Solution0135_Candy_Approach1.py)

#### 📝 Explanation

**Intuition**

Keep two peak values and subtract the lower peak from total.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**■ Step 1**

Intialize `total_candies` with `len(ratings)` because at least all children has one candy.

**■ Step 2**

We iterate through `ratings` one by one.

**case1**

we don't have to give a candy to the current `i` child because current `i` child has the same rating with previous child. Just increment `i` and continue.

**case2**

This case indicates that the current `i` child has higher raiting than `i - 1` previous child. In this case, we need to give candies to the current `i` child.

Add `+1` to `current_peak` and add `current_peak` to `total_candies` and incremtnt `i`. this process continues until we don't meet case2 `while condition` above.

Let me explain `current_peak` in "How it works" section.

**case3**

This case indicates that the current `i` child has lower raiting than `i - 1` previous child. In this case, actually we do the same thing of `case2`. Because even if input is decreasing order `[9,5,3,1]`, we need to give candies to the current `i` child. In the end, total candies are 10 `[4,3,2,1]`. we need some extra candies.

Add `+1` to `current_valley` and add `current_valley` to `total_candies` and incremtnt `i`. this process continues until we don't meet case 3 `while condition` above.

Let me explain `current_valley` in "How it works" section.

In the last of Step 2, subtract minium of `current_peak` or `current_valley` from `total_candies`.

**How it works**

Let's think with this input.

In Step2, starting from `index 1`.

Let me explain `total_candies -= min(current_peak, current_valley)`
Before that, `the last rating(index 6)` is equal to `index 5`, so we don't do anything(meet `Case1`). Let me skip it.

Now Look at this. When ratings = `[2,4,6,7,3,2,2]`

Compare distribution of adittional candies.

Our code distributes `extra 2 candies` at `index 5` which is equal to minimum of `current_peak` or `current_valley`. That's because actually we add peaks twice as a `peak` and as a `valley` in Case2 and Case3. For this question, we need peak value only once. More precisely, we need only higher peak between range of one of `peak` and `valley` combinations(in this case between `index1` and `index5`), because of constraints from the description saying "Children with a higher rating get more candies than their neighbors".

That's why we need to substract `minimum peak` from `total_candies`. In this case `16 - 2`. `peak = 3` vs `valley = 2`

**Complexity**

- Time complexity: O(n)
'n' is the number of elements in the 'ratings' list. This is because we are using a single loop to iterate through the ratings, and within the loop, we perform constant time operations.

- Space complexity: O(1), which means it uses a constant amount of additional memory regardless of the size of the 'ratings' list. The only variables that consume memory are 'n', 'total_candies', 'i', 'current_peak', and 'current_valley', and these variables do not depend on the input size 'n'.

---

**⭐️ Subscribe URL**

**⭐️ My latest video**

**209 - Minimum Size Subarray Sum**

_Explanation source: [original post](https://leetcode.com/problems/candy/solutions/7061346/)_

```python
class Solution0135_Candy_Approach1:
    def candy(self, ratings: List[int]) -> int:
        n = len(ratings)
        total_candies = n
        i = 1

        while i < n:
            if ratings[i] == ratings[i - 1]:
                i += 1
                continue

            current_peak = 0
            while i < n and ratings[i] > ratings[i - 1]:
                current_peak += 1
                total_candies += current_peak
                i += 1

            if i == n:
                return total_candies

            current_valley = 0
            while i < n and ratings[i] < ratings[i - 1]:
                current_valley += 1
                total_candies += current_valley
                i += 1

            total_candies -= min(current_peak, current_valley)

        return total_candies
```

### 🐍 Python 2: CPP/JAVA/PYTHON ||🫅GREEDY ||👍100% BEATS ||😊EASY TO UNDERSTAND — [`Solution0135_Candy_Approach2.py`](./Solution0135_Candy_Approach2.py)

#### 📝 Explanation

---

**🧠 Intuition**

We are given ratings of children standing in a line, and we must distribute candies such that:
- Each child gets at least one candy.
- Children with a higher rating than their immediate neighbors receive more candies.

The key idea is to **traverse the ratings twice**:
- Once from **left to right** to handle increasing sequences.
- Once from **right to left** to handle decreasing sequences.

This ensures both sides of each child are considered.

---

**🛠️ Approach**

1. **Initialize** a `count` array of size `n` (number of children), with all values set to `1`. This satisfies the minimum candy condition.

2. **Left to Right Traversal**:
   - Iterate from `i = 1` to `n - 1`.
   - If `ratings[i] > ratings[i - 1]`, set `count[i] = count[i - 1] + 1`.

3. **Right to Left Traversal**:
   - Iterate from `i = n - 2` down to `0`.
   - If `ratings[i] > ratings[i + 1]`, set `count[i] = max(count[i], count[i + 1] + 1)` to satisfy both directions.

4. **Sum all elements** in the `count` array to get the minimum total candies.

---

**⏱️ Complexity**

- **Time Complexity:**
  $$O(n)$$ — We traverse the ratings array twice and compute the sum once.

- **Space Complexity:**
  $$O(n)$$ — We use an auxiliary array of size `n` to store candy counts.

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/candy/solutions/6803014/)_

```python
class Solution0135_Candy_Approach2(object):
    def candy(self, ratings):
        """
        :type ratings: List[int]
        :rtype: int
        """
        n = len(ratings)
        candies = [1] * n  # Step 1: Give each child 1 candy initially

        # Step 2: Left to Right pass
        for i in range(1, n):
            if ratings[i] > ratings[i - 1]:
                candies[i] = candies[i - 1] + 1

        # Step 3: Right to Left pass
        for i in range(n - 2, -1, -1):
            if ratings[i] > ratings[i + 1]:
                candies[i] = max(candies[i], candies[i + 1] + 1)

        # Step 4: Return total candies
        return sum(candies)
```

### 🐍 Python 3: NeetCode Python — [`Solution0135_Candy_Approach3.py`](./Solution0135_Candy_Approach3.py)

```python
class Solution0135_Candy_Approach3:
    def candy(self, ratings: List[int]) -> int:
        n = len(ratings)
        # Initialize with one candy becuase each child must have at least one candy.
        candies = [1] * n 

        # Iterate from left to right 
        for i in range(1, n):
            # Check if current rating is greater than left neighbor
            if ratings[i] > ratings[i - 1]:
                # Rating is higher so deserves more candy than left neighbor
                candies[i] = candies[i - 1] + 1

        # Iterate from right to left
        for i in range(n - 2, -1, -1):
            # Check if current rating is greater than right neighbor
            if ratings[i] > ratings[i + 1]:
                # Take max to check if the value is already greater than its right neighbor + 1.
                candies[i] = max(candies[i], candies[i + 1] + 1)
        
        return sum(candies)
```
