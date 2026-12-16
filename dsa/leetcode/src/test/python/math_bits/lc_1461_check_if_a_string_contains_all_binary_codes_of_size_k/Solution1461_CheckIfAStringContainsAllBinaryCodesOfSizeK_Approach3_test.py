import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1461_check_if_a_string_contains_all_binary_codes_of_size_k/python'))

import pytest

from Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3 import Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3


def test_example1():
    assert Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3().hasAllCodes('00110110', 2) == True


def test_example2():
    assert Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3().hasAllCodes('0110', 1) == True


def test_example3():
    assert Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3().hasAllCodes('0110', 2) == False
