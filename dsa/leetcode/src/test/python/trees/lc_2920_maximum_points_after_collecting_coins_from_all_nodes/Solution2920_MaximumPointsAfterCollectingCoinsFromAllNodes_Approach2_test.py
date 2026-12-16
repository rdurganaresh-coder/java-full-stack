import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2920_maximum_points_after_collecting_coins_from_all_nodes/python'))

import pytest

from Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2 import Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2


def test_example1():
    assert Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2().maximumPoints([[0, 1], [1, 2], [2, 3]], [10, 10, 3, 3], 5) == 11


def test_example2():
    assert Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2().maximumPoints([[0, 1], [0, 2]], [8, 4, 4], 0) == 16
