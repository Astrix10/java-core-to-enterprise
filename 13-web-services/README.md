# Java Web Services — REST and SOAP

**Baseline:** Java 21 LTS. **REST API target:** Jakarta RESTful Web Services 4.0. **SOAP API:** Jakarta XML Web Services 4.0 where supported by the chosen runtime.

This chapter covers HTTP resource APIs and contract-based XML web services. It focuses on protocol semantics, interoperability, validation, error handling and security—not a particular application framework.

## Learning outcomes
- Explain resource-oriented REST and HTTP method semantics.
- Design URI resources, representations, status codes and error contracts.
- Implement a Jakarta REST endpoint and understand provider/exception mapping.
- Explain SOAP envelopes, WSDL, XML Schema, bindings and faults.
- Compare REST/JSON and SOAP/XML integration constraints.
- Add pagination, caching, versioning, idempotency and observability deliberately.

## Study sequence
1. Read [theory](theory.md) and [runtime internals](internal-working.md).
2. Review [protocol diagrams](diagrams/flow-diagrams.md).
3. Inspect the [REST/SOAP examples](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Version boundary
Jakarta RESTful Web Services 4.0 is part of the Jakarta EE 11 generation. Jakarta XML Web Services 4.0 is the Jakarta SOAP web-service API generation; its runtime support should be verified separately because not every server/profile includes every SOAP implementation.

## Completion checklist
- [ ] Choose HTTP methods and status codes according to semantics.
- [ ] Validate input and return stable error representations.
- [ ] Explain content negotiation and caching.
- [ ] Explain idempotency and retry behaviour.
- [ ] Describe SOAP envelope, WSDL, XSD and faults.
- [ ] Apply timeouts, authentication and authorization to service boundaries.
