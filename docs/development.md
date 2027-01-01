# Development guide

## Set up

You need JDK 21 or later and [Docker](https://docs.docker.com/get-started/get-docker/). The Maven wrapper downloads Maven.

```sh
./mvnw spring-boot:test-run
curl -H 'Content-Type: application/json' -d '{"name": "Ada"}' http://localhost:8080/greetings
```

## Checks

| Command | What it does |
| --- | --- |
| `./mvnw verify` | Everything CI runs. Needs Docker |
| `./mvnw spotless:apply` | Format |
| `./mvnw spring-boot:build-image` | Container image |

Before opening a pull request, run them all:

```sh
./mvnw verify
```

## Configuration

The service reads environment variables.

| Variable | Default | Meaning |
| --- | --- | --- |
| `SPRING_DATASOURCE_URL` | none | JDBC address, such as `jdbc:postgresql://host/db` |
| `SPRING_DATASOURCE_USERNAME` | none | Database user |
| `SPRING_DATASOURCE_PASSWORD` | none | Database password |
| `SERVER_PORT` | `8080` | Port to listen on |

## Layout

| Path | What it is |
| --- | --- |
| `src/main/java/com/example/myproject/` | The application, with one package per feature. Change `com.example` to a domain you own |
| `src/main/resources/db/migration/` | Schema changes, in order |
| `src/test/java/.../TestApplication.java` | Runs the API with a disposable PostgreSQL |

## Releases

Maintainers do not edit versions by hand. After each merge, [Release Please](https://github.com/googleapis/release-please) updates a release pull request with the next version and the [changelog](../CHANGELOG.md), from the titles of the merged pull requests. Merging that pull request creates the tag and the GitHub release.

GitHub does not start CI by itself on a pull request opened by a workflow. When the release pull request asks for it, review the changes and choose **Approve workflows to run**.

The release builds the container image with Spring Boot and pushes it to the GitHub Container Registry of the repository. It needs no configuration.
