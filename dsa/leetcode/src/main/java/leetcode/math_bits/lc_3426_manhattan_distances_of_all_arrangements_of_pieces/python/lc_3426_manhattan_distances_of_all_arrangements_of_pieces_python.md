[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3426 — Manhattan Distances of All Arrangements of Pieces (Python)

## 📖 Problem Statement

You are given three integers `m`, `n`, and `k`.

There is a rectangular grid of size `m × n` containing `k` identical pieces. Return the sum of Manhattan distances between every pair of pieces over all **valid arrangements** of pieces.

A **valid arrangement** is a placement of all `k` pieces on the grid with **at most** one piece per cell.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

The Manhattan Distance between two cells `(x_i, y_i)` and `(x_j, y_j)` is `|x_i - x_j| + |y_i - y_j|`.

**Example 1:**

**Input:** m = 2, n = 2, k = 2

**Output:** 8

**Explanation:**

The valid arrangements of pieces on the board are:

![](../java/images/lc_3426_manhattan_distances_of_all_arrangements_of_pieces_img1.png)![](../java/images/lc_3426_manhattan_distances_of_all_arrangements_of_pieces_img2.png)

  * In the first 4 arrangements, the Manhattan distance between the two pieces is 1.
  * In the last 2 arrangements, the Manhattan distance between the two pieces is 2.



Thus, the total Manhattan distance across all valid arrangements is `1 + 1 + 1 + 1 + 2 + 2 = 8`.

**Example 2:**

**Input:** m = 1, n = 4, k = 3

**Output:** 20

**Explanation:**

The valid arrangements of pieces on the board are:

![](../java/images/lc_3426_manhattan_distances_of_all_arrangements_of_pieces_img3.png)

  * The first and last arrangements have a total Manhattan distance of `1 + 1 + 2 = 4`.
  * The middle two arrangements have a total Manhattan distance of `1 + 2 + 3 = 6`.



The total Manhattan distance between all pairs of pieces across all arrangements is `4 + 6 + 6 + 4 = 20`.

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `2 <= m * n <= 10^5`
  * `2 <= k <= m * n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3426_manhattan_distances_of_all_arrangements_of_pieces/Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach1_test.py) · [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3426_manhattan_distances_of_all_arrangements_of_pieces/Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2_test.py) · [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3426_manhattan_distances_of_all_arrangements_of_pieces/Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3_test.py)

### 🐍 Python 1: Brute Force to best solution with pen paper proof. — [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach1.py`](./Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Key observation : Each pair can be chosen Comb(m*n-2, k-2) times.

I have provided 4 codes :
1. Best Approach (Accepted)
2. Better Approach (Accepted)
3. Intermediate Approach (TLE)
4. Brute force Approach (TLE)

**Approach**

<!-- Describe your approach to solving the problem. -->

**Best Approach Code**

**Better Approach Code**

**Intermediate Approach Code**

**Brute Force Approach Code**

_Explanation source: [original post](https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/solutions/6355733/)_

```python
MOD = 10**9 + 7
max_n = 10**5

# Precompute factorial and inverse factorial arrays
fact = [1] * (max_n + 1)
for i in range(1, max_n + 1):
    fact[i] = fact[i-1] * i % MOD

inv_fact = [1] * (max_n + 1)
inv_fact[max_n] = pow(fact[max_n], MOD - 2, MOD)
for i in range(max_n - 1, -1, -1):
    inv_fact[i] = inv_fact[i + 1] * (i + 1) % MOD

def comb(n, k):
    if n < 0 or k < 0 or k > n:
        return 0
    return ((fact[n] * inv_fact[k] % MOD) * inv_fact[n - k]) % MOD

class Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach1:
    def distanceSum(self, m: int, n: int, k: int) -> int:

        def calc(a,b):
            res = a*a*b*(b*b-1)//6
            res %= MOD
            return res

        res = comb(m*n-2,k-2)%MOD * (calc(m,n)+calc(n,m)) % MOD
        return res
```

### 🐍 Python 2: Python3: Combinations & Series Sum — [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2.py`](./Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This is the same as the other math solutions, i.e. find total distance between all pairs of points and multiply by total number of possible combinations. Just sharing how I derived the calculations for anyone looking for intuition.

**Approach**

<!-- Describe your approach to solving the problem. -->
First, recognize that **for any given pair of points, the number of possible board combinations containing that pair of points is the exact same as the total number of possible combinations for any other pair of points.** This number is `(m*n-2) choose (k-2)`: there are m*n - 2 total possible spaces to put pieces (subtract 2 because those are the spaces specified for the chosen pair). There are k-2 remaining pieces that need to be placed. Therefore, `(m*n-2) choose (k-2)` which I will refer to as **(1)**.

If you know, for a given pair of points, how many valid board combinations it appears on, then the total distance contribution from this pair of points to the answer is simply its manhattan distance times the number of valid combinations from above (1). The solution is therefore `(1)*d1 + (1)*d2 + (1)*d3...` where d1, d2...dn represents the manhattan distance of each unique pair of points, or in other words `(1) * (total manhattan distance across all pairs of points)`.

Manhattan distance is the sum of the x-distance and y-distance in a 2-d grid. Since our goal is to simply sum all distances, we can calculate the total x-distance across all pairs and y-distance separately. By way of example, see the grid below.

We start by calculating the total horizontal x-distance. What is the total distance between the first cell 0,0 and all other possible cells? The x-distance between x and each other possible cell on the board is shown above. The sum of the distances is `1+2+3+4 = (m-1)*m / 2` multiplied by n rows `=> n * (m-1) * m / 2`.

For cell (0, 1), the answer is the same, so the total for both cells (0, 0) and (0, 1) is `n * (n * (m-1) * m / 2)` because there are n rows in the first column that you can mark with x.

This pattern repeats for the subsequent columns:

Prior columns are 0 to prevent double counting. Now the sum across this column is `n * n * (m-2) * (m-1) / 2` (note how the series sum formula has decreased by one). This continues for all subsequent columns giving a total sum: `(n * n / 2) * ((m-1) * m + (m-2) * (m-1) + ... + 1 * 2)`

The term on the left is just the factored out shared term. The term on the right is the series sum: $$\sum_{k=1}^{m-1} k * (k + 1)$$ Expanding and using the series identity of first and second order polynomials (just google it) gives you `(m-1) * m * (m+1) / 3`

Putting it together gives a total x-distance across all pairs of `n * n * (m-1) * m * (m+1) / 6`

The y-distance is symmetrical to the x-distance; just swap the m and n terms, i.e. `m * m * (n-1) * n * (n+1) / 6`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N) due to factorial calculation in math.comb

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Linear with respect to factorial term. Can be made O(1) with custom implementation of modular combination calculation.

