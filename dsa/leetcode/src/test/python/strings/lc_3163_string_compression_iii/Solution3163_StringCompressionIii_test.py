import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3163_string_compression_iii/python'))

import pytest

from Solution3163_StringCompressionIii import Solution3163_StringCompressionIii


def test_example1():
    assert Solution3163_StringCompressionIii().compressedString('abcde') == '1a1b1c1d1e'


def test_example2():
    assert Solution3163_StringCompressionIii().compressedString('aaaaaaaaaaaaaabb') == '9a5a2b'
