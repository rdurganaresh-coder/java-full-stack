import subprocess
import sys
from pathlib import Path

import pytest

SOLUTION = Path(__file__).resolve().parent / '../../../../main/java/codeforces/strings/cf_00002_2_71a_way_too_long_words/python/CF_00002_2_71A_Way_Too_Long_Words.py'


def normalize(text):
    return "\n".join(line.rstrip() for line in text.strip().splitlines())


@pytest.mark.parametrize("data, expected", [
    ('4\nword\nlocalization\ninternationalization\npneumonoultramicroscopicsilicovolcanoconiosis\n', 'word\nl10n\ni18n\np43s')
])
def test_sample(data, expected):
    run = subprocess.run([sys.executable, str(SOLUTION)], input=data, capture_output=True, text=True, timeout=10)
    assert run.returncode == 0, run.stderr
    assert normalize(run.stdout) == normalize(expected)
