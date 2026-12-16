import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1460_make_two_arrays_equal_by_reversing_subarrays/python'))

import pytest

from Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1 import Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1


def test_example1():
    assert Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1().canBeEqual([1, 2, 3, 4], [2, 4, 1, 3]) == True


def test_example2():
    assert Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1().canBeEqual([7], [7]) == True


def test_example3():
    assert Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1().canBeEqual([3, 7, 9], [3, 7, 11]) == False
