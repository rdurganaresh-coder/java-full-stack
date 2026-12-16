import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0502_ipo/python'))

import pytest

from Solution0502_Ipo import Solution0502_Ipo


def test_example1():
    assert Solution0502_Ipo().findMaximizedCapital(2, 0, [1, 2, 3], [0, 1, 1]) == 4


def test_example2():
    assert Solution0502_Ipo().findMaximizedCapital(3, 0, [1, 2, 3], [0, 1, 2]) == 6
