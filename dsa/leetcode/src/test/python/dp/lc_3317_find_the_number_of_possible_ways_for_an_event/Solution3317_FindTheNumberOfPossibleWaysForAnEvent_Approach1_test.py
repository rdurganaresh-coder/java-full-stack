import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3317_find_the_number_of_possible_ways_for_an_event/python'))

import pytest

from Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1 import Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1


def test_example1():
    assert Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1().numberOfWays(1, 2, 3) == 6


def test_example2():
    assert Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1().numberOfWays(5, 2, 1) == 32


def test_example3():
    assert Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1().numberOfWays(3, 3, 4) == 684
