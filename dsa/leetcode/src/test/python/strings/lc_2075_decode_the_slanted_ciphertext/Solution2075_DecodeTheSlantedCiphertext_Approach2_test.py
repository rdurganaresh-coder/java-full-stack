import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2075_decode_the_slanted_ciphertext/python'))

import pytest

from Solution2075_DecodeTheSlantedCiphertext_Approach2 import Solution2075_DecodeTheSlantedCiphertext_Approach2


def test_example1():
    assert Solution2075_DecodeTheSlantedCiphertext_Approach2().decodeCiphertext('ch   ie   pr', 3) == 'cipher'


def test_example2():
    assert Solution2075_DecodeTheSlantedCiphertext_Approach2().decodeCiphertext('iveo    eed   l te   olc', 4) == 'i love leetcode'


def test_example3():
    assert Solution2075_DecodeTheSlantedCiphertext_Approach2().decodeCiphertext('coding', 1) == 'coding'
