[← Back to Design & Data Structures](../../README.md)

# 🧩 #2671 — Frequency Tracker (Python)

## 📖 Problem Statement

Design a data structure that keeps track of the values in it and answers some queries regarding their frequencies.

Implement the `FrequencyTracker` class.

  * `FrequencyTracker()`: Initializes the `FrequencyTracker` object with an empty array initially.
  * `void add(int number)`: Adds `number` to the data structure.
  * `void deleteOne(int number)`: Deletes **one** occurrence of `number` from the data structure. The data structure **may not contain** `number`, and in this case nothing is deleted.
  * `bool hasFrequency(int frequency)`: Returns `true` if there is a number in the data structure that occurs `frequency` number of times, otherwise, it returns `false`.



**Example 1:**
    
    
    **Input**
    ["FrequencyTracker", "add", "add", "hasFrequency"]
    [[], [3], [3], [2]]
    **Output**
    [null, null, null, true]
    
    **Explanation**
    FrequencyTracker frequencyTracker = new FrequencyTracker();
    frequencyTracker.add(3); // The data structure now contains [3]
    frequencyTracker.add(3); // The data structure now contains [3, 3]
    frequencyTracker.hasFrequency(2); // Returns true, because 3 occurs twice
    
    

**Example 2:**
    
    
    **Input**
    ["FrequencyTracker", "add", "deleteOne", "hasFrequency"]
    [[], [1], [1], [1]]
    **Output**
    [null, null, null, false]
    
    **Explanation**
    FrequencyTracker frequencyTracker = new FrequencyTracker();
    frequencyTracker.add(1); // The data structure now contains [1]
    frequencyTracker.deleteOne(1); // The data structure becomes empty []
    frequencyTracker.hasFrequency(1); // Returns false, because the data structure is empty
    
    

**Example 3:**
    
    
    **Input**
    ["FrequencyTracker", "hasFrequency", "add", "hasFrequency"]
    [[], [2], [3], [1]]
    **Output**
    [null, false, null, true]
    
    **Explanation**
    FrequencyTracker frequencyTracker = new FrequencyTracker();
    frequencyTracker.hasFrequency(2); // Returns false, because the data structure is empty
    frequencyTracker.add(3); // The data structure now contains [3]
    frequencyTracker.hasFrequency(1); // Returns true, because 3 occurs once
    
    

**Constraints:**

  * `1 <= number <= 10^5`
  * `1 <= frequency <= 10^5`
  * At most, `2 * 10^5` calls will be made to `add`, `deleteOne`, and `hasFrequency` in **total**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2671_FrequencyTracker_test.py`](../../../../../../test/python/design/lc_2671_frequency_tracker/Solution2671_FrequencyTracker_test.py)

### 🐍 Python 1: Python Elegant & Short | O(1) | Two Hash Tables — [`Solution2671_FrequencyTracker.py`](./Solution2671_FrequencyTracker.py)

#### 📝 Explanation

**Complexity**

- Time complexity (each operation): $$O(1)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/frequency-tracker/solutions/3506165/)_

```python
class FrequencyTracker:

    def __init__(self):
        self.count = defaultdict(int)
        self.freq = defaultdict(int)

    def add(self, number: int):
        self.freq[self.count[number]] -= 1
        self.count[number] += 1
        self.freq[self.count[number]] += 1

    def deleteOne(self, number: int):
        if self.count[number] > 0:
            self.freq[self.count[number]] -= 1
            self.count[number] -= 1
            self.freq[self.count[number]] += 1

    def hasFrequency(self, frequency: int) -> bool:
        return self.freq[frequency] > 0
```
