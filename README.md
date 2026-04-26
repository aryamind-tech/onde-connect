# onde-connect

Adapters and sinks that move events between Onde and existing systems.
Apache 2.0 — connectors are integration code and must be free of viral
licence terms regardless of how the application that runs them is
licensed.

## The connector pattern

A connector is a long-running process (or embeddable library) that
implements one of two roles:

- **Adapter** — captures events from an external system and produces
  them onto an Onde producer chain. The adapter owns a checkpoint so it
  can resume after a restart without losing or duplicating events.
- **Sink** — consumes events from an Onde producer chain and writes them
  to an external system. The sink owns a consumer checkpoint on its own
  Onde chain so its progress is itself audit-trail visible.

Every connector implements the small `OndeConnector` lifecycle interface
in [`connect-core`](connect-core/) — `start()`, `stop()`, `name()`, and
nothing else. There is deliberately no plugin framework, no service
loader, no shared configuration model. Each connector is a normal Java
process that happens to share one interface.

## Modules

| Module                                                  | Role    | Source library                                   | Purpose                                                                  |
|---------------------------------------------------------|---------|--------------------------------------------------|--------------------------------------------------------------------------|
| [`connect-core`](connect-core/)                         | utility | —                                                | The `OndeConnector` lifecycle interface. Nothing else.                   |
| [`connect-postgres-cdc`](connect-postgres-cdc/)         | adapter | [Debezium embedded](https://debezium.io/) (ASL2) | Streams PostgreSQL logical-replication changes onto an Onde chain.       |
| [`connect-kafka-bridge`](connect-kafka-bridge/)         | adapter | `kafka-clients` (ASL2)                           | Bridges a Kafka topic onto an Onde chain (or vice versa).                |
| [`connect-s3-sink`](connect-s3-sink/)                   | sink    | AWS SDK for Java v2                              | Archives closed Onde segments to S3 per the T20 segment-tiering protocol. |

The three connector modules are **parallel siblings** — they do not
depend on each other and they do not share runtime code beyond the
`OndeConnector` interface. A deployment that only needs S3 archival
should depend on `connect-s3-sink` alone and never pull Debezium or
Kafka onto its classpath.

## Build

Requires JDK 21 and Maven 3.9+. Each connector depends on
`io.onde:onde-sdk-java` (Apache 2.0). Until that artifact is published to
Maven Central, install it from the sibling checkout:

```sh
# one-time, from the parent of this repo
( cd ../onde-sdk-java && mvn -B -ntp clean install -DskipTests )

# then, in this repo
mvn clean verify
```

Each module produces its own runnable jar under `target/`.

## License

Apache License 2.0 — see [`LICENSE.txt`](LICENSE.txt).
