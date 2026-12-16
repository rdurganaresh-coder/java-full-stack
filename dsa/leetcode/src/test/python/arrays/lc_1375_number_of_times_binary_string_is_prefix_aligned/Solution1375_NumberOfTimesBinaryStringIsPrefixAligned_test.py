import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1375_number_of_times_binary_string_is_prefix_aligned/python'))

import pytest

from Solution1375_NumberOfTimesBinaryStringIsPrefixAligned import Solution1375_NumberOfTimesBinaryStringIsPrefixAligned


def test_example1():
    assert Solution1375_NumberOfTimesBinaryStringIsPrefixAligned().numTimesAllBlue([3, 2, 4, 1, 5]) == 2


def test_example2():
    assert Solution1375_NumberOfTimesBinaryStringIsPrefixAligned().numTimesAllBlue([4, 1, 2, 3]) == 1
