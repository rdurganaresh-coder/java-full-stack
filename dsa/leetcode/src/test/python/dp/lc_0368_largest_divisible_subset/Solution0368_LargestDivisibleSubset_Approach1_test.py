import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0368_largest_divisible_subset/python'))

import pytest

from Solution0368_LargestDivisibleSubset_Approach1 import Solution0368_LargestDivisibleSubset_Approach1


def test_example1():
    assert Solution0368_LargestDivisibleSubset_Approach1().largestDivisibleSubset([1, 2, 3]) == [1, 2]


def test_example2():
    assert Solution0368_LargestDivisibleSubset_Approach1().largestDivisibleSubset([1, 2, 4, 8]) == [1, 2, 4, 8]
