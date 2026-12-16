import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2856_minimum_array_length_after_pair_removals/python'))

import pytest

from Solution2856_MinimumArrayLengthAfterPairRemovals import Solution2856_MinimumArrayLengthAfterPairRemovals


def test_example1():
    assert Solution2856_MinimumArrayLengthAfterPairRemovals().minLengthAfterRemovals([1, 2, 3, 4]) == 0


def test_example2():
    assert Solution2856_MinimumArrayLengthAfterPairRemovals().minLengthAfterRemovals([1, 1, 2, 2, 3, 3]) == 0


def test_example3():
    assert Solution2856_MinimumArrayLengthAfterPairRemovals().minLengthAfterRemovals([1000000000, 1000000000]) == 2


def test_example4():
    assert Solution2856_MinimumArrayLengthAfterPairRemovals().minLengthAfterRemovals([2, 3, 4, 4, 4]) == 1
