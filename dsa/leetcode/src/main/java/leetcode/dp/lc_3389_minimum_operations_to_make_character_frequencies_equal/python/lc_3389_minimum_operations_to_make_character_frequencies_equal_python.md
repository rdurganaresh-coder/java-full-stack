[← Back to Dynamic Programming](../../README.md)

# 🧩 #3389 — Minimum Operations to Make Character Frequencies Equal (Python)

## 📖 Problem Statement

You are given a string `s`.

A string `t` is called **good** if all characters of `t` occur the same number of times.

You can perform the following operations **any number of times** :

  * Delete a character from `s`.
  * Insert a character in `s`.
  * Change a character in `s` to its next letter in the alphabet.



**Note** that you cannot change `'z'` to `'a'` using the third operation.

Return __ the **minimum** number of operations required to make `s` **good**.

**Example 1:**

**Input:** s = "acab"

**Output:** 1

**Explanation:**

We can make `s` good by deleting one occurrence of character `'a'`.

**Example 2:**

**Input:** s = "wddw"

**Output:** 0

**Explanation:**

We do not need to perform any operations since `s` is initially good.

**Example 3:**

**Input:** s = "aaabc"

**Output:** 2

**Explanation:**

We can make `s` good by applying these operations:

  * Change one occurrence of `'a'` to `'b'`
  * Insert one occurrence of `'c'` into `s`



**Constraints:**

  * `3 <= s.length <= 2 * 10^4`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1_test.py`](../../../../../../test/python/dp/lc_3389_minimum_operations_to_make_character_frequencies_equal/Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1_test.py) · [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2_test.py`](../../../../../../test/python/dp/lc_3389_minimum_operations_to_make_character_frequencies_equal/Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2_test.py)

### 🐍 Python 1: It's no more hard if you read this solution — [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1.py`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1.py)

#### 📝 Explanation

**Intuition**

1. Count Character Frequencies – Analyze how frequently each character appears.
2. Try Different Targets – Assume that the final "good" string will have characters appearing at some uniform frequency (target).
3. Minimize Operations – For each target, calculate the minimum number of deletions/insertions needed to adjust character frequencies.
4. Memoization – Cache results of subproblems to avoid redundant calculations and improve efficiency.

**Approach**

**STEP-1**: Count Character Frequencies – Track how often each character appears.
**STEP-2**: Dynamic Programming – Use a recursive function f(i, target, deleted) to adjust character frequencies by:
1. if frequency==target or frequency:
    - Jump to next character
2. if(frequency>target):
    - Deletion
3. else:
    - Minimum(Insertion,Deletion,Changing)
    [NOTE: Changing can be if deletion of previous character and    insertion of current character can be taken as a single operation]

**STEP-3**: Memoization – Store results to avoid recalculating the same subproblems.
**STEP-4**: Iterate Over Targets – Try all target frequencies (from 0 to max frequency) and pick the one that minimizes operations.

**Complexity**

- Time complexity:
    <!-- Add your time complexity here, e.g. $$O($$ -->
    O(26*T)(where T is the max character frequency).

- Space complexity:
    O(26*T)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/solutions/6174689/)_

```python
class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1:
    def makeStringGood(self, s: str) -> int:

        count=[0]*26
        for i in s:
            count[ord(i)-ord('a')]+=1
        @cache
        def f(i,target,deleted):
            if(i==26):
                return 0
            x=count[i]

            if(x==target or x==0):
                return f(i+1,target,0)
            if(x>target):
                #Adjusting to Target if has greater frequency
                delete=x-target+f(i+1,target,x-target)
                return delete
            else:
                need = target-x
                #Increasing frequency towards target
                insert = f(i+1,target,0)+need
                #Drop to zero
                delete = f(i+1,target,x)+x

                #Changing ch-1 character to ch  like deleting ch-1 character and incrementing ch character is far more better than converting ch-1 to ch
                change = f(i+1,target,0)+ (need-min(need,deleted))

                return min(insert,delete,change)

        mini=float('inf')
        for i in range(0,max(count)+1):
            mini=min(mini,f(0,i,0))

        return mini
```

### 🐍 Python 2: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2.py`](./Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2.py)

#### 📝 Explanation

**Intuition**

We want to make all character frequencies in `s` equal by performing deletions, insertions, or shifts to the next alphabet character (`+1`). Since the maximum frequency of any character is at most `n`, we can try every possible target frequency `f` from `1` up to `mx` (the highest initial frequency of any character in `s`) and take the minimum operations across all valid target frequencies.

For a fixed target frequency `f`, each letter `i` (`0` to `25`) can either be brought to `f` or eliminated (by deleting or shifting to `i + 1`), while tracking carry states across letters.

**Approach**

1. Count the frequency `cnt[0..25]` of each character `'a'` through `'z'` in `s`, and find the maximum frequency `mx`.
2. For each candidate target frequency `f` from `1` to `mx`:
   - Maintain DP states across the 26 letters (`dp0`, `dp1`, `dp2`) representing the minimum operations up to the previous letter under different carry possibilities (`0` carry, carry from excess `cnt[i-1] - f`, or carry from shifting all `cnt[i-1]`).
   - At letter `i`:
     - If `cnt[i] == 0`, carry forward the best cost so far (`prev_min`).
     - If `cnt[i] >= f`, compute `excess = cnt[i] - f` and update states for keeping `f` (deleting or shifting excess) or shifting all `cnt[i]` forward.
     - If `cnt[i] < f`, compute `need = f - cnt[i]`, check how much prior shift carry (`c1`, `c2`) can offset `need`, and update transitions to reach `f` or shift `cnt[i]` forward.
3. Take the minimum operations across all target frequencies `f` and return the answer.

**Complexity**

- **Time complexity:** $$O(n + 26 \cdot \text{mx})$$ where $n$ is the length of `s` and $\text{mx} \le n$ is the maximum character frequency.
- **Space complexity:** $$O(1)$$ — uses fixed-size arrays of length 26 and constant state variables.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/solutions/8618058/)_

```python
class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2(object):
    def makeStringGood(self, s):
        cnt = [0] * 26
        for c in s:
            cnt[ord(c) - 97] += 1

        n = len(s)
        mx = max(cnt)
        result = n
        INF = 10**9

        for f in range(1, mx + 1):
            dp0, dp1, dp2 = 0, INF, INF

            for i in range(26):
                prev_min = min(dp0, dp1, dp2)
                next_dp0 = next_dp1 = next_dp2 = INF

                if cnt[i] == 0:
                    next_dp0 = prev_min
                elif cnt[i] >= f:
                    excess = cnt[i] - f
                    next_dp0 = prev_min + excess
                    next_dp1 = prev_min + excess
                    next_dp2 = prev_min + cnt[i]
                else:
                    need = f - cnt[i]
                    c1 = (cnt[i - 1] - f) if (i > 0 and cnt[i - 1] >= f) else 0
                    c2 = cnt[i - 1] if i > 0 else 0

                    op0 = dp0 + need
                    op1 = dp1 + max(0, need - c1) if dp1 < INF else INF
                    op2 = dp2 + max(0, need - c2) if dp2 < INF else INF

                    next_dp0 = min(op0, op1, op2)
                    next_dp2 = prev_min + cnt[i]

                dp0, dp1, dp2 = next_dp0, next_dp1, next_dp2

            result = min(result, dp0, dp1, dp2)

        return result
```
