import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1728_cat_and_mouse_ii/python'))

import pytest

from Solution1728_CatAndMouseIi_Approach2 import Solution1728_CatAndMouseIi_Approach2


def test_example1():
    assert Solution1728_CatAndMouseIi_Approach2().canMouseWin(['####F', '#C...', 'M....'], 1, 2) == True


def test_example2():
    assert Solution1728_CatAndMouseIi_Approach2().canMouseWin(['M.C...F'], 1, 4) == True


def test_example3():
    assert Solution1728_CatAndMouseIi_Approach2().canMouseWin(['M.C...F'], 1, 3) == False
