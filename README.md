# extensible-api-demo

Demo on optionally disable `@RestController` bean(s) in `api` JAR using properties on `client-demo`:

```
com.example.api.RecruitmentController.disabled=true
com.example.api.LeadController.disabled=true
```

1. Build `api` JAR: `./mvnw clean package`
1. Build and run `client-demo`: `./mvnw clean spring-boot:run`