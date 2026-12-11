# IoT Telemetry

A system that collects sensor readings, validates them and raises an alert when
something is out of the ordinary. It starts as a plain Java console application and
grows version by version until it receives data from a real ESP32 in the cloud.

**Current status:** v0.1 (in progress), domain model with simulated sensors.

## Roadmap
- [ ] **v0.1** Domain model and simulated sensors
- [ ] **v0.2** Collections, streams, CSV files and JUnit tests
- [ ] **v0.3** REST API with Spring Boot
- [ ] **v0.4** Database persistence
- [ ] **v0.5** Docker and continuous integration
- [ ] **v0.6** Deployment to Oracle Cloud
- [ ] **v1.0** Real ESP32 and anomaly detection
