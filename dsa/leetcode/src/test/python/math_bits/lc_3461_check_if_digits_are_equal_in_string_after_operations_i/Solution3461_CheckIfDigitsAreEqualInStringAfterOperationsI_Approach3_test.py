import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/python'))

import pytest

from Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3 import Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3


def test_example1():
    assert Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3().hasSameDigits('3902') == True


def test_example2():
    assert Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3().hasSameDigits('34789') == False
