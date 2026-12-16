import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2259_remove_digit_from_number_to_maximize_result/python'))

import pytest

from Solution2259_RemoveDigitFromNumberToMaximizeResult import Solution2259_RemoveDigitFromNumberToMaximizeResult


def test_example1():
    assert Solution2259_RemoveDigitFromNumberToMaximizeResult().removeDigit('123', '3') == '12'


def test_example2():
    assert Solution2259_RemoveDigitFromNumberToMaximizeResult().removeDigit('1231', '1') == '231'


def test_example3():
    assert Solution2259_RemoveDigitFromNumberToMaximizeResult().removeDigit('551', '5') == '51'
