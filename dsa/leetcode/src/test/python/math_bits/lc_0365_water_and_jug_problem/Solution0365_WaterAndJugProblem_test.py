import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0365_water_and_jug_problem/python'))

import pytest

from Solution0365_WaterAndJugProblem import Solution0365_WaterAndJugProblem


def test_example1():
    assert Solution0365_WaterAndJugProblem().canMeasureWater(3, 5, 4) == True


def test_example2():
    assert Solution0365_WaterAndJugProblem().canMeasureWater(2, 6, 5) == False


def test_example3():
    assert Solution0365_WaterAndJugProblem().canMeasureWater(1, 2, 3) == True
