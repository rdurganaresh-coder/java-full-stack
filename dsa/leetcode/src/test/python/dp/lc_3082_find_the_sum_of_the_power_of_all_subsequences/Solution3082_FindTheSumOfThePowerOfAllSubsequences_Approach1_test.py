import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3082_find_the_sum_of_the_power_of_all_subsequences/python'))

import pytest

from Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1 import Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1


def test_example1():
    assert Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1().sumOfPower([1, 2, 3], 3) == 6


def test_example2():
    assert Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1().sumOfPower([2, 3, 3], 5) == 4


def test_example3():
    assert Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1().sumOfPower([1, 2, 3], 7) == 0
