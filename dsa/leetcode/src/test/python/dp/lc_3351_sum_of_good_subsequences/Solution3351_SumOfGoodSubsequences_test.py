import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3351_sum_of_good_subsequences/python'))

import pytest

from Solution3351_SumOfGoodSubsequences import Solution3351_SumOfGoodSubsequences


def test_example1():
    assert Solution3351_SumOfGoodSubsequences().sumOfGoodSubsequences([1, 2, 1]) == 14


def test_example2():
    assert Solution3351_SumOfGoodSubsequences().sumOfGoodSubsequences([3, 4, 5]) == 40
