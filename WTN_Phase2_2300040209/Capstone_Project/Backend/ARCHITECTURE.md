# Student Management System - Architecture

```mermaid
flowchart TB
    U[User] --> F[React Vite Frontend<br/>Port 5173]
    F --> G[API Gateway<br/>Port 8090]

    G --> A[Auth Service<br/>8086]
    G --> S[Student Service<br/>8081]
    G --> C[Course Service<br/>8083]
    G --> FC[Faculty Service<br/>8082]
    G --> AT[Attendance Service<br/>8084]
    G --> R[Result Service<br/>8085]

    E[Eureka Discovery Server<br/>8761] --- G
    E --- A
    E --- S
    E --- C
    E --- FC
    E --- AT
    E --- R
    E --- N[Notification Service<br/>8087]

    A --> DB1[(Auth MySQL)]
    S --> DB2[(Student MySQL)]
    C --> DB3[(Course MySQL)]
    FC --> DB4[(Faculty MySQL)]
    AT --> DB5[(Attendance MySQL)]
    R --> DB6[(Result MySQL)]

    C --> K[Apache Kafka<br/>Port 9092]
    K --> N
