import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0087_scramble_string/python'))

import pytest

from Solution0087_ScrambleString_Approach2 import Solution0087_ScrambleString_Approach2


def test_example1():
    assert Solution0087_ScrambleString_Approach2().isScramble('great', 'rgeat') == True


def test_example2():
    assert Solution0087_ScrambleString_Approach2().isScramble('abcde', 'caebd') == False


def test_example3():
    assert Solution0087_ScrambleString_Approach2().isScramble('a', 'a') == True
