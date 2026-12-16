import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0386_lexicographical_numbers/python'))

import pytest

from Solution0386_LexicographicalNumbers_Approach1 import Solution0386_LexicographicalNumbers_Approach1


def test_example1():
    assert Solution0386_LexicographicalNumbers_Approach1().lexicalOrder(13) == [1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9]


def test_example2():
    assert Solution0386_LexicographicalNumbers_Approach1().lexicalOrder(2) == [1, 2]
