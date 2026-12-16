import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/python'))

import pytest

from Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2 import Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2


def test_example1():
    assert Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2().concatenatedBinary(1) == 1


def test_example2():
    assert Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2().concatenatedBinary(3) == 27


def test_example3():
    assert Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2().concatenatedBinary(12) == 505379714
