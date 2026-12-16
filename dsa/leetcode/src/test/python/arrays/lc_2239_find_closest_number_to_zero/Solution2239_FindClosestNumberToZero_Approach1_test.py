import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2239_find_closest_number_to_zero/python'))

import pytest

from Solution2239_FindClosestNumberToZero_Approach1 import Solution2239_FindClosestNumberToZero_Approach1


def test_example1():
    assert Solution2239_FindClosestNumberToZero_Approach1().findClosestNumber([-4, -2, 1, 4, 8]) == 1


def test_example2():
    assert Solution2239_FindClosestNumberToZero_Approach1().findClosestNumber([2, -1, 1]) == 1
