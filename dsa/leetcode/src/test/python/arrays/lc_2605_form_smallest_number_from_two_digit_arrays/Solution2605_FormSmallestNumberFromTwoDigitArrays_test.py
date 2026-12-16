import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2605_form_smallest_number_from_two_digit_arrays/python'))

import pytest

from Solution2605_FormSmallestNumberFromTwoDigitArrays import Solution2605_FormSmallestNumberFromTwoDigitArrays


def test_example1():
    assert Solution2605_FormSmallestNumberFromTwoDigitArrays().minNumber([4, 1, 3], [5, 7]) == 15


def test_example2():
    assert Solution2605_FormSmallestNumberFromTwoDigitArrays().minNumber([3, 5, 2, 6], [3, 1, 7]) == 3
