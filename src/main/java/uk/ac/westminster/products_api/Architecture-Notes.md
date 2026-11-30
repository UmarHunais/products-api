## Architecture rationale

### Name the architecture
The application uses a three-layer architecture inside `uk.ac.westminster.products_api`: `ProductController` handles HTTP endpoints, `ProductService` enforces business rules and throws `ProductNotFoundException`, and `InMemoryProductRepository` manages storage in `uk.ac.westminster.products_api.repository` behind the `ProductRepository` interface.

### Justify it with a quality
Because `ProductService` receives `ProductRepository` via constructor injection rather than instantiating `InMemoryProductRepository`, coupling between business rules and persistence is low, while cohesion remains high because each class has a single responsibility. Swapping storage implementations requires zero changes to `ProductService` or `ProductController`.

### Show the evidence
This layered separation is documented in the updated UML class diagram (`docs/diagrams/class-diagram.png`) and the `POST /products` sequence diagram (`docs/diagrams/post-sequence.png`), verified structurally in `ARCHITECTURE-NOTES.md`, and proven in `ProductServiceTest`, which isolates `ProductService` by injecting a Mockito `@Mock` of `ProductRepository`.

### State the trade-off
Storage is implemented in memory via `HashMap` inside `InMemoryProductRepository` to keep project scope focused on object-oriented design rather than database setup. The trade-off is that all product data is lost on restart and cannot scale across multiple server instances; moving to a relational database would require writing a new `ProductRepository` implementation.