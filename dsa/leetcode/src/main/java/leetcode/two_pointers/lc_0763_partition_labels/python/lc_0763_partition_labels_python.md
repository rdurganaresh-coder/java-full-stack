[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #763 — Partition Labels (Python)

## 📖 Problem Statement

You are given a string `s`. We want to partition the string into as many parts as possible so that each letter appears in at most one part. For example, the string `"ababcc"` can be partitioned into `["abab", "cc"]`, but partitions such as `["aba", "bcc"]` or `["ab", "ab", "cc"]` are invalid.

Note that the partition is done so that after concatenating all the parts in order, the resultant string should be `s`.

Return _a list of integers representing the size of these parts_.

**Example 1:**
    
    
    **Input:** s = "ababcbacadefegdehijhklij"
    **Output:** [9,7,8]
    **Explanation:**
    The partition is "ababcbaca", "defegde", "hijhklij".
    This is a partition so that each letter appears in at most one part.
    A partition like "ababcbacadefegde", "hijhklij" is incorrect, because it splits s into less parts.
    

**Example 2:**
    
    
    **Input:** s = "eccbbbbdec"
    **Output:** [10]
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0763_PartitionLabels_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0763_partition_labels/Solution0763_PartitionLabels_Approach1_test.py) · [`Solution0763_PartitionLabels_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0763_partition_labels/Solution0763_PartitionLabels_Approach2_test.py) · [`Solution0763_PartitionLabels_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0763_partition_labels/Solution0763_PartitionLabels_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0763_PartitionLabels_Approach1.py`](./Solution0763_PartitionLabels_Approach1.py)

```python
class Solution0763_PartitionLabels_Approach1:
    def partitionLabels(self, s: str) -> List[int]:
        # Stores the last index of each character in 's'
        last_occurrence = [0] * 26
        for i, char in enumerate(s):
            last_occurrence[ord(char) - ord("a")] = i

        partition_end = 0
        partition_start = 0
        partition_sizes = []

        for i, char in enumerate(s):
            partition_end = max(
                partition_end, last_occurrence[ord(char) - ord("a")]
            )
            # End of the current partition
            if i == partition_end:
                partition_sizes.append(i - partition_start + 1)
                partition_start = i + 1

        return partition_sizes
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0763_PartitionLabels_Approach2.py`](./Solution0763_PartitionLabels_Approach2.py)

```python
class Solution0763_PartitionLabels_Approach2:
    def partitionLabels(self, s: str) -> List[int]:
        partition_sizes = []
        last_occurrence = [0] * 26
        first_occurrence = [-1] * 26

        partition_start, partition_end = 0, 0

        # Store the last occurrence index of each character
        for i, char in enumerate(s):
            last_occurrence[ord(char) - ord("a")] = i

        for i, char in enumerate(s):
            index = ord(char) - ord("a")

            # Store the first occurrence index of each character (if not set)
            if first_occurrence[index] == -1:
                first_occurrence[index] = i

            # If we find a new partition start
            if partition_end < first_occurrence[index]:
                partition_sizes.append(partition_end - partition_start + 1)
                partition_start = i
                partition_end = i

            # Update partition end boundary
            partition_end = max(partition_end, last_occurrence[index])

        # Add the last partition if it exists
        if partition_end - partition_start + 1 > 0:
            partition_sizes.append(partition_end - partition_start + 1)

        return partition_sizes
```

### 🐍 Python 3: ✔️ Easy | Python | C++ | Java | JS | C# | Go | Rust | Kotlin | Swift | PHP — [`Solution0763_PartitionLabels_Approach3.py`](./Solution0763_PartitionLabels_Approach3.py)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

The key insight is that if a character appears at positions i and j, then all characters at positions between i and j must be in the same partition as this character. This is because we can't split a partition between the first and last occurrence of any character.
This means we need to:
  - Find the last occurrence of each character
  - For each position in the string, determine the furthest position we need to extend our current partition to include all required characters

**Approach**

1. Create a map to store the last occurrence of each character
2. Iterate through the string
3. For each position, update the end boundary of the current partition based on the last occurrence of the current character
4. If we've reached the end boundary of our current partition, it means we've included all necessary characters for this partition, so we add its length to our result

**Complexity**

- Time complexity: `O(n)`, where n is the length of the string

- Space complexity: `O(k)`, where k is the number of unique characters in the string

_Explanation source: [original post](https://leetcode.com/problems/partition-labels/solutions/6594160/)_

```python
class Solution0763_PartitionLabels_Approach3:
    def partitionLabels(self, s: str) -> List[int]:
        last_occurrence = {}

        for i, char in enumerate(s):
            last_occurrence[char] = i

        result = []
        start = 0
        end = 0

        for i, char in enumerate(s):
            end = max(end, last_occurrence[char])

            if i == end:
                result.append(end - start + 1)
                start = i + 1

        return result
```
