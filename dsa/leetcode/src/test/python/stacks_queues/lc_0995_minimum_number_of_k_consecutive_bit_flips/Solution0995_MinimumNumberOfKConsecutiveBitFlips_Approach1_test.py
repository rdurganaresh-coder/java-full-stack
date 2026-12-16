import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0995_minimum_number_of_k_consecutive_bit_flips/python'))

import pytest

from Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1 import Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1


def test_example1():
    assert Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1().minKBitFlips([0, 1, 0], 1) == 2


def test_example2():
    assert Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1().minKBitFlips([1, 1, 0], 2) == -1


def test_example3():
    assert Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach1().minKBitFlips([0, 0, 0, 1, 0, 1, 1, 0], 3) == 3
