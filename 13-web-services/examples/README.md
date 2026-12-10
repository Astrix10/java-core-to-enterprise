# Web Services — REST and SOAP Lab

## REST example
- Source: rest/src/main/java/com/astrix/services/rest/EchoResource.java
- Application: rest/src/main/java/com/astrix/services/rest/RestApplication.java
- Build from the repository root: mvn --batch-mode -f 13-web-services/examples/rest/pom.xml clean verify.
- The WAR targets Jakarta RESTful Web Services 4.0. After deployment to a compatible runtime, the echo resource is mapped under /rest-api-lab/api/echo (context path depends on deployment).

## SOAP example
- Source: soap/src/main/java/com/astrix/services/soap/GreetingSoapEndpoint.java
- Request sample: soap/greeting-request.xml
- Build from the repository root: mvn --batch-mode -f 13-web-services/examples/soap/pom.xml clean verify.
- API target: Jakarta XML Web Services 4.0 and Jakarta Web Services Metadata annotations.
- Endpoint publication requires a compatible SOAP/JAX-WS implementation; not every Jakarta EE web profile runtime provides the SOAP implementation. This module validates the Java contract/API compile, not endpoint publication.

## Learning activities
1. Add an ExceptionMapper for a domain validation failure.
2. Return 201 and a Location header for a created resource.
3. Add request-size limits and validation constraints.
4. Design a durable idempotency-key store for a non-idempotent command.
5. Inspect a generated WSDL and trace request/response schema.
6. Add safe XML parser configuration to a service that accepts arbitrary XML.

A compatible runtime is required to publish endpoints.
