import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2948_make_lexicographically_smallest_array_by_swapping_elements/python'))

import pytest

from Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3 import Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3


def test_example1():
    assert Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3().lexicographicallySmallestArray([1, 5, 3, 9, 8], 2) == [1, 3, 5, 8, 9]


def test_example2():
    assert Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3().lexicographicallySmallestArray([1, 7, 6, 18, 2, 1], 3) == [1, 6, 7, 18, 1, 2]


def test_example3():
    assert Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3().lexicographicallySmallestArray([1, 7, 28, 19, 10], 3) == [1, 7, 28, 19, 10]
