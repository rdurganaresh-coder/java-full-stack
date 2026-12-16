import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0799_champagne_tower/python'))

import pytest

from Solution0799_ChampagneTower_Approach2 import Solution0799_ChampagneTower_Approach2


def test_example1():
    assert Solution0799_ChampagneTower_Approach2().champagneTower(1, 1, 1) == pytest.approx(0.0, abs=1e-5)


def test_example2():
    assert Solution0799_ChampagneTower_Approach2().champagneTower(2, 1, 1) == pytest.approx(0.5, abs=1e-5)


def test_example3():
    assert Solution0799_ChampagneTower_Approach2().champagneTower(100000009, 33, 17) == pytest.approx(1.0, abs=1e-5)
