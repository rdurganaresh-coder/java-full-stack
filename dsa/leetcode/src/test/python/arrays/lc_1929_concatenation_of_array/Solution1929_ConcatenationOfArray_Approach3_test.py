import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1929_concatenation_of_array/python'))

import pytest

from Solution1929_ConcatenationOfArray_Approach3 import Solution1929_ConcatenationOfArray_Approach3


def test_example1():
    assert Solution1929_ConcatenationOfArray_Approach3().getConcatenation([1, 2, 1]) == [1, 2, 1, 1, 2, 1]


def test_example2():
    assert Solution1929_ConcatenationOfArray_Approach3().getConcatenation([1, 3, 2, 1]) == [1, 3, 2, 1, 1, 3, 2, 1]
