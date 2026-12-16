import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1782_count_pairs_of_nodes/python'))

import pytest

from Solution1782_CountPairsOfNodes_Approach2 import Solution1782_CountPairsOfNodes_Approach2


def test_example1():
    assert Solution1782_CountPairsOfNodes_Approach2().countPairs(4, [[1, 2], [2, 4], [1, 3], [2, 3], [2, 1]], [2, 3]) == [6, 5]


def test_example2():
    assert Solution1782_CountPairsOfNodes_Approach2().countPairs(5, [[1, 5], [1, 5], [3, 4], [2, 5], [1, 3], [5, 1], [2, 3], [2, 5]], [1, 2, 3, 4, 5]) == [10, 10, 9, 8, 6]
