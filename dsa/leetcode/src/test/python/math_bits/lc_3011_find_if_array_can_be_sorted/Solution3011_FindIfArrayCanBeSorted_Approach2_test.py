import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3011_find_if_array_can_be_sorted/python'))

import pytest

from Solution3011_FindIfArrayCanBeSorted_Approach2 import Solution3011_FindIfArrayCanBeSorted_Approach2


def test_example1():
    assert Solution3011_FindIfArrayCanBeSorted_Approach2().canSortArray([8, 4, 2, 30, 15]) == True


def test_example2():
    assert Solution3011_FindIfArrayCanBeSorted_Approach2().canSortArray([1, 2, 3, 4, 5]) == True


def test_example3():
    assert Solution3011_FindIfArrayCanBeSorted_Approach2().canSortArray([3, 16, 8, 4, 2]) == False
