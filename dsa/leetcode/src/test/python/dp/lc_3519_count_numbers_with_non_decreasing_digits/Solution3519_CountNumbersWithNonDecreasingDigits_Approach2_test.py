import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3519_count_numbers_with_non_decreasing_digits/python'))

import pytest

from Solution3519_CountNumbersWithNonDecreasingDigits_Approach2 import Solution3519_CountNumbersWithNonDecreasingDigits_Approach2


def test_example1():
    assert Solution3519_CountNumbersWithNonDecreasingDigits_Approach2().countNumbers('23', '28', 8) == 3


def test_example2():
    assert Solution3519_CountNumbersWithNonDecreasingDigits_Approach2().countNumbers('2', '7', 2) == 2
