import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1556_thousand_separator/python'))

import pytest

from Solution1556_ThousandSeparator import Solution1556_ThousandSeparator


def test_example1():
    assert Solution1556_ThousandSeparator().thousandSeparator(987) == '987'


def test_example2():
    assert Solution1556_ThousandSeparator().thousandSeparator(1234) == '1.234'
