# ShipLens

## COMP-8547 Advanced Computing Concepts - Group 5

ShipLens is a Java-based courier information search, filtering and comparison engine.

It processes publicly available courier information and supports keyword search, filtering, spelling correction, word completion, frequency counting and ranked results.

## Technologies

- Java 25
- Maven
- Java Collections Framework
- Regular Expressions
- Simple Java GUI

## Project Structure

- crawler: Web crawling and URL management
- parser: HTML parsing, text extraction, cleaning and regex validation
- indexing: Inverted index and vocabulary
- spellcheck: Spell checking and word completion
- search: Searching, filtering, frequency tracking and ranking
- gui: Simple graphical interface

## Courier Sources

- Canada Post
- Purolator
- UPS Canada
- FedEx Canada
- Canpar

## Component Ownership

| Member | Responsibility | Package / Files |
|---|---|---|
| Gunj Dharmeshkumar Patel | Web Crawler & URL Management | crawler: WebCrawler, URLManager, HttpClientService, CrawlResult, CanadaPostCrawler |
| Dev Bhaveshkumar Patel | HTML Parser & Data Processing | parser and PurolatorCrawler |
| Aryankumar Rajnikant Patel | Inverted Index & Vocabulary | indexing and UPSCrawler |
| Ayush Jayeshkumar Patel | Spell Checking & Word Completion | spellcheck and FedExCrawler |
| Preyansh Minesh Patel | Search, Filtering, Frequency & Ranking | search and CanparCrawler |

All five courier-specific crawler classes are located in the crawler package. Ownership remains assigned as shown above.

## Data

- data/raw: Original collected public page data
- data/processed: Processed courier information

## Tests

Test source files belong in src/test/java/com/shiplens/ and mirror the main packages.

## Build

Requires JDK 25 and Maven.

    mvn clean compile

## Run

Run com.shiplens.Main from Eclipse or VS Code.
