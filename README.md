# IoT Telemetry

A system that collects sensor readings, validates them and raises an alert when
something is out of the ordinary. It starts as a plain Java console application and
grows version by version until it receives data from a real ESP32 in the cloud.

**Current status:** v0.1 (completed), domain model with simulated sensors.

## Architecture
`Sensor` defines the common reading workflow. Temperature and humidity sensors implement `Alertable`; the light sensor does not. An `Esp32` collects readings from its sensors in their configured order.

```mermaid
classDiagram
    Esp32 "1" o-- "1..*" Sensor
    Sensor <|-- TemperatureSensor
    Sensor <|-- HumiditySensor
    Sensor <|-- LightSensor
    Alertable <|.. TemperatureSensor
    Alertable <|.. HumiditySensor
    Alertable ..> Reading
    Reading --> Unit
    Sensor ..> Reading
    Sensor --> Unit
    class Sensor{
        <<abstract>>
        +read() Reading
        #measure()* double
    }
    class Alertable{
        <<interface>>
        +isAlert(Reading reading) boolean
    }
    class Esp32{
      +readAll() Reading[]
    }
    class Reading{
        <<record>>
        +String sensorId
        +double value
        +Unit unit
        +long timestampMillis
    }
    class Unit{
        <<enumeration>>
        CELSIUS
        PERCENT
        LUX
    }
```

## Build and run

### Requirements

- **JDK 21 or later** (`java` and `javac` on your PATH). The project uses `Math.clamp`, available since Java 21.
- No external dependencies or build tools are required.

From the repository root, verify your Java installation:

```sh
java -version
javac -version
```

Compile and run:

```sh
mkdir -p out
javac -d out src/telemetry/*.java
java -cp out telemetry.Main
```

On Windows PowerShell, use the following compilation command instead:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem src/telemetry/*.java).FullName
java -cp out telemetry.Main
```

## Design decisions

### Why is `Sensor.read()` final?

All sensors must follow the same workflow: obtain a measurement, validate that it is finite and within the configured range, and create a `Reading` with the sensor ID, unit and current timestamp. Subclasses customize measurement through `measure()` without overriding this validation workflow.

### Why does `isAlert()` ignore `sensorId`?

Alert evaluation depends on the reading's value and unit, not on its origin. A compatible reading from any sensor can be evaluated. A mismatched unit is rejected, and an alert is triggered only when the value strictly exceeds the threshold (35 °C for temperature, 80% for humidity). A value equal to the threshold does not trigger an alert.

### Why does `Esp32` copy the sensor array?

The constructor stores a shallow copy, and `getSensors()` returns another shallow copy. This prevents callers from replacing or reordering the board's sensors through the original or returned array, preserving the validated configuration and unique sensor IDs. The individual `Sensor` objects are not copied.

## Sample output

Example from a real run with JDK 25 (simulated readings are random and will vary):

```text
Readings from board: AA:BB:CC:DD:EE:FF

Run [1]

Sensor tmp-01 [kitchen], reading: [42.1 °C]
ALERT: Sensor tmp-01 at kitchen reading 42.1 °C
Sensor hdt-01 [elevator], reading: [45.0 %]
Sensor lgt-01 [greenhouse], reading: [321.2 lx]

Run [2]

Sensor tmp-01 [kitchen], reading: [38.0 °C]
ALERT: Sensor tmp-01 at kitchen reading 38.0 °C
Sensor hdt-01 [elevator], reading: [38.5 %]
Sensor lgt-01 [greenhouse], reading: [303.7 lx]

Run [3]

Sensor tmp-01 [kitchen], reading: [14.9 °C]
Sensor hdt-01 [elevator], reading: [43.4 %]
Sensor lgt-01 [greenhouse], reading: [167.6 lx]

Run [4]

Sensor tmp-01 [kitchen], reading: [24.6 °C]
Sensor hdt-01 [elevator], reading: [73.2 %]
Sensor lgt-01 [greenhouse], reading: [279.1 lx]

Run [5]

Sensor tmp-01 [kitchen], reading: [24.3 °C]
Sensor hdt-01 [elevator], reading: [37.7 %]
Sensor lgt-01 [greenhouse], reading: [309.1 lx]
```


## Roadmap
- [x] **v0.1** Domain model and simulated sensors
- [ ] **v0.2** Collections, streams, CSV files and JUnit tests
- [ ] **v0.3** REST API with Spring Boot
- [ ] **v0.4** Database persistence
- [ ] **v0.5** Docker and continuous integration
- [ ] **v0.6** Deployment to Oracle Cloud
- [ ] **v1.0** Real ESP32 and anomaly detection
