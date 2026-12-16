import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1646_get_maximum_in_generated_array/python'))

import pytest

from Solution1646_GetMaximumInGeneratedArray import Solution1646_GetMaximumInGeneratedArray


def test_example1():
    assert Solution1646_GetMaximumInGeneratedArray().getMaximumGenerated(7) == 3


def test_example2():
    assert Solution1646_GetMaximumInGeneratedArray().getMaximumGenerated(2) == 1


def test_example3():
    assert Solution1646_GetMaximumInGeneratedArray().getMaximumGenerated(3) == 2
