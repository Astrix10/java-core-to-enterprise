# Internal Working — REST and SOAP Services

## Jakarta REST request flow
The runtime matches the request URI and HTTP method to a resource method. Request filters may inspect or reject the request. Entity providers decode the request body into Java values. The resource invokes application logic. Exception mappers and response filters can translate errors and apply cross-cutting response policy. Message body writers encode the result according to negotiated media type.

## Provider boundaries
MessageBodyReader/Writer implement representation conversion. ExceptionMapper provides centralized exception-to-HTTP mapping. Filters and interceptors operate at defined stages. Provider selection depends on media type, Java type, annotations and runtime rules; do not rely on registration order unless the API specifies it.

## HTTP connection and retry semantics
The client and service communicate through a network that can fail before, during or after server processing. A client timeout does not prove the server rolled back. The server may have completed the operation while the response was lost. Idempotency keys and durable command outcomes close this ambiguity for sensitive non-idempotent operations.

## SOAP processing
A SOAP runtime parses the XML Envelope, processes targeted Header blocks, dispatches the Body operation according to the service binding and maps application results or exceptions to response messages/Faults. WSDL and schema drive client generation, endpoint metadata and validation. The exact dispatch/runtime implementation varies by provider.

## XML processing risk
XML parsers can resolve external entities or external DTDs if insecurely configured. This may disclose local files, access internal services or consume resources. Disable external entity/DTD processing when not required, limit document sizes and validate accepted schemas.

## Contract boundary
HTTP status, headers and payload shape are observable API behaviour. In SOAP, WSDL/XSD, action and fault details form a contract. Treat both as versioned interfaces; do not let internal persistence classes define public contracts accidentally.
