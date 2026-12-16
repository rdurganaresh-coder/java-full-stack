import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2289_steps_to_make_array_non_decreasing/python'))

import pytest

from Solution2289_StepsToMakeArrayNonDecreasing import Solution2289_StepsToMakeArrayNonDecreasing


def test_example1():
    assert Solution2289_StepsToMakeArrayNonDecreasing().totalSteps([5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11]) == 3


def test_example2():
    assert Solution2289_StepsToMakeArrayNonDecreasing().totalSteps([4, 5, 7, 7, 13]) == 0
