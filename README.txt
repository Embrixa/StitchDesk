StitchDesk GitHub Pages software library

Put these items in your GitHub repository:

index.html
data/software-library.json
img/software/wilcom.png
img/software/other-software.png

The website automatically loads:
./data/software-library.json

Software icons are loaded using the icon path in each JSON entry.
Example:
"icon": "img/software/wilcom.png"

JSON structure:
Software -> versions[] -> files[]

Supported categories:
digitizing, graphics, viewer, utility

Each version supports multiple related files.
Each file supports:
name, type, format, size, downloadUrl, mirrorUrl, notes

When you send me software names, versions and download links, I will convert them into this JSON format.
