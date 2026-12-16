[← Back to Binary Search](../../README.md)

# 🧩 #1146 — Snapshot Array (Python)

## 📖 Problem Statement

Implement a SnapshotArray that supports the following interface:

  * `SnapshotArray(int length)` initializes an array-like data structure with the given length. **Initially, each element equals 0**.
  * `void set(index, val)` sets the element at the given `index` to be equal to `val`.
  * `int snap()` takes a snapshot of the array and returns the `snap_id`: the total number of times we called `snap()` minus `1`.
  * `int get(index, snap_id)` returns the value at the given `index`, at the time we took the snapshot with the given `snap_id`



**Example 1:**
    
    
    **Input:** ["SnapshotArray","set","snap","set","get"]
    [[3],[0,5],[],[0,6],[0,0]]
    **Output:** [null,null,0,null,5]
    **Explanation:**
    SnapshotArray snapshotArr = new SnapshotArray(3); // set the length to be 3
    snapshotArr.set(0,5);  // Set array[0] = 5
    snapshotArr.snap();  // Take a snapshot, return snap_id = 0
    snapshotArr.set(0,6);
    snapshotArr.get(0,0);  // Get the value of array[0] with snap_id = 0, return 5

**Constraints:**

  * `1 <= length <= 5 * 10^4`
  * `0 <= index < length`
  * `0 <= val <= 10^9`
  * `0 <= snap_id < `(the total number of times we call `snap()`)
  * At most `5 * 10^4` calls will be made to `set`, `snap`, and `get`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1146_SnapshotArray_test.py`](../../../../../../test/python/binary_search/lc_1146_snapshot_array/Solution1146_SnapshotArray_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1146_SnapshotArray.py`](./Solution1146_SnapshotArray.py)

```python
class SnapshotArray:

    def __init__(self, length: int):
        self.id = 0
        self.history_records = [[[0, 0]] for _ in range(length)]

    def set(self, index: int, val: int) -> None:
        self.history_records[index].append([self.id, val])

    def snap(self) -> int:
        self.id += 1
        return self.id - 1

    def get(self, index: int, snap_id: int) -> int:
        snap_index = bisect.bisect_right(self.history_records[index], [snap_id, 10 ** 9])
        return self.history_records[index][snap_index - 1][1]
```
