import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0848_shifting_letters/python'))

import pytest

from Solution0848_ShiftingLetters_Approach2 import Solution0848_ShiftingLetters_Approach2


def test_example1():
    assert Solution0848_ShiftingLetters_Approach2().shiftingLetters('abc', [3, 5, 9]) == 'rpl'


def test_example2():
    assert Solution0848_ShiftingLetters_Approach2().shiftingLetters('aaa', [1, 2, 3]) == 'gfd'
