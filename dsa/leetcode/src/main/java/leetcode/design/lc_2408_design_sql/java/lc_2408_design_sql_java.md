<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2408 — Design SQL

### *Design & Data Structures · Array, Hash Table, String, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2408** | 🟡 Medium | Array, Hash Table, String, Design | [`Solution2408_DesignSql_Approach1.java`](./Solution2408_DesignSql_Approach1.java) · [`Solution2408_DesignSql_Approach2.java`](./Solution2408_DesignSql_Approach2.java) | [Open Problem](https://leetcode.com/problems/design-sql/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Simple Java solution (for updated problem) — [`Solution2408_DesignSql_Approach1.java`](./Solution2408_DesignSql_Approach1.java)

#### 📝 Explanation

This problem has actually been secretly updated... the previous version had less stringent requirements and did not include the exp() method. So while this solution is not ranked great in runtime compared to previous solutions, that's because we're doing more stuff!

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want a map of tables, and each table has a map of rows. Each table also has its own auto-incrementing id and column count. Sounds like we need a HashMap of objects containing metadata and another HashMap.

**Approach**

<!-- Describe your approach to solving the problem. -->
A class Table is created that contains the auto-incrementing id, column count, and map of rows. Because the amount of tables does not change, we can perform an optimization with the HashMap that contains all tables. By specifying the capacity and a load factor of 1, the HashMap will not perform allocations as we add to it.

The rest of the code is self-explanatory. Using HashMaps, you can easily check if something exists and get its value, insert a value, or delete it.

**Complexity**

Time and space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- The constructor and express operation is $$O(n)$$ because we iterate through every table and row.
- The insert, remove, and select operations are $$O(1)$$ due to using HashMaps, and each row in a table has the same number of columns.

