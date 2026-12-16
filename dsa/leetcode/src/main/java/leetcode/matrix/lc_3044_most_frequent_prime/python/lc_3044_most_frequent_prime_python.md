[← Back to Matrices & Grids](../../README.md)

# 🧩 #3044 — Most Frequent Prime (Python)

## 📖 Problem Statement

You are given a `m x n` **0-indexed** 2D**** matrix `mat`. From every cell, you can create numbers in the following way:

  * There could be at most `8` paths from the cells namely: east, south-east, south, south-west, west, north-west, north, and north-east.
  * Select a path from them and append digits in this path to the number being formed by traveling in this direction.
  * Note that numbers are generated at every step, for example, if the digits along the path are `1, 9, 1`, then there will be three numbers generated along the way: `1, 19, 191`.



Return _the most frequent prime number **greater** than _`10` _out of all the numbers created by traversing the matrix or_`-1` _if no such prime number exists. If there are multiple prime numbers with the highest frequency, then return the**largest** among them._

**Note:** It is invalid to change the direction during the move.

**Example 1:**

**![](../java/images/lc_3044_most_frequent_prime_img1.png)**
    
    
    **Input:** mat = [[1,1],[9,9],[1,1]]
    **Output:** 19
    **Explanation:** 
    From cell (0,0) there are 3 possible directions and the numbers greater than 10 which can be created in those directions are:
    East: [11], South-East: [19], South: [19,191].
    Numbers greater than 10 created from the cell (0,1) in all possible directions are: [19,191,19,11].
    Numbers greater than 10 created from the cell (1,0) in all possible directions are: [99,91,91,91,91].
    Numbers greater than 10 created from the cell (1,1) in all possible directions are: [91,91,99,91,91].
    Numbers greater than 10 created from the cell (2,0) in all possible directions are: [11,19,191,19].
    Numbers greater than 10 created from the cell (2,1) in all possible directions are: [11,19,19,191].
    The most frequent prime number among all the created numbers is 19.

**Example 2:**
    
    
    **Input:** mat = [[7]]
    **Output:** -1
    **Explanation:** The only number which can be formed is 7. It is a prime number however it is not greater than 10, so return -1.

**Example 3:**
    
    
    **Input:** mat = [[9,7,8],[4,6,5],[2,8,6]]
    **Output:** 97
    **Explanation:** 
    Numbers greater than 10 created from the cell (0,0) in all possible directions are: [97,978,96,966,94,942].
    Numbers greater than 10 created from the cell (0,1) in all possible directions are: [78,75,76,768,74,79].
    Numbers greater than 10 created from the cell (0,2) in all possible directions are: [85,856,86,862,87,879].
    Numbers greater than 10 created from the cell (1,0) in all possible directions are: [46,465,48,42,49,47].
    Numbers greater than 10 created from the cell (1,1) in all possible directions are: [65,66,68,62,64,69,67,68].
    Numbers greater than 10 created from the cell (1,2) in all possible directions are: [56,58,56,564,57,58].
    Numbers greater than 10 created from the cell (2,0) in all possible directions are: [28,286,24,249,26,268].
    Numbers greater than 10 created from the cell (2,1) in all possible directions are: [86,82,84,86,867,85].
    Numbers greater than 10 created from the cell (2,2) in all possible directions are: [68,682,66,669,65,658].
    The most frequent prime number among all the created numbers is 97.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 6`
  * `1 <= mat[i][j] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3044_MostFrequentPrime_Approach1_test.py`](../../../../../../test/python/matrix/lc_3044_most_frequent_prime/Solution3044_MostFrequentPrime_Approach1_test.py) · [`Solution3044_MostFrequentPrime_Approach2_test.py`](../../../../../../test/python/matrix/lc_3044_most_frequent_prime/Solution3044_MostFrequentPrime_Approach2_test.py)

### 🐍 Python 1: Easiest Explanation || Simple  Math   — [`Solution3044_MostFrequentPrime_Approach1.py`](./Solution3044_MostFrequentPrime_Approach1.py)

#### 📝 Explanation

**Intuition**

1️⃣ The task is to find the prime number that appears most frequently when forming numbers from matrix paths.
2️⃣ From each cell, generate numbers by traversing in all 8 directions (N, S, E, W, NE, NW, SE, SW).
3️⃣ While traversing, build numbers digit by digit.
4️⃣ Only consider numbers > 10 (to avoid trivial cases).
5️⃣ Collect all numbers, check which ones are prime.
6️⃣ Track frequency using a hashmap.
7️⃣ Return the prime with maximum frequency. If tie → return larger prime.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Iterate over each cell (i,j).
2️⃣ For each direction, keep extending the number until boundary.
3️⃣ Push into ans if > 10.
4️⃣ After collecting, iterate over ans:
   - If prime → increment frequency in map.
   - Track max frequency and largest prime in case of tie.
5️⃣ Return the prime with highest frequency.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n*m*L + k√p)
- n*m → matrix traversal
- L → max path length per direction
- k → number of generated numbers
- √p → primality check

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(k) → storage of generated numbers
O(unique primes) → hashmap

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-prime/solutions/8433914/)_

```python
class Solution3044_MostFrequentPrime_Approach1:
    def isPrime(self, n):
        if n <= 1:
            return False
        i = 2
        while i * i <= n:
            if n % i == 0:
                return False
            i += 1
        return True

    def mostFrequentPrime(self, mat):
        n, m = len(mat), len(mat[0])
        ans = []

        directions = [(-1,0),(1,0),(0,-1),(0,1),(-1,-1),(-1,1),(1,-1),(1,1)]

        for i in range(n):
            for j in range(m):
                for dx, dy in directions:
                    num, x, y = 0, i, j
                    while 0 <= x < n and 0 <= y < m:
                        num = num*10 + mat[x][y]
                        if num > 10:
                            ans.append(num)
                        x += dx
                        y += dy

        freq = {}
        ele, maxFreq = -1, -1
        for num in ans:
            if self.isPrime(num):
                freq[num] = freq.get(num, 0) + 1
                if freq[num] > maxFreq or (freq[num] == maxFreq and num > ele):
                    ele, maxFreq = num, freq[num]
        return ele
