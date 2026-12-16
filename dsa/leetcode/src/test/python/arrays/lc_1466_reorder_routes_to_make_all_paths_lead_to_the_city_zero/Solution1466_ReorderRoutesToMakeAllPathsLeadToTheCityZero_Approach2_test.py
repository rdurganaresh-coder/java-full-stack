import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero/python'))

import pytest

from Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2 import Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2


def test_example1():
    assert Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2().minReorder(6, [[0, 1], [1, 3], [2, 3], [4, 0], [4, 5]]) == 3


def test_example2():
    assert Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2().minReorder(5, [[1, 0], [1, 2], [3, 2], [3, 4]]) == 2


def test_example3():
    assert Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach2().minReorder(3, [[1, 0], [2, 0]]) == 0
