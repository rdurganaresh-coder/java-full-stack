import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2376_count_special_integers/python'))

import pytest

from Solution2376_CountSpecialIntegers_Approach1 import Solution2376_CountSpecialIntegers_Approach1


def test_example1():
    assert Solution2376_CountSpecialIntegers_Approach1().countSpecialNumbers(20) == 19


def test_example2():
    assert Solution2376_CountSpecialIntegers_Approach1().countSpecialNumbers(5) == 5


def test_example3():
    assert Solution2376_CountSpecialIntegers_Approach1().countSpecialNumbers(135) == 110
