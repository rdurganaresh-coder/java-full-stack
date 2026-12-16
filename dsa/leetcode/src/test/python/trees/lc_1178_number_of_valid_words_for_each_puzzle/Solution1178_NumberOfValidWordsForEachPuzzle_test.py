import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1178_number_of_valid_words_for_each_puzzle/python'))

import pytest

from Solution1178_NumberOfValidWordsForEachPuzzle import Solution1178_NumberOfValidWordsForEachPuzzle


def test_example1():
    assert Solution1178_NumberOfValidWordsForEachPuzzle().findNumOfValidWords(['aaaa', 'asas', 'able', 'ability', 'actt', 'actor', 'access'], ['aboveyz', 'abrodyz', 'abslute', 'absoryz', 'actresz', 'gaswxyz']) == [1, 1, 3, 2, 4, 0]


def test_example2():
    assert Solution1178_NumberOfValidWordsForEachPuzzle().findNumOfValidWords(['apple', 'pleas', 'please'], ['aelwxyz', 'aelpxyz', 'aelpsxy', 'saelpxy', 'xaelpsy']) == [0, 1, 3, 2, 0]
