import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0410_split_array_largest_sum/python'))

import pytest

from Solution0410_SplitArrayLargestSum_Approach1 import Solution0410_SplitArrayLargestSum_Approach1


def test_example1():
    assert Solution0410_SplitArrayLargestSum_Approach1().splitArray([7, 2, 5, 10, 8], 2) == 18


def test_example2():
    assert Solution0410_SplitArrayLargestSum_Approach1().splitArray([1, 2, 3, 4, 5], 2) == 9
