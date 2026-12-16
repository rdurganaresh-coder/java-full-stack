import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1415_the_k_th_lexicographical_string_of_all_happy_strings_of_length/python'))

import pytest

from Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3 import Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3


def test_example1():
    assert Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3().getHappyString(1, 3) == 'c'


def test_example2():
    assert Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3().getHappyString(1, 4) == ''


def test_example3():
    assert Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3().getHappyString(3, 9) == 'cab'
