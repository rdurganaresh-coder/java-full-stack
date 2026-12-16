[← Back to Linked Lists](../../README.md)

# 🧩 #2296 — Design a Text Editor (Python)

## 📖 Problem Statement

Design a text editor with a cursor that can do the following:

  * **Add** text to where the cursor is.
  * **Delete** text from where the cursor is (simulating the backspace key).
  * **Move** the cursor either left or right.



When deleting text, only characters to the left of the cursor will be deleted. The cursor will also remain within the actual text and cannot be moved beyond it. More formally, we have that `0 <= cursor.position <= currentText.length` always holds.

Implement the `TextEditor` class:

  * `TextEditor()` Initializes the object with empty text.
  * `void addText(string text)` Appends `text` to where the cursor is. The cursor ends to the right of `text`.
  * `int deleteText(int k)` Deletes `k` characters to the left of the cursor. Returns the number of characters actually deleted.
  * `string cursorLeft(int k)` Moves the cursor to the left `k` times. Returns the last `min(10, len)` characters to the left of the cursor, where `len` is the number of characters to the left of the cursor.
  * `string cursorRight(int k)` Moves the cursor to the right `k` times. Returns the last `min(10, len)` characters to the left of the cursor, where `len` is the number of characters to the left of the cursor.



**Example 1:**
    
    
    **Input**
    ["TextEditor", "addText", "deleteText", "addText", "cursorRight", "cursorLeft", "deleteText", "cursorLeft", "cursorRight"]
    [[], ["leetcode"], [4], ["practice"], [3], [8], [10], [2], [6]]
    **Output**
    [null, null, 4, null, "etpractice", "leet", 4, "", "practi"]
    
    **Explanation**
    TextEditor textEditor = new TextEditor(); // The current text is "|". (The '|' character represents the cursor)
    textEditor.addText("leetcode"); // The current text is "leetcode|".
    textEditor.deleteText(4); // return 4
                              // The current text is "leet|". 
                              // 4 characters were deleted.
    textEditor.addText("practice"); // The current text is "leetpractice|". 
    textEditor.cursorRight(3); // return "etpractice"
                               // The current text is "leetpractice|". 
                               // The cursor cannot be moved beyond the actual text and thus did not move.
                               // "etpractice" is the last 10 characters to the left of the cursor.
    textEditor.cursorLeft(8); // return "leet"
                              // The current text is "leet|practice".
                              // "leet" is the last min(10, 4) = 4 characters to the left of the cursor.
    textEditor.deleteText(10); // return 4
                               // The current text is "|practice".
                               // Only 4 characters were deleted.
    textEditor.cursorLeft(2); // return ""
                              // The current text is "|practice".
                              // The cursor cannot be moved beyond the actual text and thus did not move. 
                              // "" is the last min(10, 0) = 0 characters to the left of the cursor.
    textEditor.cursorRight(6); // return "practi"
                               // The current text is "practi|ce".
                               // "practi" is the last min(10, 6) = 6 characters to the left of the cursor.
    

**Constraints:**

  * `1 <= text.length, k <= 40`
  * `text` consists of lowercase English letters.
  * At most `2 * 10^4` calls **in total** will be made to `addText`, `deleteText`, `cursorLeft` and `cursorRight`.



**Follow-up:** Could you find a solution with time complexity of `O(k)` per call?

---

## 🐍 Python Solutions

**Python tests:** [`Solution2296_DesignATextEditor_test.py`](../../../../../../test/python/linked_list/lc_2296_design_a_text_editor/Solution2296_DesignATextEditor_test.py)

### 🐍 Python 1: [Python3/C++/Java/Go] Double-Linked List - Detailed Explanation — [`Solution2296_DesignATextEditor.py`](./Solution2296_DesignATextEditor.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**1. `Node` Class**

- **Purpose:** Represents a single character in the text.
- **Attributes:**
    - `char`: Stores the character.
    - `prev`: Pointer to the previous `Node`.
    - `next`: Pointer to the next `Node`.

**2. `TextEditor` Class**

- **Purpose:**  Provides the text editor functionality.
- **Attributes:**
    - `head`: Dummy `Node` at the beginning.
    - `tail`: Dummy `Node` at the end.
    - `cursor`:  `Node` pointer for current position.

