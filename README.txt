# StitchDesk
## An Embrova Product | Embroidery Software Hub & Design Inspection Workspace

Website: https://embrova.github.io/StitchDesk/
Repository: https://github.com/Embrova/StitchDesk
Platform: Browser-based web application
Primary embroidery formats: Wilcom EMB and Tajima DST

---

## 1. About StitchDesk

StitchDesk is an Embrova product, built for embroidery designers, digitizers and production professionals. It is a browser-based embroidery workspace for embroidery designers, digitizers and production professionals.

It brings embroidery file inspection, stitch analysis, machine movement visualization, thread analysis, production reporting and embroidery software resources into one interface.

StitchDesk provides dedicated tools for inspecting Wilcom EMB files and Tajima DST files.

## 2. Main Features

### 2.1 EMB Viewer

Inspect Wilcom EMB files directly in your browser.

- Open EMB files from your computer.
- Embroidery design preview.
- Design width and height, when available.
- Design name, stitch count, colours, stops and colour changes, when available.
- Machine, Wilcom version and file size information, when available.
- Zoom in and zoom out.
- Rotate design preview.
- Fit preview to workspace.

### 2.2 EMB Production Analysis

Analyze available production information extracted from EMB files.

- Production statistics.
- Sequence distribution.
- Stitch count comparison.
- Thread colour information.
- Metadata confidence analysis.
- Sequence records and stitch totals.
- Thread length information.
- Estimated thread consumption by colour.

### 2.3 EMB Sequence & Thread Breakdown

Inspect individual sequence records.

Available fields include sequence number, thread or colour, stitch count, thread length, thread index, thread code and palette.

Additional controls include paginated sequence tables, adjustable rows per page, page navigation, sequence stitch totals and metadata stitch-count comparison.

### 2.4 EMB Structure Inspector

Inspect observed internal binary structures of EMB files.

- Stream presence and format information.
- Property 18 record validation.
- Record integrity inspection.
- Optional stream detection.
- Unknown record field identification.
- Technical property mapping.

The inspector reports observed binary structure. It does not claim to reconstruct unavailable embroidery geometry, stitch commands, object boundaries, underlay or density.

### 2.5 EMB Raw Data Inspection

Inspect and download selected raw data extracted from an EMB file.

- DesignDocument.bin
- Contents.bin
- report.json

These are read-only extracts. The viewer does not guess stitch coordinates from opaque binary data.

## 3. DST Viewer

StitchDesk includes an independent Tajima DST analysis workspace. No EMB file is required to use it.

### 3.1 DST 2D Stitch Studio

- 2D stitch visualization.
- Technical, thread, clean and outline preview styles.
- Adjustable thread thickness.
- Background controls.
- Design dimensions.
- Zoom in and zoom out.
- Fit design and fullscreen preview.
- Measurement tool.

### 3.2 Stitch Playback & Navigation

- Forward and backward playback.
- Next stitch and previous stitch.
- Playback reset.
- Adjustable playback step.
- Sequence progress indicator and record counter.
- Previous and next stop navigation.
- Previous and next jump navigation.
- Full-design and current-stop playback ranges.

### 3.3 DST Display Controls

Toggle the visibility of the grid, jump movements and stop movements.

### 3.4 DST Machine Analyzer

Available analysis includes needle stitch count, jump records, colour stops, design dimensions, machine movement analysis, validation warnings and stitch movement information.

### 3.5 DST Thread & Colour Analyzer

- Colour sequence analysis.
- Colour change count.
- Editable thread preview colours.
- Estimated thread consumption.
- Adjustable thread allowance.
- Thread colour reset.
- Needle path information.
- Thread consumption CSV export.

DST files do not store reliable original thread brand or RGB values. Thread consumption is estimated from needle-stitch path length and the selected allowance. It is not measured consumption.

### 3.6 DST Command Inspector

Inspect individual machine movement records.

Available information:
- Record number.
- Command type.
- X and Y coordinates.
- Delta X and Delta Y.
- Movement distance.

Filters:
- All commands.
- Needle stitches.
- Jump movements.
- Stops and colour changes.

Additional controls include adjustable page size, record-number search, direct record navigation and pagination.

### 3.7 DST Export Options

- Records CSV.
- Analysis JSON.
- Thread colour CSV.
- Printable report.

## 4. Production Worksheet PDF

StitchDesk includes a customizable Production Worksheet PDF generator.

Users can select which available information to include. The worksheet supports options for the StitchDesk header, design preview, dimensions, design name, stitch count, colours, colour changes, stops, trims, thread consumption and sequence details.

