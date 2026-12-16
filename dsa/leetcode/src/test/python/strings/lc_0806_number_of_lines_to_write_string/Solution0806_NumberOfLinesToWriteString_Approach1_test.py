import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0806_number_of_lines_to_write_string/python'))

import pytest

from Solution0806_NumberOfLinesToWriteString_Approach1 import Solution0806_NumberOfLinesToWriteString_Approach1


def test_example1():
    assert Solution0806_NumberOfLinesToWriteString_Approach1().numberOfLines([10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10], 'abcdefghijklmnopqrstuvwxyz') == [3, 60]


def test_example2():
    assert Solution0806_NumberOfLinesToWriteString_Approach1().numberOfLines([4, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10], 'bbbcccdddaaa') == [2, 4]
