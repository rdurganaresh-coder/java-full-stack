package leetcode.design.lc_2408_design_sql.java;

// Problem: Design SQL
// Approach 1/2: Simple Java solution (for updated problem)
// Source: https://leetcode.com/problems/design-sql/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2408 - Design SQL (Medium)
 *
 * You are given two string arrays, names and columns, both of size n. The i^th table is represented by the
 * name names[i] and contains columns[i] number of columns.
 *
 * You need to implement a class that supports the following operations:
 *
 * - Insert a row in a specific table with an id assigned using an auto-increment method, where the id of
 * the first inserted row is 1, and the id of each new row inserted into the same table is one greater than
 * the id of the last inserted row, even if the last row was removed.
 *
 * - Remove a row from a specific table. Removing a row does not affect the id of the next inserted row.
 *
 * - Select a specific cell from any table and return its value.
 *
 * - Export all rows from any table in csv format.
 *
 * Implement the SQL class:
 *
 * - SQL(String[] names, int[] columns)
 *
 * - Creates the n tables.
 *
 * - bool ins(String name, String[] row)
 *
 * - Inserts row into the table name and returns true.
 *
 * - If row.length does not match the expected number of columns, or name is not a valid table, returns
 * false without any insertion.
 *
 * - void rmv(String name, int rowId)
 *
 * - Removes the row rowId from the table name.
 *
 * - If name is not a valid table or there is no row with id rowId, no removal is performed.
 *
 * - String sel(String name, int rowId, int columnId)
 *
 * - Returns the value of the cell at the specified rowId and columnId in the table name.
 *
 * - If name is not a valid table, or the cell (rowId, columnId) is invalid, returns "<null>".
 *
 * - String[] exp(String name)
 *
 * - Returns the rows present in the table name.
 *
 * - If name is not a valid table, returns an empty array. Each row is represented as a string, with each
 * cell value (including the row's id) separated by a ",".
 *
 * Example 1:
 *
 * Input:
 *
 * ["SQL","ins","sel","ins","exp","rmv","sel","exp"]
 * [[["one","two","three"],[2,3,1]],["two",["first","second","third"]],["two",1,3],["two",["fourth","fifth",
 * "sixth"]],["two"],["two",1],["two",2,2],["two"]]
 *
 * Output:
 *
 * [null,true,"third",true,["1,first,second,third","2,fourth,fifth,sixth"],null,"fifth",["2,fourth,fifth,sixth"]]
 *
 * Explanation:
 *
 * // Creates three tables.
 * SQL sql = new SQL(["one", "two", "three"], [2, 3, 1]);
 *
 * // Adds a row to the table "two" with id 1. Returns True.
 * sql.ins("two", ["first", "second", "third"]);
 *
 * // Returns the value "third" from the third column
 * // in the row with id 1 of the table "two".
 * sql.sel("two", 1, 3);
 *
 * // Adds another row to the table "two" with id 2. Returns True.
 * sql.ins("two", ["fourth", "fifth", "sixth"]);
 *
 * // Exports the rows of the table "two".
 * // Currently, the table has 2 rows with ids 1 and 2.
 * sql.exp("two");
 *
 * // Removes the first row of the table "two". Note that the second row
 * // will still have the id 2.
 * sql.rmv("two", 1);
 *
 * // Returns the value "fifth" from the second column
 * // in the row with id 2 of the table "two".
 * sql.sel("two", 2, 2);
 *
 * // Exports the rows of the table "two".
 * // Currently, the table has 1 row with id 2.
 * sql.exp("two");
 *
 * Example 2:
 *
 * Input:
 *
 * ["SQL","ins","sel","rmv","sel","ins","ins"]
 * [[["one","two","three"],[2,3,1]],["two",["first","second","third"]],["two",1,3],["two",1],["two",1,2],["t
 * wo",["fourth","fifth"]],["two",["fourth","fifth","sixth"]]]
 *
 * Output:
 *
 * [null,true,"third",null,"<null>",false,true]
 *
 * Explanation:
 *
 * // Creates three tables.
 * SQL sQL = new SQL(["one", "two", "three"], [2, 3, 1]);
 *
 * // Adds a row to the table "two" with id 1. Returns True.
 * sQL.ins("two", ["first", "second", "third"]);
 *
 * // Returns the value "third" from the third column
 * // in the row with id 1 of the table "two".
 * sQL.sel("two", 1, 3);
 *
 * // Removes the first row of the table "two".
 * sQL.rmv("two", 1);
 *
 * // Returns "<null>" as the cell with id 1
 * // has been removed from table "two".
 * sQL.sel("two", 1, 2);
 *
 * // Returns False as number of columns are not correct.
 * sQL.ins("two", ["fourth", "fifth"]);
 *
 * // Adds a row to the table "two" with id 2. Returns True.
 * sQL.ins("two", ["fourth", "fifth", "sixth"]);
 *
 * Constraints:
 *
 * - n == names.length == columns.length
 *
 * - 1 <= n <= 10^4
 *
 * - 1 <= names[i].length, row[i].length, name.length <= 10
 *
 * - names[i], row[i], and name consist only of lowercase English letters.
 *
 * - 1 <= columns[i] <= 10
 *
 * - 1 <= row.length <= 10
 *
 * - All names[i] are distinct.
 *
 * - At most 2000 calls will be made to ins and rmv.
 *
 * - At most 10^4 calls will be made to sel.
 *
 * - At most 500 calls will be made to exp.
 *
 * Follow-up: Which approach would you choose if the table might become sparse due to many deletions, and
 * why? Consider the impact on memory usage and performance.
 */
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
