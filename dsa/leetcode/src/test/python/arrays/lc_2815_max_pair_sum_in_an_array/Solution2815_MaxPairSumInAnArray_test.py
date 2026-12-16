import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2815_max_pair_sum_in_an_array/python'))

import pytest

from Solution2815_MaxPairSumInAnArray import Solution2815_MaxPairSumInAnArray


def test_example1():
    assert Solution2815_MaxPairSumInAnArray().maxSum([112, 131, 411]) == -1


def test_example2():
    assert Solution2815_MaxPairSumInAnArray().maxSum([2536, 1613, 3366, 162]) == 5902


def test_example3():
    assert Solution2815_MaxPairSumInAnArray().maxSum([51, 71, 17, 24, 42]) == 88
