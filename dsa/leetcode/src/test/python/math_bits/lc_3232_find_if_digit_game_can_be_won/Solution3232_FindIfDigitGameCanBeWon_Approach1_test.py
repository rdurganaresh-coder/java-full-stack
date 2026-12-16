import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3232_find_if_digit_game_can_be_won/python'))

import pytest

from Solution3232_FindIfDigitGameCanBeWon_Approach1 import Solution3232_FindIfDigitGameCanBeWon_Approach1


def test_example1():
    assert Solution3232_FindIfDigitGameCanBeWon_Approach1().canAliceWin([1, 2, 3, 4, 10]) == False


def test_example2():
    assert Solution3232_FindIfDigitGameCanBeWon_Approach1().canAliceWin([1, 2, 3, 4, 5, 14]) == True


def test_example3():
    assert Solution3232_FindIfDigitGameCanBeWon_Approach1().canAliceWin([5, 5, 5, 25]) == True
