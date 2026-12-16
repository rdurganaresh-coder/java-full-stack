import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1090_largest_values_from_labels/python'))

import pytest

from Solution1090_LargestValuesFromLabels_Approach2 import Solution1090_LargestValuesFromLabels_Approach2


def test_example1():
    assert Solution1090_LargestValuesFromLabels_Approach2().largestValsFromLabels([5, 4, 3, 2, 1], [1, 1, 2, 2, 3], 3, 1) == 9


def test_example2():
    assert Solution1090_LargestValuesFromLabels_Approach2().largestValsFromLabels([5, 4, 3, 2, 1], [1, 3, 3, 3, 2], 3, 2) == 12


def test_example3():
    assert Solution1090_LargestValuesFromLabels_Approach2().largestValsFromLabels([9, 8, 8, 7, 6], [0, 0, 0, 1, 1], 3, 1) == 16
