import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2553_separate_the_digits_in_an_array/python'))

import pytest

from Solution2553_SeparateTheDigitsInAnArray_Approach1 import Solution2553_SeparateTheDigitsInAnArray_Approach1


def test_example1():
    assert Solution2553_SeparateTheDigitsInAnArray_Approach1().separateDigits([13, 25, 83, 77]) == [1, 3, 2, 5, 8, 3, 7, 7]


def test_example2():
    assert Solution2553_SeparateTheDigitsInAnArray_Approach1().separateDigits([7, 1, 3, 9]) == [7, 1, 3, 9]
