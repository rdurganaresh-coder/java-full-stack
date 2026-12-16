[← Back to Strings](../../README.md)

# 🧩 #2418 — Sort the People (Python)

## 📖 Problem Statement

You are given an array of strings `names`, and an array `heights` that consists of **distinct** positive integers. Both arrays are of length `n`.

For each index `i`, `names[i]` and `heights[i]` denote the name and height of the `i^th` person.

Return `names` _sorted in**descending** order by the people's heights_.

**Example 1:**
    
    
    **Input:** names = ["Mary","John","Emma"], heights = [180,165,170]
    **Output:** ["Mary","Emma","John"]
    **Explanation:** Mary is the tallest, followed by Emma and John.
    

**Example 2:**
    
    
    **Input:** names = ["Alice","Bob","Bob"], heights = [155,185,150]
    **Output:** ["Bob","Alice","Bob"]
    **Explanation:** The first Bob is the tallest, followed by Alice and the second Bob.
    

**Constraints:**

  * `n == names.length == heights.length`
  * `1 <= n <= 10^3`
  * `1 <= names[i].length <= 20`
  * `1 <= heights[i] <= 10^5`
  * `names[i]` consists of lower and upper case English letters.
  * All the values of `heights` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2418_SortThePeople_Approach1_test.py`](../../../../../../test/python/strings/lc_2418_sort_the_people/Solution2418_SortThePeople_Approach1_test.py) · [`Solution2418_SortThePeople_Approach2_test.py`](../../../../../../test/python/strings/lc_2418_sort_the_people/Solution2418_SortThePeople_Approach2_test.py) · [`Solution2418_SortThePeople_Approach3_test.py`](../../../../../../test/python/strings/lc_2418_sort_the_people/Solution2418_SortThePeople_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2418_SortThePeople_Approach1.py`](./Solution2418_SortThePeople_Approach1.py)

```python
class Solution2418_SortThePeople_Approach1:
    def sortPeople(self, names: List[str], heights: List[int]) -> List[str]:
        number_of_people = len(names)

        # Create a dictionary to store height-name pairs
        height_to_name_map = dict(zip(heights, names))

        sorted_heights = sorted(heights, reverse=True)

        # Create a list of sorted names based on descending heights
        sorted_names = [height_to_name_map[height] for height in sorted_heights]

        return sorted_names
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2418_SortThePeople_Approach2.py`](./Solution2418_SortThePeople_Approach2.py)

```python
class Solution2418_SortThePeople_Approach2:
    def sortPeople(self, names: List[str], heights: List[int]) -> List[str]:
        number_of_people = len(names)

        height_to_name_map = OrderedDict()

        # Populate the OrderedDict with height as key and name as value
        for height, name in zip(heights, names):
            height_to_name_map[height] = name

        # Sort the OrderedDict by height in descending order
        height_to_name_map = OrderedDict(
            sorted(height_to_name_map.items(), reverse=True)
        )

        # Create a list of sorted names based on descending heights
        sorted_names = list(height_to_name_map.values())

        return sorted_names
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2418_SortThePeople_Approach3.py`](./Solution2418_SortThePeople_Approach3.py)

```python
class Solution2418_SortThePeople_Approach3:
    def sortPeople(self, names: List[str], heights: List[int]) -> List[str]:
        number_of_people = len(names)

        # Create a list of indices and sort them based on heights in descending order
        sorted_indices = sorted(
            range(number_of_people), key=lambda i: heights[i], reverse=True
        )

        # Apply the sorted indices to rearrange names
        sorted_names = [names[i] for i in sorted_indices]

        return sorted_names
```
