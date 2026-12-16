import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/python'))

import pytest

from Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3 import Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3


def test_example1():
    assert Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3().largestNumber([4, 3, 2, 5, 6, 7, 2, 5, 5], 9) == '7772'


def test_example2():
    assert Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3().largestNumber([7, 6, 5, 5, 5, 6, 8, 7, 8], 12) == '85'


def test_example3():
    assert Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3().largestNumber([2, 4, 6, 2, 4, 6, 4, 4, 4], 5) == '0'
