import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1629_slowest_key/python'))

import pytest

from Solution1629_SlowestKey import Solution1629_SlowestKey


def test_example1():
    assert Solution1629_SlowestKey().slowestKey([9, 29, 49, 50], 'cbcd') == 'c'


def test_example2():
    assert Solution1629_SlowestKey().slowestKey([12, 23, 36, 46, 62], 'spuda') == 'a'
