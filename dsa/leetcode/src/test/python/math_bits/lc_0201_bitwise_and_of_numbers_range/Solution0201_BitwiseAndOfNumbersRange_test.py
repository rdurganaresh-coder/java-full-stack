import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0201_bitwise_and_of_numbers_range/python'))

import pytest

from Solution0201_BitwiseAndOfNumbersRange import Solution0201_BitwiseAndOfNumbersRange


def test_example1():
    assert Solution0201_BitwiseAndOfNumbersRange().rangeBitwiseAnd(5, 7) == 4


def test_example2():
    assert Solution0201_BitwiseAndOfNumbersRange().rangeBitwiseAnd(0, 0) == 0


def test_example3():
    assert Solution0201_BitwiseAndOfNumbersRange().rangeBitwiseAnd(1, 2147483647) == 0
