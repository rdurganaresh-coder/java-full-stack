import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2283_check_if_number_has_equal_digit_count_and_digit_value/python'))

import pytest

from Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue import Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue


def test_example1():
    assert Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue().digitCount('1210') == True


def test_example2():
    assert Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue().digitCount('030') == False
