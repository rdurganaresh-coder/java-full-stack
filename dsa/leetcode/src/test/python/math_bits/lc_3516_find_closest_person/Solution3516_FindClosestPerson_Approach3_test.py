import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3516_find_closest_person/python'))

import pytest

from Solution3516_FindClosestPerson_Approach3 import Solution3516_FindClosestPerson_Approach3


def test_example1():
    assert Solution3516_FindClosestPerson_Approach3().findClosest(2, 7, 4) == 1


def test_example2():
    assert Solution3516_FindClosestPerson_Approach3().findClosest(2, 5, 6) == 2


def test_example3():
    assert Solution3516_FindClosestPerson_Approach3().findClosest(1, 5, 3) == 0
