import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/python'))

import pytest

from Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2 import Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2


def test_example1():
    assert Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2().minIncrease(3, [[0, 1], [0, 2]], [2, 1, 3]) == 1


def test_example2():
    assert Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2().minIncrease(3, [[0, 1], [1, 2]], [5, 1, 4]) == 0


def test_example3():
    assert Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2().minIncrease(5, [[0, 4], [0, 1], [1, 2], [1, 3]], [3, 4, 1, 1, 7]) == 1
