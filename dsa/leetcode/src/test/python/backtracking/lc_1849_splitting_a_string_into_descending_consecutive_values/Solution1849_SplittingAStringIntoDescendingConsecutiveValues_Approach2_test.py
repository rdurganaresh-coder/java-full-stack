import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1849_splitting_a_string_into_descending_consecutive_values/python'))

import pytest

from Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2 import Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2


def test_example1():
    assert Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2().splitString('1234') == False


def test_example2():
    assert Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2().splitString('050043') == True


def test_example3():
    assert Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2().splitString('9080701') == False
