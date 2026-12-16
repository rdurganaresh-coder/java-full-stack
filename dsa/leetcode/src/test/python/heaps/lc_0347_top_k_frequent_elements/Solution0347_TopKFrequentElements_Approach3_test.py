import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0347_top_k_frequent_elements/python'))

import pytest

from Solution0347_TopKFrequentElements_Approach3 import Solution0347_TopKFrequentElements_Approach3


def test_example1():
    assert sorted(map(repr, Solution0347_TopKFrequentElements_Approach3().topKFrequent([1, 1, 1, 2, 2, 3], 2))) == sorted(map(repr, [1, 2]))


def test_example2():
    assert sorted(map(repr, Solution0347_TopKFrequentElements_Approach3().topKFrequent([1], 1))) == sorted(map(repr, [1]))


def test_example3():
    assert sorted(map(repr, Solution0347_TopKFrequentElements_Approach3().topKFrequent([1, 2, 1, 2, 1, 2, 3, 1, 3, 2], 2))) == sorted(map(repr, [1, 2]))
