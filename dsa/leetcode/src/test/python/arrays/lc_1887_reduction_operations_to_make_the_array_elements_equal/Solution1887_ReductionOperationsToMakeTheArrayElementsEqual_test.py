import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1887_reduction_operations_to_make_the_array_elements_equal/python'))

import pytest

from Solution1887_ReductionOperationsToMakeTheArrayElementsEqual import Solution1887_ReductionOperationsToMakeTheArrayElementsEqual


def test_example1():
    assert Solution1887_ReductionOperationsToMakeTheArrayElementsEqual().reductionOperations([5, 1, 3]) == 3


def test_example2():
    assert Solution1887_ReductionOperationsToMakeTheArrayElementsEqual().reductionOperations([1, 1, 1]) == 0


def test_example3():
    assert Solution1887_ReductionOperationsToMakeTheArrayElementsEqual().reductionOperations([1, 1, 2, 2, 3]) == 4
