import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0802_find_eventual_safe_states/python'))

import pytest

from Solution0802_FindEventualSafeStates_Approach1 import Solution0802_FindEventualSafeStates_Approach1


def test_example1():
    assert Solution0802_FindEventualSafeStates_Approach1().eventualSafeNodes([[1, 2], [2, 3], [5], [0], [5], [], []]) == [2, 4, 5, 6]


def test_example2():
    assert Solution0802_FindEventualSafeStates_Approach1().eventualSafeNodes([[1, 2, 3, 4], [1, 2], [3, 4], [0, 4], []]) == [4]
