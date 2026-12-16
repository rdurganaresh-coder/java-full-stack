[← Back to Trees & Tries](../../README.md)

# 🧩 #1395 — Count Number of Teams (Python)

## 📖 Problem Statement

There are `n` soldiers standing in a line. Each soldier is assigned a **unique** `rating` value.

You have to form a team of 3 soldiers amongst them under the following rules:

  * Choose 3 soldiers with index (`i`, `j`, `k`) with rating (`rating[i]`, `rating[j]`, `rating[k]`).
  * A team is valid if: (`rating[i] < rating[j] < rating[k]`) or (`rating[i] > rating[j] > rating[k]`) where (`0 <= i < j < k < n`).



Return the number of teams you can form given the conditions. (soldiers can be part of multiple teams).

**Example 1:**
    
    
    **Input:** rating = [2,5,3,4,1]
    **Output:** 3
    **Explanation:** We can form three teams given the conditions. (2,3,4), (5,4,1), (5,3,1). 
    

**Example 2:**
    
    
    **Input:** rating = [2,1,3]
    **Output:** 0
    **Explanation:** We can't form any team given the conditions.
    

**Example 3:**
    
    
    **Input:** rating = [1,2,3,4]
    **Output:** 4
    

**Constraints:**

  * `n == rating.length`
  * `3 <= n <= 1000`
  * `1 <= rating[i] <= 10^5`
  * All the integers in `rating` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1395_CountNumberOfTeams_Approach1_test.py`](../../../../../../test/python/trees/lc_1395_count_number_of_teams/Solution1395_CountNumberOfTeams_Approach1_test.py) · [`Solution1395_CountNumberOfTeams_Approach2_test.py`](../../../../../../test/python/trees/lc_1395_count_number_of_teams/Solution1395_CountNumberOfTeams_Approach2_test.py) · [`Solution1395_CountNumberOfTeams_Approach3_test.py`](../../../../../../test/python/trees/lc_1395_count_number_of_teams/Solution1395_CountNumberOfTeams_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1395_CountNumberOfTeams_Approach1.py`](./Solution1395_CountNumberOfTeams_Approach1.py)

```python
class Solution1395_CountNumberOfTeams_Approach1:
    def numTeams(self, rating: List[int]) -> int:
        n = len(rating)
        teams = 0
        increasing_cache = [[-1] * 4 for _ in range(n)]
        decreasing_cache = [[-1] * 4 for _ in range(n)]

        # Calculate total teams by considering each soldier as a starting point
        for start_index in range(n):
            teams += self._count_increasing_teams(
                rating, start_index, 1, increasing_cache
            ) + self._count_decreasing_teams(
                rating, start_index, 1, decreasing_cache
            )

        return teams

    def _count_increasing_teams(
        self,
        rating: List[int],
        current_index: int,
        team_size: int,
        increasing_cache: List[List[int]],
    ) -> int:
        n = len(rating)

        # Base case: reached end of array
        if current_index == n:
            return 0

        # Base case: found a valid team of size 3
        if team_size == 3:
            return 1

        # Return cached result if available
        if increasing_cache[current_index][team_size] != -1:
            return increasing_cache[current_index][team_size]

        valid_teams = 0

        # Recursively count teams with increasing ratings
        for next_index in range(current_index + 1, n):
            if rating[next_index] > rating[current_index]:
                valid_teams += self._count_increasing_teams(
                    rating, next_index, team_size + 1, increasing_cache
                )

        # Cache and return the result
        increasing_cache[current_index][team_size] = valid_teams
        return valid_teams

    def _count_decreasing_teams(
        self,
        rating: List[int],
        current_index: int,
        team_size: int,
        decreasing_cache: List[List[int]],
    ) -> int:
        n = len(rating)

        # Base case: reached end of array
        if current_index == n:
            return 0

        # Base case: found a valid team of size 3
        if team_size == 3:
            return 1

        # Return cached result if available
        if decreasing_cache[current_index][team_size] != -1:
            return decreasing_cache[current_index][team_size]

        valid_teams = 0

        # Recursively count teams with decreasing ratings
        for next_index in range(current_index + 1, n):
            if rating[next_index] < rating[current_index]:
                valid_teams += self._count_decreasing_teams(
                    rating, next_index, team_size + 1, decreasing_cache
                )

        # Cache and return the result
        decreasing_cache[current_index][team_size] = valid_teams
        return valid_teams
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1395_CountNumberOfTeams_Approach2.py`](./Solution1395_CountNumberOfTeams_Approach2.py)

```python
class Solution1395_CountNumberOfTeams_Approach2:
    def numTeams(self, rating: List[int]) -> int:
        n = len(rating)
        teams = 0

        # Tables for increasing and decreasing sequences
        increasing_teams = [[0] * 4 for _ in range(n)]
        decreasing_teams = [[0] * 4 for _ in range(n)]

        # Fill the base cases. (Each soldier is a sequence of length 1)
        for i in range(n):
            increasing_teams[i][1] = 1
            decreasing_teams[i][1] = 1

        # Fill the tables
        for count in range(2, 4):
            for i in range(n):
                for j in range(i + 1, n):
                    if rating[j] > rating[i]:
                        increasing_teams[j][count] += increasing_teams[i][
                            count - 1
                        ]
                    if rating[j] < rating[i]:
                        decreasing_teams[j][count] += decreasing_teams[i][
                            count - 1
                        ]

        # Sum up the results (All sequences of length 3)
        for i in range(n):
            teams += increasing_teams[i][3] + decreasing_teams[i][3]

        return teams
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1395_CountNumberOfTeams_Approach3.py`](./Solution1395_CountNumberOfTeams_Approach3.py)

```python
class Solution1395_CountNumberOfTeams_Approach3:
    def numTeams(self, rating: List[int]) -> int:
        n = len(rating)
        teams = 0

        # Iterate through each soldier as the middle soldier
        for mid in range(n):
            left_smaller = 0
            right_larger = 0

            # Count soldiers with smaller ratings on the left side of the current soldier
            for left in range(mid - 1, -1, -1):
                if rating[left] < rating[mid]:
                    left_smaller += 1

            # Count soldiers with larger ratings on the right side of the current soldier
            for right in range(mid + 1, n):
                if rating[right] > rating[mid]:
                    right_larger += 1

            # Calculate and add the number of ascending rating teams (small-mid-large)
            teams += left_smaller * right_larger

            # Calculate soldiers with larger ratings on the left and smaller ratings on the right
            left_larger = mid - left_smaller
            right_smaller = n - mid - 1 - right_larger

            # Calculate and add the number of descending rating teams (large-mid-small)
            teams += left_larger * right_smaller

        # Return the total number of valid teams
        return teams
```
