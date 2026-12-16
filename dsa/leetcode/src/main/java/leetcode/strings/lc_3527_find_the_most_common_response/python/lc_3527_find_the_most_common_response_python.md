[← Back to Strings](../../README.md)

# 🧩 #3527 — Find the Most Common Response (Python)

## 📖 Problem Statement

You are given a 2D string array `responses` where each `responses[i]` is an array of strings representing survey responses from the `i^th` day.

Return the **most common** response across all days after removing **duplicate** responses within each `responses[i]`. If there is a tie, return the _lexicographically smallest_ response.

**Example 1:**

**Input:** responses = [["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]

**Output:** "good"

**Explanation:**

  * After removing duplicates within each list, `responses = [["good", "ok"], ["ok", "bad", "good"], ["good"], ["bad"]]`.
  * `"good"` appears 3 times, `"ok"` appears 2 times, and `"bad"` appears 2 times.
  * Return `"good"` because it has the highest frequency.



**Example 2:**

**Input:** responses = [["good","ok","good"],["ok","bad"],["bad","notsure"],["great","good"]]

**Output:** "bad"

**Explanation:**

  * After removing duplicates within each list we have `responses = [["good", "ok"], ["ok", "bad"], ["bad", "notsure"], ["great", "good"]]`.
  * `"bad"`, `"good"`, and `"ok"` each occur 2 times.
  * The output is `"bad"` because it is the lexicographically smallest amongst the words with the highest frequency.



**Constraints:**

  * `1 <= responses.length <= 1000`
  * `1 <= responses[i].length <= 1000`
  * `1 <= responses[i][j].length <= 10`
  * `responses[i][j]` consists of only lowercase English letters

---

## 🐍 Python Solutions

**Python tests:** [`Solution3527_FindTheMostCommonResponse_Approach1_test.py`](../../../../../../test/python/strings/lc_3527_find_the_most_common_response/Solution3527_FindTheMostCommonResponse_Approach1_test.py) · [`Solution3527_FindTheMostCommonResponse_Approach2_test.py`](../../../../../../test/python/strings/lc_3527_find_the_most_common_response/Solution3527_FindTheMostCommonResponse_Approach2_test.py) · [`Solution3527_FindTheMostCommonResponse_Approach3_test.py`](../../../../../../test/python/strings/lc_3527_find_the_most_common_response/Solution3527_FindTheMostCommonResponse_Approach3_test.py)

### 🐍 Python 1: Python Elegant & Short | HashMap — [`Solution3527_FindTheMostCommonResponse_Approach1.py`](./Solution3527_FindTheMostCommonResponse_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n * m)$$
- Space complexity: $$O(n + m)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-most-common-response/solutions/6694634/)_

```python
class Solution3527_FindTheMostCommonResponse_Approach1:
    def findCommonResponse(self, responses: list[list[str]]) -> str:
        count = defaultdict(int)

        for daily in responses:
            for response in set(daily):
                count[response] += 1

        max_count = max(count.values())
        most_common = min(response for response, cnt in count.items() if cnt == max_count)

        return most_common
```

### 🐍 Python 2: Count with HashMap | C++, Python — [`Solution3527_FindTheMostCommonResponse_Approach2.py`](./Solution3527_FindTheMostCommonResponse_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We can use a hashmap to keep track of the overall frequency for each response as we iterate through `responses`. To make sure we only count each response in each `responses[i]` once, we can use a hashset to keep track of already seen responses.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-most-common-response/solutions/6689354/)_

```python
class Solution3527_FindTheMostCommonResponse_Approach2:
    def findCommonResponse(self, responses: List[List[str]]) -> str:
        count = Counter(word for r in responses for word in set(r))
        max_freq = max(count.values())
        return min(word for word, freq in count.items() if freq == max_freq)
```

### 🐍 Python 3: Linear Time, Linear Memory solution — [`Solution3527_FindTheMostCommonResponse_Approach3.py`](./Solution3527_FindTheMostCommonResponse_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-most-common-response/solutions/8559469/)_

```python
class Solution3527_FindTheMostCommonResponse_Approach3:
    def findCommonResponse(self, responses: List[List[str]]) -> str:
        counter = {}

        n = len(responses)

        for i,response in enumerate(responses):

            for word in response:
                if word not in counter:
                    counter[word] = (1,i)
                else:
                    count, last_index = counter[word]
                    if i != last_index:
                        counter[word] = (count + 1, i)


        return min(counter.keys(), key = lambda x: (-counter[x][0], x))
```
