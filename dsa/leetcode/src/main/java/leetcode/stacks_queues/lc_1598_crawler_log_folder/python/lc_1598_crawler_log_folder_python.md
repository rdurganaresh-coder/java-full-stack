[← Back to Stacks & Queues](../../README.md)

# 🧩 #1598 — Crawler Log Folder (Python)

## 📖 Problem Statement

The Leetcode file system keeps a log each time some user performs a _change folder_ operation.

The operations are described below:

  * `"../"` : Move to the parent folder of the current folder. (If you are already in the main folder, **remain in the same folder**).
  * `"./"` : Remain in the same folder.
  * `"x/"` : Move to the child folder named `x` (This folder is **guaranteed to always exist**).



You are given a list of strings `logs` where `logs[i]` is the operation performed by the user at the `i^th` step.

The file system starts in the main folder, then the operations in `logs` are performed.

Return _the minimum number of operations needed to go back to the main folder after the change folder operations._

**Example 1:**

![](../java/images/lc_1598_crawler_log_folder_img1.png)
    
    
    **Input:** logs = ["d1/","d2/","../","d21/","./"]
    **Output:** 2
    **Explanation:** Use this change folder operation "../" 2 times and go back to the main folder.
    

**Example 2:**

![](../java/images/lc_1598_crawler_log_folder_img2.png)
    
    
    **Input:** logs = ["d1/","d2/","./","d3/","../","d31/"]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** logs = ["d1/","../","../","../"]
    **Output:** 0
    

**Constraints:**

  * `1 <= logs.length <= 10^3`
  * `2 <= logs[i].length <= 10`
  * `logs[i]` contains lowercase English letters, digits, `'.'`, and `'/'`.
  * `logs[i]` follows the format described in the statement.
  * Folder names consist of lowercase English letters and digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1598_CrawlerLogFolder_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1598_crawler_log_folder/Solution1598_CrawlerLogFolder_Approach1_test.py) · [`Solution1598_CrawlerLogFolder_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1598_crawler_log_folder/Solution1598_CrawlerLogFolder_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1598_CrawlerLogFolder_Approach1.py`](./Solution1598_CrawlerLogFolder_Approach1.py)

```python
class Solution1598_CrawlerLogFolder_Approach1:
    def minOperations(self, logs: List[str]) -> int:
        folder_depth = 0

        # Iterate through each log operation
        for current_operation in logs:
            # Go up one directory if "../" is encountered, but don't go above the root
            if current_operation == "../":
                folder_depth = max(0, folder_depth - 1)
            # Increase depth if the log is not 'stay in the current directory'
            elif current_operation != "./":
                # Go down one directory
                folder_depth += 1
            # Ignore "./" operations as they don't change the current folder

        return folder_depth
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1598_CrawlerLogFolder_Approach2.py`](./Solution1598_CrawlerLogFolder_Approach2.py)

```python
class Solution1598_CrawlerLogFolder_Approach2:
    def minOperations(self, logs: List[str]) -> int:
        folder_stack = []

        for current_operation in logs:
            if current_operation == "../":
                # Move up to parent directory if not already at main folder
                if folder_stack:
                    folder_stack.pop()
            elif current_operation != "./":
                # Enter a new folder
                folder_stack.append(current_operation)
            # Ignore "./" operations as they don't change the current folder
        # The stack size represents the number of folders deep we are
        return len(folder_stack)
```
