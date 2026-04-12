lazy initialization
lazy init is an initialization technique for creating objects when needed
we use @Lazy annotation to show we want a bean to be lazy initialized
eager initialization - beans are created even when they are not needed,, to optimize this we use lazy initialization

Bean scopes
- is a bean created once and reused or is it created every time we need it,
  - singleton(defailt)-- once anD REUSED
  - PROTOTYPE-- everytime we need it 
  - request -- a bean exists only if there is a http request and is created evrytime theres a request, and destroyed after the request is completed
  - session -- a new bean instance is created for each http session
use @Scope('prototype')

BEAN LIFECYCLE
- a bean has different lifecycle,, it's created,dependecies injected,, ten finally destroyed
- we can hook on to the lifecycle of each of a bean and perform certain actions eg initializing resources or cleaning them up
- eg @PostConstruct,,when we add that annotation to a method we are telling sping do this after this bean is initialized,,,eg open database connections etc
- eg PreDestroy ,, ,,, do this before a bean is destroyed,,eg release rsoucres like database connections,threads etc

Entities
1 step to creating our domain models is creating entities
an entity is a class that represents a database table,each instance of the class represents a row in our database,,then we can work with java objects instead of writing row sequel

Builder design pattern,,, use @Builder annotation on the User entity class
var user = User.builder()
               .name("John")
               .password("password")
               .build()

Lombok for removing the boiler code,,,
-- generate getters and setters,
-- create the constructor
@AllArgsConstructor
@NoArgsConstructor

