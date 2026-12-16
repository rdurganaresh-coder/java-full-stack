import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0813_largest_sum_of_averages/python'))

import pytest

from Solution0813_LargestSumOfAverages_Approach1 import Solution0813_LargestSumOfAverages_Approach1


def test_example1():
    assert Solution0813_LargestSumOfAverages_Approach1().largestSumOfAverages([9, 1, 2, 3, 9], 3) == pytest.approx(20.0, abs=1e-5)


def test_example2():
    assert Solution0813_LargestSumOfAverages_Approach1().largestSumOfAverages([1, 2, 3, 4, 5, 6, 7], 4) == pytest.approx(20.5, abs=1e-5)
