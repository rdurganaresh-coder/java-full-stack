import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/python'))

import pytest

from Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1 import Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1


def test_example1():
    assert Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1().areSimilar([[1, 2, 3], [4, 5, 6], [7, 8, 9]], 4) == False


def test_example2():
    assert Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1().areSimilar([[1, 2, 1, 2], [5, 5, 5, 5], [6, 3, 6, 3]], 2) == True


def test_example3():
    assert Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1().areSimilar([[2, 2], [2, 2]], 3) == True
