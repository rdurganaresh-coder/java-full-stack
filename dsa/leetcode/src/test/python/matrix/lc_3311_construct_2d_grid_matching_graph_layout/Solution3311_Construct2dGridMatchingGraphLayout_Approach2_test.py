import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3311_construct_2d_grid_matching_graph_layout/python'))

import pytest

from Solution3311_Construct2dGridMatchingGraphLayout_Approach2 import Solution3311_Construct2dGridMatchingGraphLayout_Approach2


def test_example1():
    assert Solution3311_Construct2dGridMatchingGraphLayout_Approach2().constructGridLayout(4, [[0, 1], [0, 2], [1, 3], [2, 3]]) == [[3, 1], [2, 0]]


def test_example2():
    assert Solution3311_Construct2dGridMatchingGraphLayout_Approach2().constructGridLayout(5, [[0, 1], [1, 3], [2, 3], [2, 4]]) == [[4, 2, 3, 1, 0]]


def test_example3():
    assert Solution3311_Construct2dGridMatchingGraphLayout_Approach2().constructGridLayout(9, [[0, 1], [0, 4], [0, 5], [1, 7], [2, 3], [2, 4], [2, 5], [3, 6], [4, 6], [4, 7], [6, 8], [7, 8]]) == [[8, 6, 3], [7, 4, 2], [1, 0, 5]]
