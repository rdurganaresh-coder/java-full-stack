import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0375_guess_number_higher_or_lower_ii/python'))

import pytest

from Solution0375_GuessNumberHigherOrLowerIi import Solution0375_GuessNumberHigherOrLowerIi


def test_example1():
    assert Solution0375_GuessNumberHigherOrLowerIi().getMoneyAmount(10) == 16


def test_example2():
    assert Solution0375_GuessNumberHigherOrLowerIi().getMoneyAmount(1) == 0


def test_example3():
    assert Solution0375_GuessNumberHigherOrLowerIi().getMoneyAmount(2) == 1
