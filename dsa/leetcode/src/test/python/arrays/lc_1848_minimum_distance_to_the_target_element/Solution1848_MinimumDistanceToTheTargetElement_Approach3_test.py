import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1848_minimum_distance_to_the_target_element/python'))

import pytest

from Solution1848_MinimumDistanceToTheTargetElement_Approach3 import Solution1848_MinimumDistanceToTheTargetElement_Approach3


def test_example1():
    assert Solution1848_MinimumDistanceToTheTargetElement_Approach3().getMinDistance([1, 2, 3, 4, 5], 5, 3) == 1


def test_example2():
    assert Solution1848_MinimumDistanceToTheTargetElement_Approach3().getMinDistance([1], 1, 0) == 0


def test_example3():
    assert Solution1848_MinimumDistanceToTheTargetElement_Approach3().getMinDistance([1, 1, 1, 1, 1, 1, 1, 1, 1, 1], 1, 0) == 0
