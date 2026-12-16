[← Back to Design & Data Structures](../../README.md)

# 🧩 #2408 — Design SQL (Python)

## 📖 Problem Statement

You are given two string arrays, `names` and `columns`, both of size `n`. The `i^th` table is represented by the name `names[i]` and contains `columns[i]` number of columns.

You need to implement a class that supports the following **operations** :

  * **Insert** a row in a specific table with an id assigned using an _auto-increment_ method, where the id of the first inserted row is 1, and the id of each _new_ row inserted into the same table is **one greater** than the id of the **last inserted** row, even if the last row was _removed_.
  * **Remove** a row from a specific table. Removing a row **does not** affect the id of the next inserted row.
  * **Select** a specific cell from any table and return its value.
  * **Export** all rows from any table in csv format.



Implement the `SQL` class:

  * `SQL(String[] names, int[] columns)`
    * Creates the `n` tables.
  * `bool ins(String name, String[] row)`
    * Inserts `row` into the table `name` and returns `true`.
    * If `row.length` **does not** match the expected number of columns, or `name` is **not** a valid table, returns `false` without any insertion.
  * `void rmv(String name, int rowId)`
    * Removes the row `rowId` from the table `name`.
    * If `name` is **not** a valid table or there is no row with id `rowId`, no removal is performed.
  * `String sel(String name, int rowId, int columnId)`
    * Returns the value of the cell at the specified `rowId` and `columnId` in the table `name`.
    * If `name` is **not** a valid table, or the cell `(rowId, columnId)` is **invalid** , returns `"<null>"`.
  * `String[] exp(String name)`
    * Returns the rows present in the table `name`.
    * If name is **not** a valid table, returns an empty array. Each row is represented as a string, with each cell value (**including** the row's id) separated by a `","`.



**Example 1:**

**Input:**
    
    
    ["SQL","ins","sel","ins","exp","rmv","sel","exp"]
    [[["one","two","three"],[2,3,1]],["two",["first","second","third"]],["two",1,3],["two",["fourth","fifth","sixth"]],["two"],["two",1],["two",2,2],["two"]]
    

**Output:**
    
    
    [null,true,"third",true,["1,first,second,third","2,fourth,fifth,sixth"],null,"fifth",["2,fourth,fifth,sixth"]]

**Explanation:**
    
    
    // Creates three tables.
    SQL sql = new SQL(["one", "two", "three"], [2, 3, 1]);
    
    // Adds a row to the table "two" with id 1. Returns True.
    sql.ins("two", ["first", "second", "third"]);
    
    // Returns the value "third" from the third column
    // in the row with id 1 of the table "two".
    sql.sel("two", 1, 3);
    
    // Adds another row to the table "two" with id 2. Returns True.
    sql.ins("two", ["fourth", "fifth", "sixth"]);
    
    // Exports the rows of the table "two".
    // Currently, the table has 2 rows with ids 1 and 2.
    sql.exp("two");
    
    // Removes the first row of the table "two". Note that the second row
    // will still have the id 2.
    sql.rmv("two", 1);
    
    // Returns the value "fifth" from the second column
    // in the row with id 2 of the table "two".
    sql.sel("two", 2, 2);
    
    // Exports the rows of the table "two".
    // Currently, the table has 1 row with id 2.
    sql.exp("two");
    

**Example 2:**

**Input:**
    
    
    ["SQL","ins","sel","rmv","sel","ins","ins"]
    [[["one","two","three"],[2,3,1]],["two",["first","second","third"]],["two",1,3],["two",1],["two",1,2],["two",["fourth","fifth"]],["two",["fourth","fifth","sixth"]]]
    

**Output:**
    
    
    [null,true,"third",null,"<null>",false,true]
    

**Explanation:**
    
    
    // Creates three tables.
    SQL sQL = new SQL(["one", "two", "three"], [2, 3, 1]); 
    
    // Adds a row to the table "two" with id 1. Returns True. 
    sQL.ins("two", ["first", "second", "third"]); 
    
    // Returns the value "third" from the third column 
    // in the row with id 1 of the table "two".
    sQL.sel("two", 1, 3); 
    
    // Removes the first row of the table "two".
    sQL.rmv("two", 1); 
    
    // Returns "<null>" as the cell with id 1 
    // has been removed from table "two".
    sQL.sel("two", 1, 2); 
    
    // Returns False as number of columns are not correct.
    sQL.ins("two", ["fourth", "fifth"]); 
    
    // Adds a row to the table "two" with id 2. Returns True.
    sQL.ins("two", ["fourth", "fifth", "sixth"]); 
    

**Constraints:**

  * `n == names.length == columns.length`
  * `1 <= n <= 10^4`
  * `1 <= names[i].length, row[i].length, name.length <= 10`
  * `names[i]`, `row[i]`, and `name` consist only of lowercase English letters.
  * `1 <= columns[i] <= 10`
  * `1 <= row.length <= 10`
  * All `names[i]` are **distinct**.
  * At most `2000` calls will be made to `ins` and `rmv`.
  * At most `10^4` calls will be made to `sel`.
  * At most `500` calls will be made to `exp`.



**Follow-up:** Which approach would you choose if the table might become sparse due to many deletions, and why? Consider the impact on memory usage and performance.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2408_DesignSql_Approach1_test.py`](../../../../../../test/python/design/lc_2408_design_sql/Solution2408_DesignSql_Approach1_test.py) · [`Solution2408_DesignSql_Approach2_test.py`](../../../../../../test/python/design/lc_2408_design_sql/Solution2408_DesignSql_Approach2_test.py) · [`Solution2408_DesignSql_Approach3_test.py`](../../../../../../test/python/design/lc_2408_design_sql/Solution2408_DesignSql_Approach3_test.py)

### 🐍 Python 1: Using dictionary within dictionary | defaultdict(dict) | 😁✌️ — [`Solution2408_DesignSql_Approach1.py`](./Solution2408_DesignSql_Approach1.py)

```python
class SQL:

    def __init__(self, names: List[str], columns: List[int]):
        self.res = defaultdict(dict)
        self.temp = defaultdict(int)
        self.col = defaultdict(int)


        for i in range(len(names)):
            self.temp[names[i]] = 0
            self.col[names[i]] = columns[i]


        #print(self.res)

    def ins(self, name: str, row: List[str]) -> bool:
        if name not in self.col or len(row) != self.col[name]:
            return False

        self.temp[name] += 1
        self.res[name][self.temp[name]] = row
        return True


    def rmv(self, name: str, rowId: int) -> None:
        if rowId in self.res[name]:
            del self.res[name][rowId]


    def sel(self, name: str, rowId: int, columnId: int) -> str:
        if name in self.res and rowId in self.res[name] and 0 <= columnId - 1 < self.col[name]:
            return self.res[name][rowId][columnId - 1]

        return "<null>"

    def exp(self, name: str) -> List[str]:
        ans = []
        for i in self.res[name]:
            ans.append(','.join([str(i)] + self.res[name][i]))

        return ans

# Your SQL object will be instantiated and called as such:
# obj = SQL(names, columns)
# param_1 = obj.ins(name,row)
# obj.rmv(name,rowId)
# param_3 = obj.sel(name,rowId,columnId)
# param_4 = obj.exp(name)
```

### 🐍 Python 2: 2025-07-02 Simple Python implementation — [`Solution2408_DesignSql_Approach2.py`](./Solution2408_DesignSql_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The question states that we are mimicing a SQL table and will be inserting, removing, and selecting based on table name, row id, and row id + column id.

Based on the problem statment, we can meet requirements and reduce time complexity using dictionaries to facilitate key based look ups.

**Approach**

<!-- Describe your approach to solving the problem. -->

The approach is to create store an in memory dictionary that maps table names to tables, where the tables can be either a python dictionary or an object. In this case I used an table object.

The table object (or dictionary) will contain the number of columns, the current row_count, and the dictionary for our rows.

**Constructor**

In the contructor we initialize the tables by iterating over the names and columns array and instantiating the objects, we could also lazily instantiate them but that adds complexity to the implementation of the methods.

**ins**

Inserting with this structure is straight forward, we check if the table name exists and that the provided row is the same length as the number of columns for the table. If so we increment the row_count for the table and add a new key value pair to the table.rows dictionary, where the key is the row id and the value is the provided row data.

**rmv**

The problem states that removing rows doesn't change what the next row id will be, so in this case we fetch the table, checking to ensure it exists, and then delete the provided row id from the table.rows dictionary.

**sel**

Fetch the table, checking to ensure it exists, and return the value at the provided row id and column index. Because we are storing the row as a list, finding the value is a straight forward dictionary key look up followed by an array index operation. We wrap the attempt in a try/catch block in case the row id or column index are invalid and return the null value per the problem statement.

Note that the column id is 1 indexed, not 0, so we must subtract 1 from the column id before indexing into the list.

**exp**

Fetch the table, checking to ensure it exists.

Iterate the rows dictionary in the table and merge them into a comma separated string with the id and append to the result list.

While not a requirement for this problem, if the tables were arbitrarly large it may be better to use a generator.

**Complexity**

- \_\_init\_\_
  - Time: O(n) as we iterate over the list of names and columns. As I mentioned in the write up, we could lazily init the tables on demand in the subsequent methods.
  - Space: O(n), we are storing n tables in memory.
- ins
  - Time: O(1), look ups and inserts into dictionarys are O(1) time
  - Space: O(1), no additional space is used
- rmv
  - Time: O(1), removal from dictionaries is O(1)
  - Space: O(1)
- sel
  - Time: O(1), look ups in dictionaries and direct array indexing are constant time.
  - Space: O(1), no new space is allocated.
- exp
  - Time: O(r * c) where r is the number of rows in the table, we iterate over each of them, and c is the number of columns, we have to join the data into a string
  - Space: O(r) we create a result array that stores r strings

_Explanation source: [original post](https://leetcode.com/problems/design-sql/solutions/6912826/)_

```python
class Table:
    def __init__(self, name: str, columns: int, rows: Dict, row_count: int = 0):
        self.name = name
        self.columns = columns
        self.rows = rows
        self.row_count = row_count
        return

class SQL:

    def __init__(self, names: List[str], columns: List[int]):
        """
        two string arrays, names and columns, both of size n.

        The ith table is represented by the name names[i] and contains columns[i] number of columns
        """
        self.names = names
        self.columns = columns
        self.data = {}

        for i in range(0, len(self.names)):
            self.data[self.names[i]] = Table(
                self.names[i],
                self.columns[i],
                {}
            )
        return

    def ins(self, name: str, row: List[str]) -> bool:
        """
        Inserts row into the table name and returns true.
        If row.length does not match the expected number of columns, or name is not a valid table,
        returns false without any insertion.
        """
        table = self.data.get(name, None)
        if table is None:
            return False
        if len(row) != table.columns:
            return False
        table.row_count += 1
        table.rows[table.row_count] = row

        return True

    def rmv(self, name: str, rowId: int) -> None:
        """
        Removes the row rowId from the table name.
        If name is not a valid table or there is no row with id rowId, no removal is performed.
        """
        table = self.data.get(name, None)
        if table is None:
            return

        if rowId in table.rows:
            del table.rows[rowId]
        return

    def sel(self, name: str, rowId: int, columnId: int) -> str:
        """
        Returns the value of the cell at the specified rowId and columnId in the table name.
        If name is not a valid table, or the cell (rowId, columnId) is invalid, returns "<null>".
        """
        null = "<null>"
        table = self.data.get(name, None)
        if table is None:
            return null

        if rowId not in table.rows:
            return null

        try:
            return table.rows[rowId][columnId-1]
        except Exception:
            return null

    def exp(self, name: str) -> List[str]:
        """
        Returns the rows present in the table name.
        If name is not a valid table, returns an empty array.
        Each row is represented as a string, with each cell value (including the row's id) separated by a ",".
        """
        table = self.data.get(name, None)
        if table is None:
            return []

        result = []

        for row_id, row in table.rows.items():
            row_str = ",".join(row)
            result.append(f"{row_id},{row_str}")
        return result

# Your SQL object will be instantiated and called as such:
# obj = SQL(names, columns)
# param_1 = obj.ins(name,row)
# obj.rmv(name,rowId)
# param_3 = obj.sel(name,rowId,columnId)
# param_4 = obj.exp(name)
```

### 🐍 Python 3: Python easy solution — [`Solution2408_DesignSql_Approach3.py`](./Solution2408_DesignSql_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-sql/solutions/6933777/)_

```python
class SQL:

    def __init__(self, names: List[str], columns: List[int]):
        self.t = {}
        self.ids = {}
        self.ncolumns = {}
        for i, name in enumerate(names):
            self.ncolumns[name] = columns[i]
            self.t[name] = {}
            self.ids[name] = 1

    def ins(self, name: str, row: List[str]) -> bool:
        if name not in self.t:
            return False
        if len(row) != self.ncolumns[name]:
            return False
        avail_id = self.ids[name]
        self.ids[name] +=1
        self.t[name][avail_id] = row
        return True

    def rmv(self, name: str, rowId: int) -> None:
        if name not in self.t:
            return
        if rowId not in self.t[name]:
            return
        del self.t[name][rowId]
        return

    def sel(self, name: str, rowId: int, columnId: int) -> str:
        if name not in self.t:
            return "<null>"
        if rowId not in self.t[name]:
            return "<null>"
        if columnId -1 >= self.ncolumns[name]:
            return "<null>"
        return self.t[name][rowId][columnId-1]

    def exp(self, name: str) -> List[str]:
        if name not in self.t:
            return []
        rowids = sorted(self.t[name])
        res = []
        for rowid in rowids:
            res.append(str(rowid)+"," + ",".join(self.t[name][rowid]))
        return res


# Your SQL object will be instantiated and called as such:
# obj = SQL(names, columns)
# param_1 = obj.ins(name,row)
# obj.rmv(name,rowId)
# param_3 = obj.sel(name,rowId,columnId)
# param_4 = obj.exp(name)
```
