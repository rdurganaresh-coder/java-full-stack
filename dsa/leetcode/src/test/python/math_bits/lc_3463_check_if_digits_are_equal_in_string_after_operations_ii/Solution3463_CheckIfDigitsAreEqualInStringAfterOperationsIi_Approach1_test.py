import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3463_check_if_digits_are_equal_in_string_after_operations_ii/python'))

import pytest

from Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1 import Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1


def test_example1():
    assert Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1().hasSameDigits('3902') == True


def test_example2():
    assert Solution3463_CheckIfDigitsAreEqualInStringAfterOperationsIi_Approach1().hasSameDigits('34789') == False
