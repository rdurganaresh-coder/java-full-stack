<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1452 — People Whose List of Favorite Companies Is Not a Subset of Another List

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1452** | 🟡 Medium | Array, Hash Table, String | [`Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1.java`](./Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1.java) · [`Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2.java`](./Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2.java) | [Open Problem](https://leetcode.com/problems/people-whose-list-of-favorite-companies-is-not-a-subset-of-another-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `favoriteCompanies` where `favoriteCompanies[i]` is the list of favorites companies for the `ith` person (**indexed from 0**).

_Return the indices of people whose list of favorite companies is not a**subset** of any other list of favorites companies_. You must return the indices in increasing order.

**Example 1:**
    
    
    **Input:** favoriteCompanies = [["leetcode","google","facebook"],["google","microsoft"],["google","facebook"],["google"],["amazon"]]
    **Output:** [0,1,4] 
    **Explanation:** 
    Person with index=2 has favoriteCompanies[2]=["google","facebook"] which is a subset of favoriteCompanies[0]=["leetcode","google","facebook"] corresponding to the person with index 0. 
    Person with index=3 has favoriteCompanies[3]=["google"] which is a subset of favoriteCompanies[0]=["leetcode","google","facebook"] and favoriteCompanies[1]=["google","microsoft"]. 
    Other lists of favorite companies are not a subset of another list, therefore, the answer is [0,1,4].
    

**Example 2:**
    
    
    **Input:** favoriteCompanies = [["leetcode","google","facebook"],["leetcode","amazon"],["facebook","google"]]
    **Output:** [0,1] 
    **Explanation:** In this case favoriteCompanies[2]=["facebook","google"] is a subset of favoriteCompanies[0]=["leetcode","google","facebook"], therefore, the answer is [0,1].
    

**Example 3:**
    
    
    **Input:** favoriteCompanies = [["leetcode"],["google"],["facebook"],["amazon"]]
    **Output:** [0,1,2,3]
    

**Constraints:**

  * `1 <= favoriteCompanies.length <= 100`
  * `1 <= favoriteCompanies[i].length <= 500`
  * `1 <= favoriteCompanies[i][j].length <= 20`
  * All strings in `favoriteCompanies[i]` are **distinct**.
  * All lists of favorite companies are **distinct** , that is, If we sort alphabetically each list then `favoriteCompanies[i] != favoriteCompanies[j].`
  * All strings consist of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: People Whose List of Favorite Companies is Not a Subset of Another List | Brute force | Hashing — [`Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1.java`](./Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/people-whose-list-of-favorite-companies-is-not-a-subset-of-another-list/solutions/8592939/)_

```java
import java.util.*;

public class Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1 {
    public List<Integer> peopleIndexes(List<List<String>> favoriteCompanies) {
        int m = favoriteCompanies.size();
        Map<String, Long> map = new HashMap<>();
        Map<Integer, Set<Long>> pam = new HashMap<>();

        for (int i = 0; i < m; i++) {
            List<String> temp = favoriteCompanies.get(i);

            for (String str : temp) {
                if (map.get(str) == null) map.put(str, hashFunc(str));

                Long h = map.get(str);

                if (pam.get(i) == null) pam.put(i, new HashSet<>());

                pam.get(i).add(h);
            }
        } 

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            boolean subset = false;
            for (int j = 0; j < m; j++) {
                if (i == j) continue;

                Set<Long> set = pam.get(j);
                List<String> temp = favoriteCompanies.get(i);

                boolean lcSubset = true;

                for (String str : temp) {
                    if (!set.contains(map.get(str))) {
                        lcSubset = false; break;
                    }
                } 

                if (lcSubset) subset = true;
            } 

            if (!subset) list.add(i);
        } 

        return list;
    } 

    public long hashFunc(String str) {
        long res = 0;

        for (int i = 0; i < str.length(); i++) {
            res = (res * 31) + (str.charAt(i) - 'a');
        } 

        return res;
    }
}
```

### 💡 Approach 2: RabinKarp Hashing — [`Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2.java`](./Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Instead of using hashSet<String> that takes linear time in searching when key is of string, represent string into an integral value using robinkarp method that generate integal representation of string.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N*N*M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N*M)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/people-whose-list-of-favorite-companies-is-not-a-subset-of-another-list/solutions/7432895/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1452_people_whose_list_of_favorite_companies_is_not_a_subset_of_ano/java/Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach1Test.java)
- [`Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1452_people_whose_list_of_favorite_companies_is_not_a_subset_of_ano/java/Solution1452_PeopleWhoseListOfFavoriteCompaniesIsNotASubsetOfAnotherList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
