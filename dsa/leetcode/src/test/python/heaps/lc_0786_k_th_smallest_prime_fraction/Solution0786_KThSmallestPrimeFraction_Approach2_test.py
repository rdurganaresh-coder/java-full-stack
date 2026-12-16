import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0786_k_th_smallest_prime_fraction/python'))

import pytest

from Solution0786_KThSmallestPrimeFraction_Approach2 import Solution0786_KThSmallestPrimeFraction_Approach2


def test_example1():
    assert Solution0786_KThSmallestPrimeFraction_Approach2().kthSmallestPrimeFraction([1, 2, 3, 5], 3) == [2, 5]


def test_example2():
    assert Solution0786_KThSmallestPrimeFraction_Approach2().kthSmallestPrimeFraction([1, 7], 1) == [1, 7]
