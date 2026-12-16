import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2275_largest_combination_with_bitwise_and_greater_than_zero/python'))

import pytest

from Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2 import Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2


def test_example1():
    assert Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2().largestCombination([16, 17, 71, 62, 12, 24, 14]) == 4


def test_example2():
    assert Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2().largestCombination([8, 8]) == 2
