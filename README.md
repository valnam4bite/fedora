# Photo Duplicate Finder

Find duplicate photos by comparing image hashes instead of file names.

This project simulates a photo library scanner that detects identical images even when filenames are different.

---

## Example

```
Scanning Photos...

Found duplicates

beach.jpg
vacation001.jpg

family.png
IMG_9321.png

----------------------------

Images scanned : 8
Duplicate groups : 2
```

---

## Project Files

Main.kt

Application entry point.

Scanner.kt

Scans image collection.

HashGenerator.kt

Produces image hashes.

DuplicateFinder.kt

Groups duplicate images.

Report.kt

Prints the final report.

SampleImages.kt

Demo image library.

---

## Run

```
./gradlew run
```

---

Console application written in Kotlin.
