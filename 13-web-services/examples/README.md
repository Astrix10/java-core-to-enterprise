# Web Services — REST and SOAP Lab

## REST example
- Source: [EchoResource.java](rest/src/main/java/com/astrix/services/rest/EchoResource.java)
- API target: Jakarta RESTful Web Services 4.0.
- The resource demonstrates path mapping, JSON request/response types and validation. It is intentionally stateless and has no database.

## SOAP example
- Source: [GreetingSoapEndpoint.java](soap/src/main/java/com/astrix/services/soap/GreetingSoapEndpoint.java)
- API target: Jakarta XML Web Services 4.0 and the Jakarta Web Services Metadata annotations.
- Endpoint publication requires a compatible SOAP/JAX-WS implementation. Do not assume every Jakarta EE web profile runtime provides the SOAP implementation.

## Learning activities
1. Add an ExceptionMapper for a domain validation failure.
2. Return 201 and a Location header for a created resource.
3. Add a request-size limit and validation constraints.
4. Design a durable idempotency-key store for a non-idempotent command.
5. Inspect a generated WSDL and trace its request/response schema.
6. Add safe XML parser configuration to a service that accepts arbitrary XML.

The Java examples can be compiled with Java 21 after adding the matching Jakarta APIs to the compile classpath. A compatible runtime is required to publish endpoints.
