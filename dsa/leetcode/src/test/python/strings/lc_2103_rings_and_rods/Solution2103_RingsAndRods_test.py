import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2103_rings_and_rods/python'))

import pytest

from Solution2103_RingsAndRods import Solution2103_RingsAndRods


def test_example1():
    assert Solution2103_RingsAndRods().countPoints('B0B6G0R6R0R6G9') == 1


def test_example2():
    assert Solution2103_RingsAndRods().countPoints('B0R0G0R9R0B0G0') == 1


def test_example3():
    assert Solution2103_RingsAndRods().countPoints('G4') == 0
