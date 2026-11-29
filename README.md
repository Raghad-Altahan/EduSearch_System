# EduSearch System

**An academic software engineering project exploring the design and prototyping of a search engine.**

![Java](https://img.shields.io/badge/Java-Programming-orange)
![UML](https://img.shields.io/badge/UML-System%20Modeling-blue)
![REST](https://img.shields.io/badge/API-JAX--RS-green)
![Status](https://img.shields.io/badge/Status-Academic%20Prototype-lightgrey)

## Overview

EduSearch System was developed as a team project in the Software Engineering laboratory at HAW Hamburg. The project explores how a modular search engine can be specified, modeled and prototyped using object-oriented design and Java.

The repository documents the progression from requirements engineering and use-case analysis to domain modeling, UML class design, design-pattern demonstrations and REST API prototypes. It is not a complete or production-ready search engine.

## Project scope

The target system is designed to support:

- Keyword-based search for guest and registered users, with relevance-ranked results and clickable source URLs.
- Web crawling, content extraction, indexing and query processing.
- User authentication, account customization, bookmarks and inappropriate-content reporting.
- Administrative management of crawling schedules, indexing and user access.

Earlier use cases also explore autocomplete, voice input, trending searches and result categories. These are design proposals, not implemented features. The initial use cases require login, whereas the later SRS explicitly permits guest searches; the latter is used here as the target scope.

## System architecture

The [Domain Model](docs/design/domain-model.pdf) is the primary reference for the intended system architecture. It describes the core domain concepts, their responsibilities, associations and attributes, and illustrates how the components interact.

- **Search and presentation:** `QueryProcessor` retrieves relevant indexed content, while `HomepageMaker` formats the results for `SearchResultList`.
- **Crawling and indexing:** `Crawler` retrieves web content and updates `IndexDatabase` according to the crawling schedule.
- **Authentication and user management:** `Controller`, `LoginChecker`, `UserDatabase` and `UserCustomizations` coordinate access and account preferences.
- **Administration:** `SystemSettings` represents crawling schedules, indexing settings and user access management.

[View the Domain Model (PDF)](docs/design/domain-model.pdf)

These components describe the intended design, not an integrated running application.

### UML class diagram

[![EduSearch UML class diagram](docs/design/classdiagram.jpeg)](docs/design/classdiagram.jpeg)

## Design patterns and implementation status

| Pattern | Application | Status |
| --- | --- | --- |
| Observer | `SearchInputHandler` notifies registered `SearchObserver` instances; `QueryProcessor` reacts to search input | Java console demonstration; search is simulated |
| Singleton | `singletonIndexDatabase` provides one lazily initialized shared instance using double-checked locking and `volatile` | Java demonstration; no real index storage or search |
| Strategy | `AuthenticationStrategy` with password, OAuth and two-factor variants | UML design only; separate payment strategy exercise demonstrates the pattern |
| Singleton | `Controller` exposes a shared instance for REST resources | In-memory API prototype |
| Composite | Hierarchical product catalog with groups and leaf items | Separate e-commerce exercise, not part of EduSearch |

## REST API prototype

The Java REST resources use JAX-RS (`javax.ws.rs`) and a shared in-memory `Controller`.

| Method | Resource path | Behavior |
| --- | --- | --- |
| GET | `/users` | Returns a JSON list of user strings |
| POST | `/users` | Adds a user string from a plain-text request body |
| GET | `/crawler/status` | Returns the current crawler status as plain text |
| PUT | `/crawler/control` | Replaces the stored crawler status with the supplied plain-text command |

The crawler starts with status `STOPPED`. The control endpoint changes a string; it does not start a real web crawler. User data is not persisted, and authentication, authorization and command validation are not implemented in these resources.

### API demonstrations

The laboratory screenshots document manual Postman requests, including successful user-list retrieval and crawler status/control requests. They are historical evidence rather than an automated test suite.

- [GET users](docs/screenshots/get_users.png)
- [POST user](docs/screenshots/post.png)
- [PUT crawler control](docs/screenshots/put.png)
- [GET crawler status](docs/screenshots/get.png)

## Documentation

| Document | Description |
| --- | --- |
| [Requirements Engineering](docs/requirements/requirements-engineering.pdf) | Initial requirements, UML use-case diagram and 11 textual use cases |
| [Software Requirements Specification](docs/requirements/software-requirements-specification.pdf) | IEEE 830-based specification, 16 functional requirements, MoSCoW priorities and traceability matrix |
| [Domain Model](docs/design/domain-model.pdf) | Domain concepts, responsibilities, associations and attributes |
| [UML Class Diagram](docs/design/classdiagram.jpeg) | Object-oriented design and proposed design-pattern integration |

The SRS specifies quality targets including an average response time below eight seconds, at least 100 concurrent users and at least 99% availability. These are requirements, not measured performance results.

## Repository structure

```text
EduSearch_System/
├── README.md
├── .gitignore
├── docs/
│   ├── requirements/
│   │   ├── requirements-engineering.pdf
│   │   └── software-requirements-specification.pdf
│   ├── design/
│   │   ├── domain-model.pdf
│   │   └── classdiagram.jpeg
│   └── screenshots/
├── src/
│   ├── observer/
│   ├── singleton/
│   └── rest-api/
│       ├── logic/Controller.java
│       └── rest/
│           ├── UsersResource.java
│           └── CrawlerResource.java
└── exercises/                 # Optional standalone coursework
    ├── composite/
    └── strategy/
```

## Running the standalone demos

A Java Development Kit (JDK) is required. Run the following commands from the repository root, assuming the original Java files are placed directly in the indicated folders.

**Observer pattern**

```bash
javac -d out/observer src/observer/*.java
java -cp out/observer de.haw.hamburg.sel.lab2_search.DemoSearch
```

The demo submits search input from registered and guest users, then removes the observer to illustrate the subscription lifecycle.

**Singleton pattern**

```bash
javac -d out/singleton src/singleton/*.java
java -cp out/singleton queryProcessor
```

The demo creates two query processors with different requested index paths and shows that both use the same singleton instance.

The REST resources require a compatible JAX-RS runtime, resource registration and a server configuration. The supplied EduSearch source files do not constitute a standalone deployable server. The separate laboratory reference examples use Jersey and Grizzly.

## Limitations and future work

- Implement actual crawling, content parsing, index storage and ranked retrieval.
- Integrate the independent Java prototypes into a single application.
- Implement secure authentication, authorization, input validation and persistent user management.
- Add a web interface, reproducible build configuration and automated tests.
- Validate the non-functional requirements through usability, load and reliability testing.
- Reconcile the original use cases and traceability matrix with the final requirements.

## Academic context and credits

Software Engineering laboratory coursework, HAW Hamburg, 2025–2026. Developed collaboratively by the student project team. The e-commerce exercises and REST reference materials are separate laboratory activities and may contain course-provided starter code. This repository documents academic work and does not represent an official HAW Hamburg service.
