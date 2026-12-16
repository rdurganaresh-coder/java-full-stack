[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1854 — Maximum Population Year (Python)

## 📖 Problem Statement

You are given a 2D integer array `logs` where each `logs[i] = [birth_i, death_i]` indicates the birth and death years of the `i^th` person.

The **population** of some year `x` is the number of people alive during that year. The `i^th` person is counted in year `x`'s population if `x` is in the **inclusive** range `[birth_i, death_i - 1]`. Note that the person is **not** counted in the year that they die.

Return _the**earliest** year with the **maximum population**_.

**Example 1:**
    
    
    **Input:** logs = [[1993,1999],[2000,2010]]
    **Output:** 1993
    **Explanation:** The maximum population is 1, and 1993 is the earliest year with this population.
    

**Example 2:**
    
    
    **Input:** logs = [[1950,1961],[1960,1971],[1970,1981]]
    **Output:** 1960
    **Explanation:** 
    The maximum population is 2, and it had happened in years 1960 and 1970.
    The earlier year between them is 1960.

**Constraints:**

  * `1 <= logs.length <= 100`
  * `1950 <= birth_i < death_i <= 2050`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1854_MaximumPopulationYear_Approach1_test.py`](../../../../../../test/python/arrays/lc_1854_maximum_population_year/Solution1854_MaximumPopulationYear_Approach1_test.py) · [`Solution1854_MaximumPopulationYear_Approach2_test.py`](../../../../../../test/python/arrays/lc_1854_maximum_population_year/Solution1854_MaximumPopulationYear_Approach2_test.py) · [`Solution1854_MaximumPopulationYear_Approach3_test.py`](../../../../../../test/python/arrays/lc_1854_maximum_population_year/Solution1854_MaximumPopulationYear_Approach3_test.py)

### 🐍 Python 1: [Python][Sweep Line] Detailed explanation of Sweep Line algorithm — [`Solution1854_MaximumPopulationYear_Approach1.py`](./Solution1854_MaximumPopulationYear_Approach1.py)

#### 📝 Explanation

**Decode the problem**

Beneath the contex of the problem, we are basically given a list of ranges on an axis and we are asked to find the smallest integer with the maximum number of overlapping ranges. This is a populate question pattern. One of the most famous problems is meeting room II: https://leetcode.com/problems/meeting-rooms-ii/

---

**Understand the alghorithm**

So how do we approach this kind of problems? We use an alghorithm called [sweep line](https://en.wikipedia.org/wiki/Sweep_line_algorithm). It is more commonly used in computational geometry processing. But the idea holds same here: We are processing all the range edges in a sorted manner and track the state of our interest.

In the first for loop, we are iterating all the ranges given. And we use an `popluation` array to represent the axis. We are basically doing bucket sort here so all the starting and ending integers will be arranged in sorted order when we iterate it later. Additionally, we are also increment the count when we see starting integer and decrement count when we see ending integer. What we are really repesent here is how many ranges starts / ends at this given year, which is the state of our interest.

*Note in this problem, the range only exist between 1950 - 2050. And most ranges should be in contious fasion. So it makes a lot sense to just do bucket sort. In an open end range problem (imagine there is no limitation of years here) we will need to break up the start and end integers, group them and sort them, which usually requires O(nlogn) time complexity. Otherwise, we will waste a lot of idle meomories just for the bucket sort.*

Now in the second for loop, we are iterating the axis and update the current populations by adding/substracting the # of ranges starts/ends at all the given year. And we just need to keep track of the max Population we got.

**Time complexity: O(n)**

---

**Full Implementation**

_Explanation source: [original post](https://leetcode.com/problems/maximum-population-year/solutions/1513049/)_

```python
class Solution1854_MaximumPopulationYear_Approach1(object):
    def maximumPopulation(self, logs):
        """
        :type logs: List[List[int]]
        :rtype: int
        """
        totalYears = 2050 - 1950 + 1
        population = [0] * totalYears

        for log in logs:
            birthYear = log[0]
            deathYear = log[1]
            population[birthYear - 1950] += 1
            population[deathYear - 1950] -= 1

        currPop = maxPop = result = 0
        for year in range(totalYears):
            currPop += population[year]
            if currPop > maxPop:
                maxPop = currPop
                result = year

        return result + 1950
```

### 🐍 Python 2: Python3 || Beats 100% 🌟🔥|| Prefix Sum || Line sweep algorithm 💡 — [`Solution1854_MaximumPopulationYear_Approach2.py`](./Solution1854_MaximumPopulationYear_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find the year with the most people alive based on their birth and death years. Instead of counting the population year by year (which is slow), we can track how the population changes at each year using an array. This way, we calculate the population in one pass.

---

**Approach**

1. **Create an Array for Years:**
   - Use an array `people` of size 101, where each index represents the years from 1950 to 2050. For example, index `0` is 1950, index `1` is 1951, and so on.

2. **Mark Population Changes:**
   - For each log `[birth, death]`, add `1` to the year of birth (`people[birth - 1950]`) and subtract `1` from the year of death (`people[death - 1950]`). This marks when people are born and when they die.

3. **Calculate Total Population:**
   - Use a prefix sum to calculate the total population for each year. This means adding up the changes year by year so that each index in the array shows the total population for that year.

4. **Find the Year with the Most People:**
   - Find the maximum value in the array. The index of this value tells us which year had the most people. Convert it back to the actual year (`index + 1950`).

---

**Complexity**

- **Time Complexity:**
  - \(O(n)\) to update the array for all logs.
  - \(O(101)\) to calculate the prefix sum and find the maximum.
  - Overall: \(O(n)\) for large \(n\).

- **Space Complexity:**
  - \(O(101)\) for the `people` array.
  - This is small and treated as \(O(1)\) constant space.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-population-year/solutions/6233164/)_

```python
class Solution1854_MaximumPopulationYear_Approach2:
    def maximumPopulation(self, logs: List[List[int]]) -> int:
        # Create an array to track population changes
        people = [0] * 101  # 1950 to 2050 = 101 years

        # Mark population changes for each log
        for birth, death in logs:
            people[birth - 1950] += 1  # A person is born
            people[death - 1950] -= 1  # A person dies

        # Calculate the total population for each year
        for i in range(1, 101):
            people[i] += people[i - 1]

        # Find the year with the maximum population
        max_population = max(people)
        return people.index(max_population) + 1950
```

### 🐍 Python 3: Python3 || Easy Solution || — [`Solution1854_MaximumPopulationYear_Approach3.py`](./Solution1854_MaximumPopulationYear_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem asks us to find the year with the maximum population. Instead of checking every year individually (which would be slow), we can use an **event-based sweep line approach**. We only need to track when population changes - at births and deaths.

**Approach**

1. **Convert to Events**: Transform each person into two events:
   - Birth year: population increases (+1)
   - Death year: population decreases (-1), since person is not counted in their death year

2. **Sort Events**: Sort all events by year. This allows us to process them chronologically.

3. **Sweep Through Time**:
   - Maintain a running population count
   - As we process each event, update the population
   - Track the maximum population and the earliest year it occurred
   - Only update `best_year` when we find a **strictly greater** population (this ensures we get the earliest year)

4. **Key Insight**: By sorting events and processing them in order, we avoid checking every single year. We only look at years where something changes (births/deaths).

**Complexity**

- Time complexity: **O(n log n)**
  - Creating events: O(n)
  - Sorting events: O(n log n)
  - Processing events: O(n)
  - Overall: O(n log n) due to sorting

- Space complexity: **O(n)**
  - We store 2 events per person, so 2n events total

_Explanation source: [original post](https://leetcode.com/problems/maximum-population-year/solutions/7387813/)_

```python
class Solution1854_MaximumPopulationYear_Approach3:
    def maximumPopulation(self, logs: List[List[int]]) -> int:
        events = []

        # Create birth and death events
        for birth, death in logs:
            events.append((birth, 1))    # Birth increases population
            events.append((death, -1))   # Death decreases population

        # Sort events by year
        events.sort()

        population = 0
        max_population = 0
        best_year = 0

        # Sweep through events and track maximum population
        for year, change in events:
            population += change

            # Update only if we found a strictly greater population
            # This ensures we get the earliest year with max population
            if population > max_population:
                max_population = population 
                best_year = year

        return best_year
```
