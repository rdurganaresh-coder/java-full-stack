import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3027_find_the_number_of_ways_to_place_people_ii/python'))

import pytest

from Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2 import Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2


def test_example1():
    assert Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2().numberOfPairs([[1, 1], [2, 2], [3, 3]]) == 0


def test_example2():
    assert Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2().numberOfPairs([[6, 2], [4, 4], [2, 6]]) == 2


def test_example3():
    assert Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2().numberOfPairs([[3, 1], [1, 3], [1, 1]]) == 2
