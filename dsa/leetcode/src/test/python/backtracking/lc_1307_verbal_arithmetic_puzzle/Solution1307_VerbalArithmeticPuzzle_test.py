import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1307_verbal_arithmetic_puzzle/python'))

import pytest

from Solution1307_VerbalArithmeticPuzzle import Solution1307_VerbalArithmeticPuzzle


def test_example1():
    assert Solution1307_VerbalArithmeticPuzzle().isSolvable(['SEND', 'MORE'], 'MONEY') == True


def test_example2():
    assert Solution1307_VerbalArithmeticPuzzle().isSolvable(['SIX', 'SEVEN', 'SEVEN'], 'TWENTY') == True


def test_example3():
    assert Solution1307_VerbalArithmeticPuzzle().isSolvable(['LEET', 'CODE'], 'POINT') == False