PDF customization includes individual checkbox selection, Select All, Cancel and Generate PDF controls. The layout and text sizes adjust to the selected content.

## 5. Software Download Library

StitchDesk includes a software resource library. Its catalogue is loaded from:

`data/software-library.json`

Each software entry supports:
- Software name, description, category and icon.
- Multiple versions.
- Platform and architecture information.
- Version-specific files.
- File type, format and size.
- Download URL and mirror URL.
- Additional notes.

Supported categories include Digitizing, Graphics, Viewer and Utilities.

Library controls include software search, version and file search, category filtering, and version-specific resource listings.

## 6. Supported File Formats

| Format | Purpose |
|---|---|
| EMB | Wilcom embroidery design inspection |
| DST | Tajima machine movement analysis |
| CSV | Data and analysis export |
| JSON | Structured analysis export |
| BIN | Raw EMB data extraction |
| PDF | Production worksheet and reports |

## 7. User Interface

- Responsive web interface.
- Desktop workspace and mobile-friendly layout.
- Navigation drawer.
- Dedicated EMB and DST workspaces.
- Software resource library.
- Preview and analysis panels.
- Interactive tables.
- Customizable PDF dialog.

## 8. Privacy & File Processing

The EMB and DST inspection workflows are designed for browser-based file processing. Selected embroidery files are processed locally in the browser for these workflows; they are not uploaded to a server by the described file-opening process.

Raw data exports are generated from the selected file. External software downloads use the links configured in the software catalogue.

## 9. Technology & Project Structure

StitchDesk is published as a static website using GitHub Pages.

```text
StitchDesk/
├── .github/
│   └── workflows/
│       └── static.yml
├── data/
│   └── software-library.json
├── img/
│   └── software/
├── index.html
└── README.txt
```

- `index.html`: Main application interface and functionality.
- `data/software-library.json`: Software library catalogue.
- `img/software/`: Software icons and images.
- `.github/workflows/static.yml`: GitHub Pages deployment workflow.
- `README.txt`: Project documentation.

## 10. How to Use

### EMB Viewer

1. Open the StitchDesk website.
2. Select Open EMB Viewer.
3. Choose an EMB file from your device.
4. Inspect the design preview and available design information.
5. Review production, sequence and thread analysis.
6. Generate a customized Production Worksheet PDF.

### DST Viewer

1. Open the StitchDesk website.
2. Select DST Viewer.
3. Choose a DST file from your device.
4. Inspect the 2D stitch preview.
5. Use playback and navigation controls.
6. Review machine movement, validation and thread analysis.
7. Export the available reports.

### Software Library

1. Open Software Download Library.
2. Search for a software name, version or file.
3. Select a category.
4. Browse the available versions and resources.
5. Open the required configured download or resource link.

## 11. Deployment

StitchDesk is hosted through GitHub Pages.

Repository: https://github.com/Embrova/StitchDesk
Live website: https://embrova.github.io/StitchDesk/

The deployment workflow runs on pushes to the `main` branch and can also be started manually from the GitHub Actions tab.

After deployment, verify the workflow result and test the live website.

## 12. Development Principles

- Preserve existing functionality.
- Avoid unnecessary changes to unrelated modules.
- Keep EMB and DST analysis independent.
- Preserve original source files.
- Report only information supported by the selected file.
- Do not invent unavailable metadata.
- Keep file inspection read-only.
- Validate changes before deployment.
- Maintain responsive layouts.
- Keep documentation synchronized with the application.

## 13. Roadmap

Potential future improvements include:

- Advanced EMB stitch geometry visualization.
- Advanced embroidery object inspection.
- More production report customization.
- Additional machine format support.
- Enhanced thread and colour management.
- Advanced design comparison.
- More export formats.
- Improved software library management.
- Expanded production analysis.
- Additional embroidery workflow utilities.

Roadmap items are proposed improvements, not claims of currently implemented functionality.

## 14. Limitations

- Available EMB metadata depends on the source file.
- Some EMB internal structures are not decoded.
- DST does not contain reliable original thread brand or RGB information.
- DST thread consumption is estimated, not measured.
- DST jump records are not automatically classified as trims.
- The viewer does not reconstruct unavailable Wilcom object geometry.
- Software download availability depends on configured external links.

## 15. Credits & License

Project: StitchDesk  
Repository: https://github.com/Embrixa/StitchDesk  
Website: https://embrixa.github.io/StitchDesk/  
Project maintainer: Embrixa

No separate open-source license is currently documented. Reuse and redistribution permissions should be clarified before treating the project as open source.

---

**StitchDesk**  
Embroidery Software Hub & Design Inspection Workspace

Built for embroidery designers, digitizers and production professionals.
