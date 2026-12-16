import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2042_check_if_numbers_are_ascending_in_a_sentence/python'))

import pytest

from Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2 import Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2


def test_example1():
    assert Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2().areNumbersAscending('1 box has 3 blue 4 red 6 green and 12 yellow marbles') == True


def test_example2():
    assert Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2().areNumbersAscending('hello world 5 x 5') == False


def test_example3():
    assert Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2().areNumbersAscending('sunset is at 7 51 pm overnight lows will be in the low 50 and 60 s') == False
