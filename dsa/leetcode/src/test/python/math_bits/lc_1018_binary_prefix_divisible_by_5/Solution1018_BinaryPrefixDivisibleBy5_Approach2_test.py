import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1018_binary_prefix_divisible_by_5/python'))

import pytest

from Solution1018_BinaryPrefixDivisibleBy5_Approach2 import Solution1018_BinaryPrefixDivisibleBy5_Approach2


def test_example1():
    assert Solution1018_BinaryPrefixDivisibleBy5_Approach2().prefixesDivBy5([0, 1, 1]) == [True, False, False]


def test_example2():
    assert Solution1018_BinaryPrefixDivisibleBy5_Approach2().prefixesDivBy5([1, 1, 1]) == [False, False, False]