_Explanation source: [original post](https://leetcode.com/problems/design-sql/solutions/6296590/)_

```java
import java.util.*;

public class Solution2408_DesignSql_Approach1 {
    class SQL {
    
        // We can simplify things if we store table-specific data in a class.
        private class Table {
            int autoIncId;
            final int columnSize;
            final Map<Integer, List<String>> rows; // Key row id, value List<String>
    
            Table(int columnSize) {
                this.autoIncId = 1; // 1-indexed ids
                this.columnSize = columnSize;
                this.rows = new HashMap<>();
            }
        }
    
        // A HashMap to store all tables (key name, value Table)
        final Map<String, Table> tables;
    
        public SQL(List<String> names, List<Integer> columns) {
            // We can tell HashMap the capacity we need and the load factor. An
            // optimization.
            // Since we do not add any tables, we can have a load factor of 1, where the
            // HashMap will not increase its capacity unless we insert more than capacity
            // (default load factor of 0.75, which would cause an allocation)
            tables = new HashMap<>(names.size(), 1f);
            for (int i = 0; i < names.size(); i++) {
                tables.put(names.get(i), new Table(columns.get(i)));
            }
        }
    
        public boolean ins(String name, List<String> row) {
            var table = tables.get(name);
            if (table == null || table.columnSize != row.size())
                return false;
            table.rows.put(table.autoIncId++, row);
            return true;
        }
    
        public void rmv(String name, int rowId) {
            var table = tables.get(name);
            if (table == null)
                return;
            table.rows.remove(rowId); // Won't do anything if does not exist
        }
    
        public String sel(String name, int rowId, int columnId) {
            var table = tables.get(name);
            if (table == null)
                return "<null>";
            var row = table.rows.get(rowId);
            // They don't tell you this but columnId is 1-indexed
            if (row == null || columnId > row.size())
                return "<null>";
            return row.get(columnId - 1);
        }
    
        public List<String> exp(String name) {
            var table = tables.get(name);
            if (table == null)
                return List.of();
            // EntrySet converts a HashMap into a list of K/V pairs
            var entrySet = table.rows.entrySet();
            // We choose a LinkedList since we will only ever append strings
            List<String> ret = new LinkedList<>();
            for (var row : entrySet) {
                ret.add(row.getKey().toString() + "," + String.join(",", row.getValue()));
            }
            return ret;
        }
    }
    
    /**
     * Your SQL object will be instantiated and called as such:
     * SQL obj = new SQL(names, columns);
     * boolean param_1 = obj.ins(name,row);
     * obj.rmv(name,rowId);
     * String param_3 = obj.sel(name,rowId,columnId);
     * List<String> param_4 = obj.exp(name);
     */
}
```

### 💡 Approach 2: Java | Clean code | Considered edge cases as well. — [`Solution2408_DesignSql_Approach2.java`](./Solution2408_DesignSql_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/design-sql/solutions/6535549/)_

```java
import java.util.*;

public class Solution2408_DesignSql_Approach2 {
    class RowData {
        int nextId;
        Map<Integer, ColumnData> rowData;
    
        RowData(int rowIdx, ColumnData columnData) {
            rowData = new HashMap<>();
            rowData.put(rowIdx, columnData);
        }
    }
    
    class ColumnData {
        int colSize;
        List<String> colValue;
    
        ColumnData(List<String> colValue) {
            this.colValue = colValue;
        }
    }
    
    class SQL {
    
        final String DELIMITER = ",", NULLSTRING = "<null>";
        Map<String, RowData> table;
    
        public SQL(List<String> names, List<Integer> columns) {
            table = new HashMap<>();
            for(int i = 0; i < names.size(); i++) {
                ColumnData columnData = new ColumnData(new ArrayList<>());
                columnData.colSize = columns.get(i);
                // Keeping an additional row to check if 
                // column input are in sync with table column size
                RowData rowData = new RowData(0, columnData); 
                rowData.nextId = 1; // Ids are 1 indexed based
                table.put(names.get(i), rowData);
            }
        }
        
        public boolean ins(String name, List<String> row) {
            RowData boxedRowData = this.table.get(name);
            if(boxedRowData == null) {
                return false;
            }
            ColumnData columnData = boxedRowData.rowData.get(0);
            int requiredColumnSize = columnData.colSize;
            if(row.size() != requiredColumnSize) {
                return false;
            }
            ColumnData newColumnData = new ColumnData(row);
            boxedRowData.rowData.put(boxedRowData.nextId, newColumnData);
            boxedRowData.nextId++;
            return true;
        }
        
        public void rmv(String name, int rowId) {
            RowData boxedRowData = this.table.get(name);
            if(boxedRowData == null) {
                return;
            }
            Map<Integer, ColumnData> rowData = boxedRowData.rowData;
            rowData.remove(rowId);
        }
        
        public String sel(String name, int rowId, int columnId) {
            RowData boxedRowData = this.table.get(name);
            if(boxedRowData == null) {
                return this.NULLSTRING;
            }
            Map<Integer, ColumnData> rowData = boxedRowData.rowData;
            ColumnData column = rowData.get(rowId);
            if(column == null) {
                return this.NULLSTRING;
            }
            if(column.colValue.size() <= columnId - 1) {
                return this.NULLSTRING;
            }
            return column.colValue.get(columnId - 1);
        }
        
        public List<String> exp(String name) {
            List<String> ans = new ArrayList<>();
            RowData boxedRowData = this.table.get(name);
            if(boxedRowData == null) {
                return ans;
            }
            Map<Integer, ColumnData> rowData = boxedRowData.rowData;
            for(Map.Entry<Integer, ColumnData> entry: rowData.entrySet()) {
                int rowId = entry.getKey();
                if(rowId != 0) {
                    ColumnData column = entry.getValue();
                    StringBuilder sb = new StringBuilder(Integer.toString(rowId));
                    List<String> columnValue = column.colValue;
                    for(String val: columnValue) {
                        sb.append(this.DELIMITER).append(val);
                    }
                    ans.add(sb.toString());
                }
            }
            return ans;
        }
    }
    
    /**
     * Your SQL object will be instantiated and called as such:
     * SQL obj = new SQL(names, columns);
     * boolean param_1 = obj.ins(name,row);
     * obj.rmv(name,rowId);
     * String param_3 = obj.sel(name,rowId,columnId);
     * List<String> param_4 = obj.exp(name);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2408_DesignSql_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_2408_design_sql/java/Solution2408_DesignSql_Approach1Test.java)
- [`Solution2408_DesignSql_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_2408_design_sql/java/Solution2408_DesignSql_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
