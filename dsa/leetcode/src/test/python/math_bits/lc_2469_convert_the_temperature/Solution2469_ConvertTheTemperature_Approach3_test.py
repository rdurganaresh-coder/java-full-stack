import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2469_convert_the_temperature/python'))

import pytest

from Solution2469_ConvertTheTemperature_Approach3 import Solution2469_ConvertTheTemperature_Approach3


def test_example1():
    assert Solution2469_ConvertTheTemperature_Approach3().convertTemperature(36.5) == [309.65, 97.7]


def test_example2():
    assert Solution2469_ConvertTheTemperature_Approach3().convertTemperature(122.11) == [395.26, 251.798]
