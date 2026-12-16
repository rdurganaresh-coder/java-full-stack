import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2423_remove_letter_to_equalize_frequency/python'))

import pytest

from Solution2423_RemoveLetterToEqualizeFrequency_Approach2 import Solution2423_RemoveLetterToEqualizeFrequency_Approach2


def test_example1():
    assert Solution2423_RemoveLetterToEqualizeFrequency_Approach2().equalFrequency('abcc') == True


def test_example2():
    assert Solution2423_RemoveLetterToEqualizeFrequency_Approach2().equalFrequency('aazz') == False
