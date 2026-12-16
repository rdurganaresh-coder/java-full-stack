import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0187_repeated_dna_sequences/python'))

import pytest

from Solution0187_RepeatedDnaSequences_Approach3 import Solution0187_RepeatedDnaSequences_Approach3


def test_example1():
    assert sorted(map(repr, Solution0187_RepeatedDnaSequences_Approach3().findRepeatedDnaSequences('AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT'))) == sorted(map(repr, ['AAAAACCCCC', 'CCCCCAAAAA']))


def test_example2():
    assert sorted(map(repr, Solution0187_RepeatedDnaSequences_Approach3().findRepeatedDnaSequences('AAAAAAAAAAAAA'))) == sorted(map(repr, ['AAAAAAAAAA']))
