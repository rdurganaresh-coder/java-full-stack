[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2126 — Destroying Asteroids (Python)

## 📖 Problem Statement

You are given an integer `mass`, which represents the original mass of a planet. You are further given an integer array `asteroids`, where `asteroids[i]` is the mass of the `i^th` asteroid.

You can arrange for the planet to collide with the asteroids in **any arbitrary order**. If the mass of the planet is **greater than or equal to** the mass of the asteroid, the asteroid is **destroyed** and the planet **gains** the mass of the asteroid. Otherwise, the planet is destroyed.

Return `true` _if**all** asteroids can be destroyed. Otherwise, return _`false` _._

**Example 1:**
    
    
    **Input:** mass = 10, asteroids = [3,9,19,5,21]
    **Output:** true
    **Explanation:** One way to order the asteroids is [9,19,5,3,21]:
    - The planet collides with the asteroid with a mass of 9. New planet mass: 10 + 9 = 19
    - The planet collides with the asteroid with a mass of 19. New planet mass: 19 + 19 = 38
    - The planet collides with the asteroid with a mass of 5. New planet mass: 38 + 5 = 43
    - The planet collides with the asteroid with a mass of 3. New planet mass: 43 + 3 = 46
    - The planet collides with the asteroid with a mass of 21. New planet mass: 46 + 21 = 67
    All asteroids are destroyed.
    

**Example 2:**
    
    
    **Input:** mass = 5, asteroids = [4,9,23,4]
    **Output:** false
    **Explanation:** 
    The planet cannot ever gain enough mass to destroy the asteroid with a mass of 23.
    After the planet destroys the other asteroids, it will have a mass of 5 + 4 + 9 + 4 = 22.
    This is less than 23, so a collision would not destroy the last asteroid.

**Constraints:**

  * `1 <= mass <= 10^5`
  * `1 <= asteroids.length <= 10^5`
  * `1 <= asteroids[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2126_DestroyingAsteroids_Approach1_test.py`](../../../../../../test/python/arrays/lc_2126_destroying_asteroids/Solution2126_DestroyingAsteroids_Approach1_test.py) · [`Solution2126_DestroyingAsteroids_Approach2_test.py`](../../../../../../test/python/arrays/lc_2126_destroying_asteroids/Solution2126_DestroyingAsteroids_Approach2_test.py) · [`Solution2126_DestroyingAsteroids_Approach3_test.py`](../../../../../../test/python/arrays/lc_2126_destroying_asteroids/Solution2126_DestroyingAsteroids_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2126_DestroyingAsteroids_Approach1.py`](./Solution2126_DestroyingAsteroids_Approach1.py)

```python
class Solution2126_DestroyingAsteroids_Approach1:
    def asteroidsDestroyed(self, mass: int, asteroids: List[int]) -> bool:
        asteroids.sort()  # Sort by mass in ascending order
        for asteroid in asteroids:
            # Traverse the asteroids in order, attempt to destroy and update mass or return the result
            if mass < asteroid:
                return False
            mass += asteroid
        return True  # Successfully destroy all asteroids
```

### 🐍 Python 2: Greedy Counting sort|0ms Beats 100% — [`Solution2126_DestroyingAsteroids_Approach2.py`](./Solution2126_DestroyingAsteroids_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Using a greedy strategy by processing asteroids in ascending order of mass to maximize planet growth by using counting sort.

Due to the constraints
> 1 <= asteroids[i] <= 10^5

implementations: C++, Py3
**It's very suitable to use counting sort.**

Greedy counting sort can also solve [2294. Partition Array Such That Maximum Difference Is K](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859518/greedy-counting-sort-vs-sort-binary-search-c-beats-100-py3/)[Please turn on the English subtiles if necessary.]
**📺 Full Video Explanation**

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `unsigned freq[100001]={0}` as a global variable
2. let `xmax=0, xmin=1e5` be given initially
3. Proceed the 1st loop for counting sort:

4. Declare `planet=mass` as long long; be careful for overflow
5. Proceed the 2nd loop of counting sort:

6. When the loop is through, return true
7. Add a Python code which is slower than using builtin sort
8. Add a C++ 0ms variant.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+xmax)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(xmax)$
**Code|C++ 3ms**

**C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/destroying-asteroids/solutions/8303344/)_

```python
class Solution2126_DestroyingAsteroids_Approach2:
    def asteroidsDestroyed(self, mass: int, asteroids: List[int]) -> bool:
        xmax=max(asteroids)
        freq=[0]*(1+xmax)
        for x in asteroids:
            freq[x]+=1
        planet=mass
        for x, f in enumerate(freq):
            if f==0:
                continue
            if x>planet:
                return False
            planet+=x*f
        return True
```

### 🐍 Python 3: 🔥 Counting Sort | O(nlogn) -> O(n + m) — [`Solution2126_DestroyingAsteroids_Approach3.py`](./Solution2126_DestroyingAsteroids_Approach3.py)

#### 📝 Explanation

**Approach 1 (Greedy)**

[Jump to Optimized Approach](#approach-2-optimized-using-counting-sort)

Think of the planet like an Agar.io character or a snowball: by absorbing smaller asteroids first, it gains mass and can later absorb larger ones. Hitting a larger asteroid too early destroys the planet, so the best strategy is to always absorb the smallest available asteroid first.
1. Sort the array of asteroids in ascending order of their mass.
2. Iterate through the sorted array, comparing the planet's current mass to the asteroid's mass.
3. If the planet's mass is greater than or equal to the asteroid, absorb it (add its mass to the planet).
4. If at any point the planet's mass is less than the asteroid, it is impossible to proceed; return false.
5. If you successfully process the entire array, return true.

**Complexity**

- Time complexity: $O(N log N)$ for sorting
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(logN)$ for the stack space used in sorting.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---

**Approach 2 (Optimized using Counting Sort)**

Instead of sorting all the asteroids, we can count how many asteroids exist for each mass.
* Create buckets where bucket `i` stores the number of asteroids with mass `i`. Then, go through the buckets from the smallest mass to the largest.
* For each bucket:
    * If it is empty, skip it.
    * If the planet's current mass is smaller than the bucket's mass, the planet cannot absorb those asteroids and is destroyed.
    * Otherwise, the planet absorbs all asteroids in that bucket, increasing its mass accordingly.

By processing the buckets from smallest to largest, we effectively handle the asteroids in sorted order without performing an explicit sorting operation.

**Complexity**

- Time Complexity: $O(N + M)$
    * $N$ =  no. of asteroids,  $M$ =  maximum mass among all asteroids
- Space Complexity: $O(M)$
    * array of size $M + 1$

_Explanation source: [original post](https://leetcode.com/problems/destroying-asteroids/solutions/8303648/)_

```python
class Solution2126_DestroyingAsteroids_Approach3:
    def asteroidsDestroyed(self, mass: int, asteroids: list[int]) -> bool:
        asteroids.sort()
        currentmass = mass
        for asteroidmass in asteroids:
            if asteroidmass > currentmass:
                return False
            currentmass += asteroidmass
        return True
```
