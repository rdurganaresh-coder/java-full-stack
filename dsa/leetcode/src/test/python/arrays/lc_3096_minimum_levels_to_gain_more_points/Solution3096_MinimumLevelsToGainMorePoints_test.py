import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3096_minimum_levels_to_gain_more_points/python'))

import pytest

from Solution3096_MinimumLevelsToGainMorePoints import Solution3096_MinimumLevelsToGainMorePoints


def test_example1():
    assert Solution3096_MinimumLevelsToGainMorePoints().minimumLevels([1, 0, 1, 0]) == 1


def test_example2():
    assert Solution3096_MinimumLevelsToGainMorePoints().minimumLevels([1, 1, 1, 1, 1]) == 3


def test_example3():
    assert Solution3096_MinimumLevelsToGainMorePoints().minimumLevels([0, 0]) == -1
