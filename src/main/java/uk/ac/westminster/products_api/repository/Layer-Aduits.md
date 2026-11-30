## Layer audit

- **A — Pass:** No controller (`ProductController`, `CustomerController`, `HelloController`, `InfoController`) has a repository field or calls a repository directly.
- **B — Pass:** `ProductService` uses no HTTP classes (`ResponseEntity`, `HttpStatus`, or `org.springframework.http`).
- **C — Pass:** `ProductController` methods contain no business rules or `if` checks; each delegates in one line to `ProductService`.
- **D — Pass:** `ProductService` throws `ProductNotFoundException` and only the `@RestControllerAdvice` exception handler maps exceptions to HTTP status codes.
- **E — Pass:** `ProductService` depends on the `ProductRepository` interface rather than `InMemoryProductRepository`.
- **F — Pass:** Constructor injection is used across `ProductController` and `ProductService` with no `@Autowired` field injection or manual `new` instantiation of beans in `src/main/java`.
- **G — Pass:** All fields in `@RestController` and `@Service` beans are `final` collaborators, with no per-request mutable state stored on beans.