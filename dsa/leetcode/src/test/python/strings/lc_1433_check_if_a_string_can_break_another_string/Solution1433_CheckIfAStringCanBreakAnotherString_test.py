import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1433_check_if_a_string_can_break_another_string/python'))

import pytest

from Solution1433_CheckIfAStringCanBreakAnotherString import Solution1433_CheckIfAStringCanBreakAnotherString


def test_example1():
    assert Solution1433_CheckIfAStringCanBreakAnotherString().checkIfCanBreak('abc', 'xya') == True


def test_example2():
    assert Solution1433_CheckIfAStringCanBreakAnotherString().checkIfCanBreak('abe', 'acd') == False


def test_example3():
    assert Solution1433_CheckIfAStringCanBreakAnotherString().checkIfCanBreak('leetcodee', 'interview') == True
