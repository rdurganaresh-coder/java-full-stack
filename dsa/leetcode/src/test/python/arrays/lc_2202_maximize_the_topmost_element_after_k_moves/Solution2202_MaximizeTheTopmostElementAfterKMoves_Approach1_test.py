import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2202_maximize_the_topmost_element_after_k_moves/python'))

import pytest

from Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1 import Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1


def test_example1():
    assert Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1().maximumTop([5, 2, 2, 4, 0, 6], 4) == 5


def test_example2():
    assert Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1().maximumTop([2], 1) == -1
