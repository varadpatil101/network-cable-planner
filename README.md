# Network Cable Planner

Spring Boot + Thymeleaf visualizer for minimum spanning trees using Kruskal's and Prim's algorithms.

## Start locally

1. Start MySQL. The application creates the `network_planner` schema automatically using the credentials in `src/main/resources/application.properties` (`root` / `root`).
2. Run `mvn spring-boot:run`.
3. Open `http://localhost:8080`, register an account, then build and save a graph.

## Package layout

* `app` — Spring Security configuration
* `controller` — page and JSON API endpoints
* `dto` — request/response transport objects
* `entity` — JPA entities for users and their single saved graph
* `mapper` — JSON graph serialization
* `model` — graph and algorithm result models
* `repository` — Spring Data repositories
* `service` — persistence, Kruskal/Prim, and Union-Find

The browser supplies deterministic tie-breaking by edge endpoints, handles the interactive step animation, reports a forest for disconnected manual graphs, and prevents duplicate manual edges.
