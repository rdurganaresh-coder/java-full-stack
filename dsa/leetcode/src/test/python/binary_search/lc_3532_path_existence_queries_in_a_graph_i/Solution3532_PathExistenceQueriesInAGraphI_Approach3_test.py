import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3532_path_existence_queries_in_a_graph_i/python'))

import pytest

from Solution3532_PathExistenceQueriesInAGraphI_Approach3 import Solution3532_PathExistenceQueriesInAGraphI_Approach3


def test_example1():
    assert Solution3532_PathExistenceQueriesInAGraphI_Approach3().pathExistenceQueries(2, [1, 3], 1, [[0, 0], [0, 1]]) == [True, False]


def test_example2():
    assert Solution3532_PathExistenceQueriesInAGraphI_Approach3().pathExistenceQueries(4, [2, 5, 6, 8], 2, [[0, 1], [0, 2], [1, 3], [2, 3]]) == [False, False, True, True]
