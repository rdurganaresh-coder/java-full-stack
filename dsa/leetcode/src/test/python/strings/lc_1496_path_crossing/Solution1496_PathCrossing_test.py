import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1496_path_crossing/python'))

import pytest

from Solution1496_PathCrossing import Solution1496_PathCrossing


def test_example1():
    assert Solution1496_PathCrossing().isPathCrossing('NES') == False


def test_example2():
    assert Solution1496_PathCrossing().isPathCrossing('NESWW') == True
