# Parallel Web Crawler

## Overview
The Parallel Web Crawler is a high-performance, multi-threaded web crawling application developed as part of the Udacity Advanced Java Programming Techniques course. This project demonstrates the implementation of concurrent programming patterns, the ForkJoin framework, and performance profiling to create an efficient web crawler that can process multiple web pages simultaneously.

## Problem Statement
UdaciSearch, a startup focused on SEO optimization, needed to improve the performance of their legacy single-threaded web crawler. The goal was to upgrade the crawler to leverage multi-core architectures, significantly increasing throughput and processing speed while maintaining the same functionality and data accuracy.

## Key Features

### Parallel Processing
- Multi-threaded web crawling using Java's ForkJoinPool
- Configurable parallelism based on available CPU cores
- Thread-safe data structures for concurrent access
- Efficient task distribution and load balancing

### Crawler Configuration
- JSON-based configuration system
- Configurable starting URLs and crawl depth
- URL and word filtering using regex patterns
- Timeout and result limits
- Implementation override for testing

### Output Management
- JSON result output with word counts and URLs visited
- Configurable output paths (file or stdout)
- Performance profiling data
- Thread-safe result aggregation

### Performance Profiling
- Method-level profiling using dynamic proxies
- Execution time tracking
- Thread-aware profiling
- Configurable profiler output

## Technologies Used
- Java 11+
- Maven
- ForkJoinPool (java.util.concurrent)
- Jackson JSON Library
- JSoup (HTML parsing)
- Guice (Dependency Injection)
- JUnit 5 (Testing)
- Dynamic Proxies (Profiling)

## Project Structure

```
parallel-web-crawler/
│
├── README.md
├── .gitignore
├── pom.xml
│
├── documentation/
│   ├── Parallel Web Crawler Project Documentation.docx
│   └── images
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── udacity/
    │   │           └── webcrawler/
    │   │               ├── main/
    │   │               │   └── WebCrawlerMain.java
    │   │               ├── json/
    │   │               │   ├── ConfigurationLoader.java
    │   │               │   ├── CrawlerConfiguration.java
    │   │               │   ├── CrawlResultWriter.java
    │   │               │   └── CrawlResult.java
    │   │               ├── ParallelWebCrawler.java
    │   │               ├── SequentialWebCrawler.java
    │   │               ├── WordCounts.java
    │   │               ├── parser/
    │   │               │   ├── PageParser.java
    │   │               │   └── PageParserFactory.java
    │   │               └── profiler/
    │   │                   ├── Profiler.java
    │   │                   ├── ProfilerImpl.java
    │   │                   ├── ProfilingMethodInterceptor.java
    │   │                   └── ProfilingState.java
    │   │
    │   ├── resources/
    │   │   └── config/
    │   │       ├── sample_config.json
    │   │       └── sample_config_sequential.json
    │   │
    │   └── config/
    │
    └── test/
        └── java/
            └── com/
                └── udacity/
                    └── webcrawler/
                        ├── ParallelWebCrawlerTest.java
                        ├── WebCrawlerTest.java
                        └── profiler/
                            └── ProfilerTest.java
```

## Architecture

### Design Patterns
- **ForkJoin Framework**: Recursive task decomposition for parallel processing
- **Singleton Pattern**: Service classes for crawler management
- **Builder Pattern**: Configuration object construction
- **Proxy Pattern**: Method profiling using dynamic proxies
- **Dependency Injection**: Guice framework for loose coupling

### Key Components

#### ConfigurationLoader
- Reads JSON configuration files
- Uses Jackson ObjectMapper for deserialization
- Validates configuration parameters

#### ParallelWebCrawler
- Implements parallel crawling using ForkJoinPool
- Custom RecursiveAction/RecursiveTask for concurrent processing
- Thread-safe data structures (ConcurrentHashMap, ConcurrentSkipListSet)
- Respects max depth and timeout constraints

#### WordCounts
- Functional programming approach using Java Streams
- Sorts word counts by frequency, length, and alphabetically
- Returns top N most popular words

#### Profiler
- Dynamic proxy-based method interception
- Tracks execution time for @Profiled methods
- Thread-safe profiling state management
- Outputs profiling data to file or stdout

## How to Run

### Prerequisites
- Java JDK 11 or higher
- Maven 3.6.3 or higher
- IntelliJ IDEA (recommended)

### Build the Project
```bash
mvn clean install
```

### Run Tests
```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=WebCrawlerTest
mvn test -Dtest=ParallelWebCrawlerTest
```

### Run the Crawler
```bash
# Build package
mvn package

# Run with sample configuration
java -classpath target/udacity-webcrawler-1.0.jar \
    com.udacity.webcrawler.main.WebCrawlerMain \
    src/main/config/sample_config.json
```

## Configuration

### JSON Configuration Example
```json
{
  "startPages": ["http://example.com"],
  "ignoredUrls": ["http://example\\.com/.*"],
  "ignoredWords": ["^.{1,3}$"],
  "parallelism": 4,
  "implementationOverride": "",
  "maxDepth": 10,
  "timeoutSeconds": 7,
  "popularWordCount": 3,
  "profileOutputPath": "profileData.txt",
  "resultPath": "crawlResults.json"
}
```

### Configuration Parameters
- **startPages**: URLs where crawl begins
- **ignoredUrls**: Regex patterns for URLs to skip
- **ignoredWords**: Regex patterns for words to exclude
- **parallelism**: Thread count (1 = sequential, -1 = auto)
- **maxDepth**: Maximum link depth to follow
- **timeoutSeconds**: Maximum crawl duration
- **popularWordCount**: Number of top words to return
- **profileOutputPath**: Profiler output location
- **resultPath**: Crawl results output location

## Performance Improvements

### Benchmark Results
- **Sequential Crawler**: Single-threaded baseline
- **Parallel Crawler**: Multi-threaded with ForkJoinPool
- **Throughput Increase**: Processes 3-4x more pages in same time
- **Scalability**: Performance scales with CPU cores

### Optimization Techniques
- Concurrent data structures for thread safety
- Atomic operations for duplicate checking
- Stream API for functional word processing
- ForkJoin framework for optimal task distribution

## Learning Outcomes
- Implemented concurrent programming using ForkJoinPool
- Applied thread-safe data structures and atomic operations
- Developed dynamic proxy-based profiling system
- Used Jackson for JSON serialization/deserialization
- Practiced functional programming with Java Streams
- Optimized performance through parallelization
- Applied design patterns in real-world scenario

## Starter Code Attribution
This project was developed using starter code provided by Udacity as part of the Advanced Java Programming Techniques course. The starter template included the base architecture, sequential implementation, and testing framework. All parallel implementation, profiling system, and optimization logic were developed as part of this project.

Original starter repository: https://github.com/udacity/nd079-c2-advanced-java-programming-techniques-projectstarter

## Documentation
Complete project documentation with step-by-step implementation guide and screenshots is available in:
- `documentation/Parallel Web Crawler Project Documentation.docx`

## Author
Bhavika Vunnam  
B.Tech Computer Science Engineering  
Udacity Java Developer Nanodegree

## Acknowledgments
Built with:
- [JSoup](https://jsoup.org/) - HTML parsing
- [Jackson](https://github.com/FasterXML/jackson) - JSON processing
- [Guice](https://github.com/google/guice/) - Dependency injection
- [JUnit 5](https://junit.org/junit5/) - Testing framework
- [Maven](https://maven.apache.org/) - Build management
