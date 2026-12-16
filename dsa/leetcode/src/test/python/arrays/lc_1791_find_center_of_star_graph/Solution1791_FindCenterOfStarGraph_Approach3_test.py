import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1791_find_center_of_star_graph/python'))

import pytest

from Solution1791_FindCenterOfStarGraph_Approach3 import Solution1791_FindCenterOfStarGraph_Approach3


def test_example1():
    assert Solution1791_FindCenterOfStarGraph_Approach3().findCenter([[1, 2], [2, 3], [4, 2]]) == 2


def test_example2():
    assert Solution1791_FindCenterOfStarGraph_Approach3().findCenter([[1, 2], [5, 1], [1, 3], [1, 4]]) == 1
