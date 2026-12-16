import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3377_digit_operations_to_make_two_integers_equal/python'))

import pytest

from Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1 import Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1


def test_example1():
    assert Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1().minOperations(10, 12) == 85


def test_example2():
    assert Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1().minOperations(4, 8) == -1


def test_example3():
    assert Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1().minOperations(6, 2) == -1
