import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/python'))

import pytest

from Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3 import Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3


def test_example1():
    assert Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3().numWays(3, 2) == 4


def test_example2():
    assert Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3().numWays(2, 4) == 2


def test_example3():
    assert Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3().numWays(4, 2) == 8
