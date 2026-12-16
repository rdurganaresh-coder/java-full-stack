import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/python'))

import pytest

from Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1 import Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1


def test_example1():
    assert Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1().maxDistance('NWSE', 1) == 3


def test_example2():
    assert Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1().maxDistance('NSWWEW', 3) == 6
