import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0827_making_a_large_island/python'))

import pytest

from Solution0827_MakingALargeIsland_Approach1 import Solution0827_MakingALargeIsland_Approach1


def test_example1():
    assert Solution0827_MakingALargeIsland_Approach1().largestIsland([[1, 0], [0, 1]]) == 3


def test_example2():
    assert Solution0827_MakingALargeIsland_Approach1().largestIsland([[1, 1], [1, 0]]) == 4


def test_example3():
    assert Solution0827_MakingALargeIsland_Approach1().largestIsland([[1, 1], [1, 1]]) == 4
