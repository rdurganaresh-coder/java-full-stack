import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0903_valid_permutations_for_di_sequence/python'))

import pytest

from Solution0903_ValidPermutationsForDiSequence_Approach2 import Solution0903_ValidPermutationsForDiSequence_Approach2


def test_example1():
    assert Solution0903_ValidPermutationsForDiSequence_Approach2().numPermsDISequence('DID') == 5


def test_example2():
    assert Solution0903_ValidPermutationsForDiSequence_Approach2().numPermsDISequence('D') == 1
