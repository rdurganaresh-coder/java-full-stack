package leetcode.design.lc_2408_design_sql.java;

// Problem: Design SQL
// Approach 2/2: Java | Clean code | Considered edge cases as well.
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