```

### 🐍 Python 2: 🟡🟡🔴21Savage- a lot of things to learn, 🟡PrimeSieve,🟡 spiral matrix like Travel,🟡 Concatenation — [`Solution3044_MostFrequentPrime_Approach2.py`](./Solution3044_MostFrequentPrime_Approach2.py)

```python
class Solution3044_MostFrequentPrime_Approach2:
    def mostFrequentPrime(self, grid: List[List[int]]) -> int:
        n = len(grid)
        m = len(grid[0])

        #shit is simple first i should creat and fill the  [temp] array 

        #then in step 2 i will do the isprime and mostfrequet and biggest


        # direct = [(0,1), (1,0), (0,-1), (-1,0),  (1,1),(1,-1),(-1,1), (-1,-1) ]
        direct = [(i,j) for i in range(-1,2) for j in range(-1,2) if (i,j)!=(0,0) ]

        # direct = []
        # for i in range(-1,2):
        #     for j in range(-1,2):
        #         if (i,j)!=(0,0):
        #             direct.append((i,j))
    #---------------------------------------------------------------------
        res = []
        for r in range(n):
            for c in range(m):

                temp = [grid[r][c] ]

                for d in range(8): #cause only 8 direction possible
                    t = grid[r][c]
                    dx,dy = direct[d]

                    x,y = r,c

                    while True:
                        nx,ny = x+dx, y+dy
                        if (0<=nx<n and 0<=ny<m):
                            t = t*10 + grid[nx][ny]
                            temp.append(t)
                        else:
                            break

                        x,y = nx, ny


                res.extend(temp)     #DUBBLE MAG AK47 EXTEEEEEEEENDOOOOD GRIP

        # print(res)
#----------------------------------------------------------------------------

    #THIS TEMPLATE NOT NEEDED AS THIS WILL FILL UP A LOT OF TABLE SHIT
    #------------------------------------------
        # N = max(res)+1

        # isprime = [True]*N
        # isprime[0], isprime[1] = False, False

        # for p in range(2, int(N**0.5)+1):
        #     if isprime[p]:
        #         for i in range(p*p, N, p):
        #             isprime[i]= False
    #------------------------------------------
    #dp based template for prime sieve fastere
        @cache
        def isprime(x):
            if x < 2: return False

            d = 2
            while d*d <= x:
                if x%d==0: return False
                d += 1
            return True
    #------------------------------------------


    #------------------------------------------
        # primes = [x for x in res if (x>10 and isprime[x]==True)]
        primes = [x for x in res if (x>10 and isprime(x)==True)]

        if len(primes)==0: return -1
        # print(f"{primes=}")

        f = Counter(primes)
        maxv = max(f.values())

        ans = 0
        for k,v in f.items():
            if v==maxv:
                ans = max(ans,k)
        return ans
    #------------------------------------------
```
