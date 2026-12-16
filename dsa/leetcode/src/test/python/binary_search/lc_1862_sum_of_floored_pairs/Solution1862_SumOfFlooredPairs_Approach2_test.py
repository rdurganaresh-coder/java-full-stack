import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1862_sum_of_floored_pairs/python'))

import pytest

from Solution1862_SumOfFlooredPairs_Approach2 import Solution1862_SumOfFlooredPairs_Approach2


def test_example1():
    assert Solution1862_SumOfFlooredPairs_Approach2().sumOfFlooredPairs([2, 5, 9]) == 10


def test_example2():
    assert Solution1862_SumOfFlooredPairs_Approach2().sumOfFlooredPairs([7, 7, 7, 7, 7, 7, 7]) == 49
