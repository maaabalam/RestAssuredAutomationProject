# DummyJSON API Automation Framework

A Java API automation framework using RestAssured and TestNG to validate DummyJSON endpoints.

## Technologies

- Java 17
- Maven
- RestAssured 6.0.1
- TestNG 7.12.0
- Jackson
- ExtentReports 5.1.2
- Eclipse IDE

## Project Structure

```text
src/
├── main/
│   └── java/com/api/
│       ├── base/              # Shared REST configuration
│       ├── functionalities/   # API service methods
│       ├── models/
│       │   ├── request/       # Request POJOs
│       │   └── response/      # Response POJOs
│       └── utility/           # Filters and report setup
└── test/
    └── java/com/api/
        ├── listners/         # TestNG listeners
        └── tests/            # TestNG test classes
```

## API Coverage

The suite covers positive and negative scenarios for:

- Authentication and authorization
- Products
- Carts
- Recipes
- Users
- Posts
- Comments

Test classes are registered in `testng.xml`.

## Prerequisites

- JDK 17 or later
- Maven
- Eclipse IDE with Maven and TestNG support
- Internet access for `https://dummyjson.com`

Verify the Java installation:

```powershell
java -version
```

## Setup

1. Import the project into Eclipse as an existing Maven project.
2. Update Maven dependencies:

```text
Right-click project > Maven > Update Project
```
3. Allow Eclipse to resolve the Maven dependencies.

## Run the Test Suite

Run the complete suite through Maven:

```powershell
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```

Run with Eclipse:

```text
Right-click testng.xml > Run As > TestNG Suite
```

To run a specific test class:

```text
Right-click the test class > Run As > TestNG Test
```

## Reports

The framework generates an ExtentReport after the TestNG suite finishes.

- Extent report: `Reports/ExtentReport.html`
- Maven/TestNG output: `test-output/`

Open `Reports/ExtentReport.html` in a browser to view:

- Passed and failed test cases
- Request method and URI
- Request headers and body
- Response status code and headers
- Formatted JSON response bodies

## Framework Components

### BaseServiceConfig

Provides the common DummyJSON base URI and shared GET/POST operations. It also registers the RestAssured response filter.

### Service Classes

Each API domain has a dedicated service class under `com.api.functionalities`, such as:

- `AuthServices`
- `Products`
- `CartServices`
- `RecipeServices`
- `UserServices`
- `PostServices`
- `CommentServices`

### POJO Models

Request and response payloads are represented with Java POJOs under `com.api.models`.

### Filter and Reporting

`FilterManager` logs request and response details through RestAssured filters. `ExtentReportListner` creates one Extent test for each TestNG test and publishes pass/fail/skipped results.

## Test Conventions

- Test names begin with `verify`
- TestNG assertions validate status codes and response fields
- Negative scenarios cover invalid IDs, missing matches, invalid credentials, and invalid tokens
- Response JSON is validated through POJOs or RestAssured JSONPath

## Example: Add a New API Test

1. Add service methods in `src/main/java/com/api/functionalities/`.
2. Create request or response POJOs under `src/main/java/com/api/models/` when typed payloads are needed.
3. Create or update a TestNG test class under `src/test/java/com/api/tests/`.
4. Register the test class in `testng.xml`.

## Notes

DummyJSON is an external public service. Test failures caused by network outages, Cloudflare responses, rate limiting, or server maintenance are environment-dependent and must be distinguished from framework assertions.
