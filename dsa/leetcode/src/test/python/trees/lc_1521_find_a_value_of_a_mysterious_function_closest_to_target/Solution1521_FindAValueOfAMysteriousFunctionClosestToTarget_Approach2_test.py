import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/python'))

import pytest

from Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2 import Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2


def test_example1():
    assert Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2().closestToTarget([9, 12, 3, 7, 15], 5) == 2


def test_example2():
    assert Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2().closestToTarget([1000000, 1000000, 1000000], 1) == 999999


def test_example3():
    assert Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2().closestToTarget([1, 2, 4, 8, 16], 0) == 0
