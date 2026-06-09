# Time Series Analytics Platform

A Java-based internship project that processes time-series data, applies analytics, and exports results as JSON.

## Project Structure

```
Time-Series-Analytics-Platform/
├── src/
│   ├── Main.java
│   ├── TimeSeriesPoint.java
│   ├── TimeSeriesAnalytics.java
│   └── JsonExporter.java
├── data/
│   └── sample.csv
├── README.md
└── .gitignore
```

## Features

- CSV data ingestion
- Temporal range query
- Running average calculation
- Peak tracking (maximum value over time)
- JSON export of time-series records

## How to compile and run

1. Open the project folder in VS Code.
2. Open an integrated terminal.
3. Compile the Java files:

```bash
javac src/*.java
```

4. Run the project:

```bash
java -cp src Main
```

## Sample data

The `data/sample.csv` file contains time-series records in the format `timestamp,value`.

## Author

Inala Bhargavi
AICTE - EduSkills Virtual Internship Project
