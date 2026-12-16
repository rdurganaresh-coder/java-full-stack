import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3534_path_existence_queries_in_a_graph_ii/python'))

import pytest

from Solution3534_PathExistenceQueriesInAGraphIi_Approach2 import Solution3534_PathExistenceQueriesInAGraphIi_Approach2


def test_example1():
    assert Solution3534_PathExistenceQueriesInAGraphIi_Approach2().pathExistenceQueries(5, [1, 8, 3, 4, 2], 3, [[0, 3], [2, 4]]) == [1, 1]


def test_example2():
    assert Solution3534_PathExistenceQueriesInAGraphIi_Approach2().pathExistenceQueries(5, [5, 3, 1, 9, 10], 2, [[0, 1], [0, 2], [2, 3], [4, 3]]) == [1, 2, -1, 1]


def test_example3():
    assert Solution3534_PathExistenceQueriesInAGraphIi_Approach2().pathExistenceQueries(3, [3, 6, 1], 1, [[0, 0], [0, 1], [1, 2]]) == [0, -1, -1]
