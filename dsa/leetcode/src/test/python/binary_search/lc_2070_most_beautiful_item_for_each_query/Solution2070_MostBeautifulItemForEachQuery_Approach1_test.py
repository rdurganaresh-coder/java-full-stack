import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2070_most_beautiful_item_for_each_query/python'))

import pytest

from Solution2070_MostBeautifulItemForEachQuery_Approach1 import Solution2070_MostBeautifulItemForEachQuery_Approach1


def test_example1():
    assert Solution2070_MostBeautifulItemForEachQuery_Approach1().maximumBeauty([[1, 2], [3, 2], [2, 4], [5, 6], [3, 5]], [1, 2, 3, 4, 5, 6]) == [2, 4, 5, 5, 6, 6]


def test_example2():
    assert Solution2070_MostBeautifulItemForEachQuery_Approach1().maximumBeauty([[1, 2], [1, 2], [1, 3], [1, 4]], [1]) == [4]


def test_example3():
    assert Solution2070_MostBeautifulItemForEachQuery_Approach1().maximumBeauty([[10, 1000]], [5]) == [0]
