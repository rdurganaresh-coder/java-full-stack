import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1291_sequential_digits/python'))

import pytest

from Solution1291_SequentialDigits_Approach2 import Solution1291_SequentialDigits_Approach2


def test_example1():
    assert Solution1291_SequentialDigits_Approach2().sequentialDigits(100, 300) == [123, 234]


def test_example2():
    assert Solution1291_SequentialDigits_Approach2().sequentialDigits(1000, 13000) == [1234, 2345, 3456, 4567, 5678, 6789, 12345]
