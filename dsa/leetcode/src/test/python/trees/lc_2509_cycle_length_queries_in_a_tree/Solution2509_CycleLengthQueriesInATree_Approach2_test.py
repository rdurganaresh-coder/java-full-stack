import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2509_cycle_length_queries_in_a_tree/python'))

import pytest

from Solution2509_CycleLengthQueriesInATree_Approach2 import Solution2509_CycleLengthQueriesInATree_Approach2


def test_example1():
    assert Solution2509_CycleLengthQueriesInATree_Approach2().cycleLengthQueries(3, [[5, 3], [4, 7], [2, 3]]) == [4, 5, 3]


def test_example2():
    assert Solution2509_CycleLengthQueriesInATree_Approach2().cycleLengthQueries(2, [[1, 2]]) == [2]
