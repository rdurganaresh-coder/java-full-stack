import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0334_increasing_triplet_subsequence/python'))

import pytest

from Solution0334_IncreasingTripletSubsequence_Approach1 import Solution0334_IncreasingTripletSubsequence_Approach1


def test_example1():
    assert Solution0334_IncreasingTripletSubsequence_Approach1().increasingTriplet([1, 2, 3, 4, 5]) == True


def test_example2():
    assert Solution0334_IncreasingTripletSubsequence_Approach1().increasingTriplet([5, 4, 3, 2, 1]) == False


def test_example3():
    assert Solution0334_IncreasingTripletSubsequence_Approach1().increasingTriplet([2, 1, 5, 0, 4, 6]) == True
