import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0913_cat_and_mouse/python'))

import pytest

from Solution0913_CatAndMouse_Approach1 import Solution0913_CatAndMouse_Approach1


def test_example1():
    assert Solution0913_CatAndMouse_Approach1().catMouseGame([[2, 5], [3], [0, 4, 5], [1, 4, 5], [2, 3], [0, 2, 3]]) == 0


def test_example2():
    assert Solution0913_CatAndMouse_Approach1().catMouseGame([[1, 3], [0], [3], [0, 2]]) == 1
