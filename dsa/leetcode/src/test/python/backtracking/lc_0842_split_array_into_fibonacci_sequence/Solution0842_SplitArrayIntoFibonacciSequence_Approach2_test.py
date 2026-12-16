import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0842_split_array_into_fibonacci_sequence/python'))

import pytest

from Solution0842_SplitArrayIntoFibonacciSequence_Approach2 import Solution0842_SplitArrayIntoFibonacciSequence_Approach2


def test_example1():
    assert Solution0842_SplitArrayIntoFibonacciSequence_Approach2().splitIntoFibonacci('1101111') == [11, 0, 11, 11]


def test_example2():
    assert Solution0842_SplitArrayIntoFibonacciSequence_Approach2().splitIntoFibonacci('112358130') == []


def test_example3():
    assert Solution0842_SplitArrayIntoFibonacciSequence_Approach2().splitIntoFibonacci('0123') == []
