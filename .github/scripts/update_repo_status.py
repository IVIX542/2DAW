import os
import re
import urllib.error
import urllib.request
from pathlib import Path

readme = Path("README.md")
text = readme.read_text(encoding="utf-8")

pattern = re.compile(
    r"^(?P<prefix>\s*-\s*)(?P<status>🟢|🔴)\s+"
    r"\[(?P<label>[^\]]+)\]"
    r"\(https://github\.com/(?P<owner>[^/]+)/(?P<repo>[^/)#?]+)/?\)"
    r"(?P<tail>.*)$",
    re.MULTILINE,
)

token = os.environ["GITHUB_TOKEN"]


def update_status(match):
    owner = match.group("owner")
    repo = match.group("repo")
    url = f"https://api.github.com/repos/{owner}/{repo}"

    request = urllib.request.Request(
        url,
        headers={
            "Accept": "application/vnd.github+json",
            "Authorization": f"Bearer {token}",
            "X-GitHub-Api-Version": "2022-11-28",
        },
    )

    try:
        with urllib.request.urlopen(request, timeout=20) as response:
            status = "🟢" if response.status == 200 else match.group("status")
    except urllib.error.HTTPError as error:
        if error.code != 404:
            raise
        status = "🔴"

    return (
        f"{match.group('prefix')}{status} "
        f"[{match.group('label')}]"
        f"(https://github.com/{owner}/{repo})"
        f"{match.group('tail')}"
    )


updated, count = pattern.subn(update_status, text)

if count == 0:
    raise SystemExit("No se encontraron repositorios con círculos en README.md")

readme.write_text(updated, encoding="utf-8")