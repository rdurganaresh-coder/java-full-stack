import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/design/lc_2363_merge_similar_items/python'))

import pytest

from Solution2363_MergeSimilarItems import Solution2363_MergeSimilarItems


def test_example1():
    assert Solution2363_MergeSimilarItems().mergeSimilarItems([[1, 1], [4, 5], [3, 8]], [[3, 1], [1, 5]]) == [[1, 6], [3, 9], [4, 5]]


def test_example2():
    assert Solution2363_MergeSimilarItems().mergeSimilarItems([[1, 1], [3, 2], [2, 3]], [[2, 1], [3, 2], [1, 3]]) == [[1, 4], [2, 4], [3, 4]]


def test_example3():
    assert Solution2363_MergeSimilarItems().mergeSimilarItems([[1, 3], [2, 2]], [[7, 1], [2, 2], [1, 4]]) == [[1, 7], [2, 4], [7, 1]]
