# flatfile-invoice-parser

Small Java project for parsing and validating **flat files** with invoice data.

The input file contains line-based records of the following types:

- `HEAD` – invoice header
- `TEXT` – free text lines on HEAD or POS level
- `ALC` – allowances/charges
- `POS` – invoice line items

The parser builds an object hierarchy (`HeadBlock` / `PosBlock`), validates all fields according to a flatfile specification and then creates **one JSON file per valid HEAD record**.

> Note: the example file `sample-input` contains only dummy/test data.

---

## Features

- Read a flat file with `|`-separated fields (HEAD/TEXT/ALC/POS)
- Per-line validation:
  - required fields (`validateRequiredFields`)
  - length limits (`validateLengthOfFields`)
  - format checks (date, decimal, currency, etc.)
  - optional fields with their own rules
- Object hierarchy:
  - `HeadBlock` contains
    - the `Head` record
    - its `TEXT` and `ALC` records on HEAD level
    - a list of `PosBlock`s
  - `PosBlock` contains
    - the `Pos` record
    - its `TEXT` and `ALC` records on POS level
- Occurrence checks:
  - max. number of TEXT/ALC/POS per HEAD
  - max. number of TEXT/ALC per POS
- VAT consistency check (`MWSValidator`):
  - verifies that the global tax rate in HEAD (`OHTMWS`) is consistent with tax rates in POS/ALC fields (`OPOMWS`, `OZAMWS`)
- JSON export with Jackson:
  - for each valid HEAD a JSON file is created
  - file name scheme: `<input-file-name>_<OHTDON>.json`

---

## Project structure

Main packages:

- `de.kirizleev.parser`
  - `Parser` – entry point, reads the file, coordinates validation and output
  - `BlockState` – internal state enum (HEAD, POS, SKIP_HEAD, SKIP_POS, NONE)
- `de.kirizleev.parser.model`
  - POJOs like `Head`, `Pos`, `HeadBlock`, `PosBlock`, `Text`, `Alc`, ...
- `de.kirizleev.parser.validation`
  - `AbstractValidator` – base class for line validators
  - `HeadValidator`, `PosValidator`, `TextValidator`, `AlcValidator`
  - `MWSValidator` – VAT consistency checks across a `HeadBlock`
- `de.kirizleev.parser.output`
  - `OutputGenerator` – creates JSON files per HEAD using Jackson

Additional files/directories:

- `sample-input` – example flatfile (dummy data)
- `output/` – target directory for generated JSON files

---

## Requirements

- Java 17+ (or compatible)
- Gradle (wrapper `./gradlew` / `gradlew.bat` is included)
- IDE such as IntelliJ IDEA (optional, but convenient)

---

## Build & Run

### 1. Build the project

```bash
./gradlew clean build
```

### 2. Run the parser

If you use Gradle’s application plugin, you can run it like this:

```bash
./gradlew run --args="path/to/sample-input"
```

Or run it directly from your IDE:

1. Create a Run Configuration for the `Parser` class.
2. Add one **program argument** – the path to the input file, e.g.

   ```
   /path/to/project/src/main/java/de/kirizleev/parser/sample-input
   ```

3. Run the configuration.

After a successful run you should see JSON files in the directory.  
The file name pattern is:

```text
<input-file-name>_<OHTDON>.json
```

Example:

```text
sample-input_IX169381.json
```

---

## Logging & error handling

- If a record is invalid, a descriptive warning is written using `java.util.logging.Logger`.
- Invalid lines are **skipped**, the parser continues with the rest of the file.
- TEXT/ALC records are only attached if their parent is valid:
  - invalid HEAD → its POS/TEXT/ALC records are skipped
  - invalid POS → its TEXT/ALC records on POS level are skipped

---

## Purpose

This repository is a **practice/demo project** that mirrors a realistic flatfile parsing use case:

- shows clean, testable parser code in Java
- demonstrates how to separate validation logic from mapping logic
- illustrates how to use Jackson for JSON export