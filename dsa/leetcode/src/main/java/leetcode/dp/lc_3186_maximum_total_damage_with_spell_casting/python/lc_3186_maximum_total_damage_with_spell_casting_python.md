[← Back to Dynamic Programming](../../README.md)

# 🧩 #3186 — Maximum Total Damage With Spell Casting (Python)

## 📖 Problem Statement

A magician has various spells.

You are given an array `power`, where each element represents the damage of a spell. Multiple spells can have the same damage value.

It is a known fact that if a magician decides to cast a spell with a damage of `power[i]`, they **cannot** cast any spell with a damage of `power[i] - 2`, `power[i] - 1`, `power[i] + 1`, or `power[i] + 2`.

Each spell can be cast **only once**.

Return the **maximum** possible _total damage_ that a magician can cast.

**Example 1:**

**Input:** power = [1,1,3,4]

**Output:** 6

**Explanation:**

The maximum possible damage of 6 is produced by casting spells 0, 1, 3 with damage 1, 1, 4.

**Example 2:**

**Input:** power = [7,1,6,6]

**Output:** 13

**Explanation:**

The maximum possible damage of 13 is produced by casting spells 1, 2, 3 with damage 1, 6, 6.

**Constraints:**

  * `1 <= power.length <= 10^5`
  * `1 <= power[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach1_test.py`](../../../../../../test/python/dp/lc_3186_maximum_total_damage_with_spell_casting/Solution3186_MaximumTotalDamageWithSpellCasting_Approach1_test.py) · [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach2_test.py`](../../../../../../test/python/dp/lc_3186_maximum_total_damage_with_spell_casting/Solution3186_MaximumTotalDamageWithSpellCasting_Approach2_test.py) · [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach3_test.py`](../../../../../../test/python/dp/lc_3186_maximum_total_damage_with_spell_casting/Solution3186_MaximumTotalDamageWithSpellCasting_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach1.py`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach1.py)

```python
class Solution3186_MaximumTotalDamageWithSpellCasting_Approach1:
    def maximumTotalDamage(self, power):
        count = Counter(power)
        vec = [(-(10**9), 0)]
        for k in sorted(count.keys()):
            vec.append((k, count[k]))
        n = len(vec)
        f = [0] * n
        mx = 0
        j = 1
        for i in range(1, n):
            while j < i and vec[j][0] < vec[i][0] - 2:
                mx = max(mx, f[j])
                j += 1
            f[i] = mx + vec[i][0] * vec[i][1]
        return max(f)
```

### 🐍 Python 2: Maximum Total Damage W Spell Casting | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach2.py`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- If we cast a spell with damage `power[i]`, we cannot cast spells with damage values `power[i] - 2`, `power[i] - 1`, `power[i] + 1`, or `power[i] + 2`.
- Hence, for each unique damage value, we must decide whether to **take** it (and skip nearby ones) or **skip** it — while maximizing the total damage.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Count frequencies:**
   Use a map to count how many times each damage value occurs.

2. **Sort the unique damages:**
   Store all unique damage values in a sorted list.

3. **Dynamic Programming setup:**
   Let `dp[i]` be the maximum total damage we can get considering damage values up to index `i`.
   When taking `keys[i]`, we add `keys[i] * freq[keys[i]]` and skip nearby damages (`keys[i]-2`, `keys[i]-1`, `keys[i]+1`, `keys[i]+2`).

4. **Find the previous valid index:**
   Use binary search to find the rightmost damage value that’s ≤ `keys[i] - 3`, since any damage within 2 difference is invalid.

5. **Transition:**
dp[i] = max(dp[i - 1], dp[prev] + freq[keys[i]] * keys[i])
- `dp[i - 1]`: skip current damage
- `dp[prev] + ...`: take current damage and add best result before the conflict zone

6. **Answer:**
`dp[n - 1]` gives the maximum possible total damage.

**Complexity**

- Time complexity: $$O(N log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-damage-with-spell-casting/solutions/7265510/)_

```python
class Solution3186_MaximumTotalDamageWithSpellCasting_Approach2:
    def maximumTotalDamage(self, power: List[int]) -> int:
        freq = Counter(power)
        keys = sorted(freq)
        n = len(keys)
        dp = [0] * n
        dp[0] = freq[keys[0]] * keys[0]
        for i in range(1, n):
            take = freq[keys[i]] * keys[i]
            l, r, ans = 0, i - 1, -1
            while l <= r:
                mid = (l + r) // 2
                if keys[mid] <= keys[i] - 3:
                    ans = mid
                    l = mid + 1
                else:
                    r = mid - 1
            if ans >= 0:
                take += dp[ans]
            dp[i] = max(dp[i - 1], take)
        return dp[-1]
```

### 🐍 Python 3: ⚔️ MAX DAMAGE STRATEGY || SMART DP SOLUTION || 🎯 SUPER SIMPLE || 📝 EASY & CLEAN — [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach3.py`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach3.py)

#### 📝 Explanation

**💡 Problem Intuition**

* You’re given a list of integers power, representing the damage power of enemies or items.
* When you choose a value v, you can collect all instances of that value (gaining v × frequency(v) damage).
* However, choosing a value v means you cannot choose any value that’s within 2 units of v — that is, you must skip values v+1 and v+2.

Our goal to Maximize total damage by choosing a combination of values under this restriction.

This is similar to a "Delete and Earn" or "House Robber" type DP problem.

**🧩 Step-by-Step Approach**

1. Sort the array power to group identical values.

2. Combine duplicates — for each unique value v, calculate its total contribution v * frequency(v) and store in earn.

3. Use Dynamic Programming where dp[i] represents the maximum total damage from index i onward.

4. For each value vals[i], find the next index nextIdx where the value is at least vals[i] + 3 (non-conflicting choice).

5. Compute two options:

* Take: earn[i] + dp[nextIdx]

* Skip: dp[i + 1]

6. Store dp[i] = max(take, skip) and move backward.

7. The final answer is dp[0], giving the maximum total damage possible.

**Time Complexity**

Sorting the array takes O(n log n).

Grouping values and computing DP each take O(n).
**Overall: O(n log n)**

**Space Complexity**

Extra space for vals, earn, and dp arrays.
**Overall: O(n)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-damage-with-spell-casting/solutions/7265528/)_

```python
class Solution3186_MaximumTotalDamageWithSpellCasting_Approach3:
    def maximumTotalDamage(self, power):
        if not power:
            return 0

        power.sort()
        vals, earn = [], []

        i = 0
        while i < len(power):
            v = power[i]
            total = 0
            while i < len(power) and power[i] == v:
                total += v
                i += 1
            vals.append(v)
            earn.append(total)

        n = len(vals)
        dp = [0] * (n + 1)

        for i in range(n - 1, -1, -1):
            next_idx = bisect_left(vals, vals[i] + 3)
            take = earn[i] + dp[next_idx]
            skip = dp[i + 1]
            dp[i] = max(take, skip)

        return dp[0]
```
