import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3286_find_a_safe_walk_through_a_grid/python'))

import pytest

from Solution3286_FindASafeWalkThroughAGrid_Approach1 import Solution3286_FindASafeWalkThroughAGrid_Approach1


def test_example1():
    assert Solution3286_FindASafeWalkThroughAGrid_Approach1().findSafeWalk([[0, 1, 0, 0, 0], [0, 1, 0, 1, 0], [0, 0, 0, 1, 0]], 1) == True


def test_example2():
    assert Solution3286_FindASafeWalkThroughAGrid_Approach1().findSafeWalk([[0, 1, 1, 0, 0, 0], [1, 0, 1, 0, 0, 0], [0, 1, 1, 1, 0, 1], [0, 0, 1, 0, 1, 0]], 3) == False


def test_example3():
    assert Solution3286_FindASafeWalkThroughAGrid_Approach1().findSafeWalk([[1, 1, 1], [1, 0, 1], [1, 1, 1]], 5) == True
