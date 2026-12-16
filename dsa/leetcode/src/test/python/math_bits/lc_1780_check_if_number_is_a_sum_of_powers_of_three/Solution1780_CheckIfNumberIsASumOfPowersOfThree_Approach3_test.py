import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/python'))

import pytest

from Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3 import Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3


def test_example1():
    assert Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3().checkPowersOfThree(12) == True


def test_example2():
    assert Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3().checkPowersOfThree(91) == True


def test_example3():
    assert Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3().checkPowersOfThree(21) == False
