import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0135_candy/python'))

import pytest

from Solution0135_Candy_Approach2 import Solution0135_Candy_Approach2


def test_example1():
    assert Solution0135_Candy_Approach2().candy([1, 0, 2]) == 5


def test_example2():
    assert Solution0135_Candy_Approach2().candy([1, 2, 2]) == 4
