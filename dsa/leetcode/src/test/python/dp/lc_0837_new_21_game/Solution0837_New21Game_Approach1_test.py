import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0837_new_21_game/python'))

import pytest

from Solution0837_New21Game_Approach1 import Solution0837_New21Game_Approach1


def test_example1():
    assert Solution0837_New21Game_Approach1().new21Game(10, 1, 10) == pytest.approx(1.0, abs=1e-5)


def test_example2():
    assert Solution0837_New21Game_Approach1().new21Game(6, 1, 10) == pytest.approx(0.6, abs=1e-5)


def test_example3():
    assert Solution0837_New21Game_Approach1().new21Game(21, 17, 10) == pytest.approx(0.73278, abs=1e-5)
