[← Back to Dynamic Programming](../../README.md)

# 🧩 #920 — Number of Music Playlists (Python)

## 📖 Problem Statement

Your music player contains `n` different songs. You want to listen to `goal` songs (not necessarily different) during your trip. To avoid boredom, you will create a playlist so that:

  * Every song is played **at least once**.
  * A song can only be played again only if `k` other songs have been played.



Given `n`, `goal`, and `k`, return _the number of possible playlists that you can create_. Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 3, goal = 3, k = 1
    **Output:** 6
    **Explanation:** There are 6 possible playlists: [1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], and [3, 2, 1].
    

**Example 2:**
    
    
    **Input:** n = 2, goal = 3, k = 0
    **Output:** 6
    **Explanation:** There are 6 possible playlists: [1, 1, 2], [1, 2, 1], [2, 1, 1], [2, 2, 1], [2, 1, 2], and [1, 2, 2].
    

**Example 3:**
    
    
    **Input:** n = 2, goal = 3, k = 1
    **Output:** 2
    **Explanation:** There are 2 possible playlists: [1, 2, 1] and [2, 1, 2].
    

**Constraints:**

  * `0 <= k < n <= goal <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0920_NumberOfMusicPlaylists_Approach1_test.py`](../../../../../../test/python/dp/lc_0920_number_of_music_playlists/Solution0920_NumberOfMusicPlaylists_Approach1_test.py) · [`Solution0920_NumberOfMusicPlaylists_Approach2_test.py`](../../../../../../test/python/dp/lc_0920_number_of_music_playlists/Solution0920_NumberOfMusicPlaylists_Approach2_test.py) · [`Solution0920_NumberOfMusicPlaylists_Approach3_test.py`](../../../../../../test/python/dp/lc_0920_number_of_music_playlists/Solution0920_NumberOfMusicPlaylists_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0920_NumberOfMusicPlaylists_Approach1.py`](./Solution0920_NumberOfMusicPlaylists_Approach1.py)

```python
class Solution0920_NumberOfMusicPlaylists_Approach1:
    def numMusicPlaylists(self, n: int, goal: int, k: int) -> int:
        MOD = 10**9 + 7

        # Initialize the DP table
        dp = [[0 for _ in range(n + 1)] for _ in range(goal + 1)]
        dp[0][0] = 1

        for i in range(1, goal + 1):
            for j in range(1, min(i, n) + 1):
                # The i-th song is a new song
                dp[i][j] = dp[i - 1][j - 1] * (n - j + 1) % MOD
                # The i-th song is a song we have played before
                if j > k:
                    dp[i][j] = (dp[i][j] + dp[i - 1][j] * (j - k)) % MOD

        return dp[goal][n]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0920_NumberOfMusicPlaylists_Approach2.py`](./Solution0920_NumberOfMusicPlaylists_Approach2.py)

```python
class Solution0920_NumberOfMusicPlaylists_Approach2:
    def numMusicPlaylists(self, n: int, goal: int, k: int) -> int:
        MOD = 1_000_000_007
        dp = [[-1 for _ in range(n + 1)] for _ in range(goal + 1)]

        def number_of_playlists(i, j):
            # Base cases
            if i == 0 and j == 0:
                return 1
            if i == 0 or j == 0:
                return 0
            if dp[i][j] != -1:
                return dp[i][j]
            # DP transition: add a new song or replay an old one
            dp[i][j] = (number_of_playlists(i - 1, j - 1) * (n - j + 1)) % MOD
            if j > k:
                dp[i][j] += (number_of_playlists(i - 1, j) * (j - k)) % MOD
                dp[i][j] %= MOD
            return dp[i][j]

        return number_of_playlists(goal, n)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0920_NumberOfMusicPlaylists_Approach3.py`](./Solution0920_NumberOfMusicPlaylists_Approach3.py)

```python
class Solution0920_NumberOfMusicPlaylists_Approach3:
    MOD = 1_000_000_007

    def power(self, base, exponent):
        result = 1
        # Loop until exponent is not zero
        while exponent > 0:
            # If exponent is odd, multiply result with base
            if exponent & 1:
                result = (result * base) % self.MOD
            # Divide the exponent by 2 and square the base
            exponent >>= 1
            base = (base * base) % self.MOD
        return result

    def precalculate_factorials(self, n):
        self.factorial = [1] * (n + 1)
        self.inv_factorial = [1] * (n + 1)
        # Calculate factorials and inverse factorials for each number up to 'n'
        for i in range(1, n + 1):
            self.factorial[i] = (self.factorial[i - 1] * i) % self.MOD
            # Inverse factorial calculated using Fermat's Little Theorem
            self.inv_factorial[i] = self.power(self.factorial[i], self.MOD - 2)

    def numMusicPlaylists(self, n, goal, k):
        # Pre-calculate factorials and inverse factorials
        self.precalculate_factorials(n)
        # Initialize variables for calculation
        sign = 1
        answer = 0
        # Loop from 'n' down to 'k'
        for i in range(n, k - 1, -1):
            # Calculate temporary result for this iteration
            temp = self.power(i - k, goal - k)
            temp = (temp * self.inv_factorial[n - i]) % self.MOD
            temp = (temp * self.inv_factorial[i - k]) % self.MOD
            # Add or subtract temporary result to/from answer
            answer = (answer + sign * temp + self.MOD) % self.MOD
            # Flip sign for next iteration
            sign *= -1
        # Final result is n! * answer, all under modulo
        return (self.factorial[n] * answer) % self.MOD
```
