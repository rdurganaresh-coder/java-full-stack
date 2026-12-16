package leetcode.strings.lc_1452_people_whose_list_of_favorite_companies_is_not_a_subset_of_ano.java;

// Problem: People Whose List of Favorite Companies Is Not a Subset of Another List
// Approach 2/2: RabinKarp Hashing
// Source: https://leetcode.com/problems/people-whose-list-of-favorite-companies-is-not-a-subset-of-another-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1452 - People Whose List of Favorite Companies Is Not a Subset of Another List (Medium)
 *
 * Given the array favoriteCompanies where favoriteCompanies[i] is the list of favorites companies for the
 * ith person (indexed from 0).
 *
 * Return the indices of people whose list of favorite companies is not a subset of any other list of
 * favorites companies. You must return the indices in increasing order.
 *
 * Example 1:
 *
 * Input: favoriteCompanies =
 * [["leetcode","google","facebook"],["google","microsoft"],["google","facebook"],["google"],["amazon"]]
 * Output: [0,1,4]
 * Explanation:
 * Person with index=2 has favoriteCompanies[2]=["google","facebook"] which is a subset of
 * favoriteCompanies[0]=["leetcode","google","facebook"] corresponding to the person with index 0.
 * Person with index=3 has favoriteCompanies[3]=["google"] which is a subset of
 * favoriteCompanies[0]=["leetcode","google","facebook"] and favoriteCompanies[1]=["google","microsoft"].
 * Other lists of favorite companies are not a subset of another list, therefore, the answer is [0,1,4].
 *
 * Example 2:
 *
 * Input: favoriteCompanies = [["leetcode","google","facebook"],["leetcode","amazon"],["facebook","google"]]
 * Output: [0,1]
 * Explanation: In this case favoriteCompanies[2]=["facebook","google"] is a subset of
 * favoriteCompanies[0]=["leetcode","google","facebook"], therefore, the answer is [0,1].
 *
 * Example 3:
 *
 * Input: favoriteCompanies = [["leetcode"],["google"],["facebook"],["amazon"]]
 * Output: [0,1,2,3]
 *
 * Constraints:
 *
 * - 1 <= favoriteCompanies.length <= 100
 *
 * - 1 <= favoriteCompanies[i].length <= 500
 *
 * - 1 <= favoriteCompanies[i][j].length <= 20
 *
 * - All strings in favoriteCompanies[i] are distinct.
 *
 * - All lists of favorite companies are distinct, that is, If we sort alphabetically each list then
 * favoriteCompanies[i] != favoriteCompanies[j].
 *
 * - All strings consist of lowercase English letters only.
 */
public class Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2 {
    public List<Integer> peopleIndexes(List<List<String>> listlist) {
        HashMap<Long,Integer> map=new HashMap<>();
        long hash;

        int n=listlist.size();
        int mat[][]=new int[n][];

        for(int i=0;i<n;i++){
            mat[i]=new int[listlist.get(i).size()];
            for(int j=0;j<listlist.get(i).size();j++){
                hash=gethash(listlist.get(i).get(j));
                if(map.containsKey(hash)==false){
                    map.put(hash,map.size());
                }
                mat[i][j]=map.get(hash);
            }
            Arrays.sort(mat[i]);
            // System.out.println(Arrays.toString(mat[i]));
        }

        List<Integer> list=new ArrayList<>();
        boolean valid;
        for(int i=0;i<n;i++){
            valid=true;
            for(int j=0;j<n;j++){
                if(i!=j&&subset(mat,i,j)){
                    valid=false;
                    break;
                }
            }
            if(valid)
            list.add(i);
        }

        return list;
    }
    public boolean subset(int mat[][],int i1,int i2){
        int j1=0;
        for(int j2=0;j2<mat[i2].length;j2++){
            if(mat[i1][j1]==mat[i2][j2]){
                j1++;
            }
            if(j1==mat[i1].length)
            return true;
        }
        return false;
    }
    public long gethash(String s){
        long hash=0;
        long base=1;

        for(char ch:s.toCharArray()){
            hash=hash+base*(ch-'a');
            base=base*26l;
        }
        return hash;
    }
}
