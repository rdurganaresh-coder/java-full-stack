import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2381_shifting_letters_ii/python'))

import pytest

from Solution2381_ShiftingLettersIi_Approach1 import Solution2381_ShiftingLettersIi_Approach1


def test_example1():
    assert Solution2381_ShiftingLettersIi_Approach1().shiftingLetters('abc', [[0, 1, 0], [1, 2, 1], [0, 2, 1]]) == 'ace'


def test_example2():
    assert Solution2381_ShiftingLettersIi_Approach1().shiftingLetters('dztz', [[0, 0, 0], [1, 1, 1]]) == 'catz'
