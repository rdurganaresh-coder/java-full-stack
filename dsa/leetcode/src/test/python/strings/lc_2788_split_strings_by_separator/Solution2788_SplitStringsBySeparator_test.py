import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2788_split_strings_by_separator/python'))

import pytest

from Solution2788_SplitStringsBySeparator import Solution2788_SplitStringsBySeparator


def test_example1():
    assert Solution2788_SplitStringsBySeparator().splitWordsBySeparator(['one.two.three', 'four.five', 'six'], '.') == ['one', 'two', 'three', 'four', 'five', 'six']


def test_example2():
    assert Solution2788_SplitStringsBySeparator().splitWordsBySeparator(['$easy$', '$problem$'], '$') == ['easy', 'problem']


def test_example3():
    assert Solution2788_SplitStringsBySeparator().splitWordsBySeparator(['|||'], '|') == []