_Explanation source: [original post](https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/solutions/6305653/)_

```python
class Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2:
    def distanceSum(self, m: int, n: int, k: int) -> int:
        md = int(1e9 + 7)
        fac = math.comb(m*n-2, k-2) % md
        a = (n) * (n) * (m-1) * m * (m+1) // (6)
        b = (m) * (m) * (n-1) * n * (n+1) // (6)
        a %= md
        b %= md
        return ((a + b) * fac) % md
```

### 🐍 Python 3: Easy Python Solution || Beats 90% in runtime || Simple Explanation Provided ||  — [`Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3.py`](./Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3.py)

#### 📝 Explanation

**Intuition**

This code calculates the total Manhattan distance for all valid placements of \( k \) pieces on an \( m \times n \) grid. It generates all possible combinations of \( k \) cells (subsets) from the grid and computes the Manhattan distances between each pair of cells in these subsets. The distances are summed across all combinations, with the result kept modulo \( 10^9 + 7 \). The approach leverages combinatorics and nested loops to exhaustively calculate distances for every possible arrangement.<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Approach in 7 Steps**

1. **Initialize Variables** 🛠️
   - Store \( m, n, k \) in a variable (`vornelitho`) for clarity.
   - Define a constant `MOD = 10^9 + 7` for modulo operations.

2. **Generate Grid Coordinates** 🌐
   - Create a list of all coordinates \((i, j)\) in the \( m \times n \) grid using nested loops or list comprehension.

3. **Define Distance Calculation** 📏
   - Create a helper function `calculate_manhattan_distance` that computes the Manhattan distance between all pairs of cells in a given set of \( k \) pieces.

4. **Generate Combinations** 🔄
   - Use `itertools.combinations` to generate all possible ways to choose \( k \) cells from the grid coordinates.

5. **Calculate Distance for Each Combination** ✨
   - For each combination, call `calculate_manhattan_distance` to compute the sum of pairwise distances.

6. **Update the Result** ➕
   - Accumulate the distance for each combination into a `result` variable, applying modulo \( 10^9 + 7 \) to handle large values.

7. **Return the Final Answer** ✅
   - After processing all combinations, return the accumulated result.<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(( km×n )⋅k 2 )<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
O(m×n)<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/solutions/6299386/)_

```python
class Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3:
    MOD = 10**9 + 7  

    def distanceSum(self, m: int, n: int, k: int) -> int:
        vornelitho = (m, n, k)

        coordinates = [(i, j) for i in range(m) for j in range(n)]

        def calculate_manhattan_distance(pieces):
            distance_sum = 0
            for i in range(len(pieces)):
                for j in range(i + 1, len(pieces)):
                    x1, y1 = pieces[i]
                    x2, y2 = pieces[j]
                    distance_sum += abs(x1 - x2) + abs(y1 - y2)
                    distance_sum %= Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3.MOD 
            return distance_sum

        result = 0

        from itertools import combinations
        for comb in combinations(coordinates, k):
            result += calculate_manhattan_distance(comb)
            result %= Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3.MOD 
        return result

solution = Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach3()
print(solution.distanceSum(3, 3, 2))
```
