import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0401_binary_watch/python'))

import pytest

from Solution0401_BinaryWatch_Approach1 import Solution0401_BinaryWatch_Approach1


def test_example1():
    assert sorted(map(repr, Solution0401_BinaryWatch_Approach1().readBinaryWatch(1))) == sorted(map(repr, ['0:01', '0:02', '0:04', '0:08', '0:16', '0:32', '1:00', '2:00', '4:00', '8:00']))


def test_example2():
    assert sorted(map(repr, Solution0401_BinaryWatch_Approach1().readBinaryWatch(9))) == sorted(map(repr, []))
