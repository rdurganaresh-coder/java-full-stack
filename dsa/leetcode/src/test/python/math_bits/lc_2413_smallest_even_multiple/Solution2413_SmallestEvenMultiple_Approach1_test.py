import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2413_smallest_even_multiple/python'))

import pytest

from Solution2413_SmallestEvenMultiple_Approach1 import Solution2413_SmallestEvenMultiple_Approach1


def test_example1():
    assert Solution2413_SmallestEvenMultiple_Approach1().smallestEvenMultiple(5) == 10


def test_example2():
    assert Solution2413_SmallestEvenMultiple_Approach1().smallestEvenMultiple(6) == 6
