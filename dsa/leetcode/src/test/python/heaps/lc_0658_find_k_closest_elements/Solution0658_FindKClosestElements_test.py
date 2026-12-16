import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0658_find_k_closest_elements/python'))

import pytest

from Solution0658_FindKClosestElements import Solution0658_FindKClosestElements


def test_example1():
    assert Solution0658_FindKClosestElements().findClosestElements([1, 2, 3, 4, 5], 4, 3) == [1, 2, 3, 4]


def test_example2():
    assert Solution0658_FindKClosestElements().findClosestElements([1, 1, 2, 3, 4, 5], 4, -1) == [1, 1, 2, 3]
