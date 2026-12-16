import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1899_merge_triplets_to_form_target_triplet/python'))

import pytest

from Solution1899_MergeTripletsToFormTargetTriplet_Approach1 import Solution1899_MergeTripletsToFormTargetTriplet_Approach1


def test_example1():
    assert Solution1899_MergeTripletsToFormTargetTriplet_Approach1().mergeTriplets([[2, 5, 3], [1, 8, 4], [1, 7, 5]], [2, 7, 5]) == True


def test_example2():
    assert Solution1899_MergeTripletsToFormTargetTriplet_Approach1().mergeTriplets([[3, 4, 5], [4, 5, 6]], [3, 2, 5]) == False


def test_example3():
    assert Solution1899_MergeTripletsToFormTargetTriplet_Approach1().mergeTriplets([[2, 5, 3], [2, 3, 4], [1, 2, 5], [5, 2, 3]], [5, 5, 5]) == True
