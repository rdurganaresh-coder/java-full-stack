import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3158_find_the_xor_of_numbers_which_appear_twice/python'))

import pytest

from Solution3158_FindTheXorOfNumbersWhichAppearTwice import Solution3158_FindTheXorOfNumbersWhichAppearTwice


def test_example1():
    assert Solution3158_FindTheXorOfNumbersWhichAppearTwice().duplicateNumbersXOR([1, 2, 1, 3]) == 1


def test_example2():
    assert Solution3158_FindTheXorOfNumbersWhichAppearTwice().duplicateNumbersXOR([1, 2, 3]) == 0


def test_example3():
    assert Solution3158_FindTheXorOfNumbersWhichAppearTwice().duplicateNumbersXOR([1, 2, 2, 1]) == 3
