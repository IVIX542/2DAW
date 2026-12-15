import os
import re
import urllib.error
import urllib.request
from pathlib import Path

pattern = re.compile(
    r"^(?P<prefix>\s*-\s*(?:\*\*[^*]+\*\*\s*·\s*)?)(?P<status>🟢|🔴)\s+"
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


total = 0
for name in ("README.md", "README_GITHUB.md"):
    readme = Path(name)
    if not readme.exists():
        continue
    updated, count = pattern.subn(update_status, readme.read_text(encoding="utf-8"))
    total += count
    if count:
        readme.write_text(updated, encoding="utf-8")

if total == 0:
    raise SystemExit("No se encontraron repositorios con círculos en README.md")