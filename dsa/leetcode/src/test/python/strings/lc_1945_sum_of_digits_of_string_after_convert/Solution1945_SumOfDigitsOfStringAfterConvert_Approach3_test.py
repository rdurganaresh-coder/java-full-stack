import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1945_sum_of_digits_of_string_after_convert/python'))

import pytest

from Solution1945_SumOfDigitsOfStringAfterConvert_Approach3 import Solution1945_SumOfDigitsOfStringAfterConvert_Approach3


def test_example1():
    assert Solution1945_SumOfDigitsOfStringAfterConvert_Approach3().getLucky('iiii', 1) == 36


def test_example2():
    assert Solution1945_SumOfDigitsOfStringAfterConvert_Approach3().getLucky('leetcode', 2) == 6


def test_example3():
    assert Solution1945_SumOfDigitsOfStringAfterConvert_Approach3().getLucky('zbax', 2) == 8