- **Methods:**

    - **`__init__(self)` (TC: O(1), SC: O(1))**
        - **Purpose:** Initializes an empty text editor.
        - **Logic:**
            - Creates `head` and `tail` dummy nodes.
            - Links the `head` and `tail` nodes to each other.
            - Sets the `cursor` to the `head`, signifying the beginning of the text.

    - **`addText(self, text: str) -> None` (TC: O(text), SC: O(1))**
        - **Purpose:** Inserts the provided `text` at the current cursor position.
        - **Logic:**
            - Iterates through each character (`char`) in the input `text`.
            - For each `char`:
                - Creates a new `Node` containing the `char`.
                - Inserts this new `Node` immediately after the `cursor`. This involves updating the `prev` and `next` pointers of the new node and its surrounding nodes to maintain the integrity of the linked list.
                - Advances the `cursor` to the newly inserted `Node`.

    - **`deleteText(self, k: int) -> int` (TC: O(k), SC: O(1))**
        - **Purpose:** Removes `k` characters located to the left of the cursor.
        - **Logic:**
            - Initializes a `count` variable to track the number of characters actually deleted.
            - Enters a loop that continues as long as `k > 0` and the `cursor` hasn't reached the beginning of the text (`self.head`).
            - Inside the loop:
                - Obtains the `prev_node` (the node to the left of the `cursor`).
                - Removes the `cursor` node by adjusting the `next` pointer of `prev_node` and the `prev` pointer of the node following the `cursor`. This effectively bypasses the `cursor` node, removing it from the list.
                - Moves the `cursor` to the `prev_node`.
                - Decrements `k` and increments `count`.
            - Returns the final `count` of deleted characters.

    - **`cursorLeft(self, k: int) -> str` (TC: O(k), SC: O(1))**
        - **Purpose:** Shifts the cursor `k` positions to the left.
        - **Logic:**
            - Enters a loop that continues as long as `k > 0` and the cursor hasn't reached the beginning of the text (`self.head`).
            - Inside the loop:
                - Moves the cursor to its `prev` node (the node to its left).
                - Decrements `k`.
            - Calls the internal `_get_left_text()` method to obtain the text to the left of the cursor and returns it.

    - **`cursorRight(self, k: int) -> str` (TC: O(k), SC: O(1))**
        - **Purpose:** Shifts the cursor `k` positions to the right.
        - **Logic:**
            - Enters a loop that continues as long as `k > 0` and the cursor hasn't reached the end of the text (`self.cursor.next != self.tail`).
            - Inside the loop:
                - Moves the cursor to its `next` node (the node to its right).
                - Decrements `k`.
            - Calls the internal `_get_left_text()` method to obtain the text to the left of the cursor and returns it.

    - **`_get_left_text(self) -> str` (TC: O(10), SC: O(1))**
        - **Purpose:** An internal helper function that retrieves the text located to the left of the cursor, up to a maximum of 10 characters.
        - **Logic:**
            - Initializes an empty list called `text` to store the characters.
            - Starts from the current `cursor` position.
            - Traverses backwards through the linked list (using `prev` pointers) until it reaches the beginning (`self.head`) or until it has collected 10 characters.
            - For each `Node` encountered during the traversal, its `char` is appended to the `text` list.
            - Finally, the `text` list is reversed (`[::-1]`) to obtain the correct order and joined together into a string using `"".join(text[::-1])`, which is then returned.

**Why Doubly Linked List?**

- **Efficient Insertion and Deletion:** Doubly linked lists excel in scenarios requiring frequent insertion and deletion of elements at arbitrary positions within the list. In the context of a text editor, this translates to efficient handling of character insertions and deletions, which can occur anywhere within the text.

- **Simplified Cursor Movement:**  Doubly linked lists facilitate easy and efficient movement of the cursor. Moving left or right simply involves adjusting the `cursor` pointer to the `prev` or `next` node, respectively. This is a constant-time operation, ensuring smooth and responsive cursor navigation within the text.

**Complexity**

- Time complexity: Detailed can be seen in Code
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: Detailed can be seen in Code
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-a-text-editor/solutions/6209015/)_

```python
class Node:
    def __init__(self, char: str="", prev=None, next=None):
        self.char = char
        self.prev, self.next = prev, next

class TextEditor:

    # TC: O(1), SC: O(1)
    def __init__(self):
        self.head, self.tail = Node(), Node()
        self.head.next = self.tail
        self.tail.prev = self.head
        self.cursor = self.head  # Cursor initially at the beginning

    # TC: O(text), SC: O(1)
    def addText(self, text: str) -> None:
        for char in text:
            new_node = Node(char)
            new_node.prev = self.cursor
            new_node.next = self.cursor.next
            self.cursor.next.prev = new_node
            self.cursor.next = new_node
            self.cursor = new_node

    # TC: O(k), SC: O(1)
    def deleteText(self, k: int) -> int:
        count = 0
        while k > 0 and self.cursor != self.head:
            prev_node = self.cursor.prev
            prev_node.next = self.cursor.next
            self.cursor.next.prev = prev_node
            self.cursor = prev_node
            k -= 1
            count += 1
        return count

    # TC: O(k), SC: O(1)
    def cursorLeft(self, k: int) -> str:
        while k > 0 and self.cursor != self.head:
            self.cursor = self.cursor.prev
            k -= 1
        return self._get_left_text()

    # TC: O(k), SC: O(1)
    def cursorRight(self, k: int) -> str:
        while k > 0 and self.cursor.next != self.tail:
            self.cursor = self.cursor.next
            k -= 1
        return self._get_left_text()

    # we can use memory to save left_text instead
    # TC: O(10), SC: O(1)
    def _get_left_text(self) -> str:
        text = []
        curr = self.cursor
        count = 0
        while curr != self.head and count < 10:
            text.append(curr.char)
            curr = curr.prev
            count += 1
        return "".join(text[::-1])


# Your TextEditor object will be instantiated and called as such:
# obj = TextEditor()
# obj.addText(text)
# param_2 = obj.deleteText(k)
# param_3 = obj.cursorLeft(k)
# param_4 = obj.cursorRight(k)
```
