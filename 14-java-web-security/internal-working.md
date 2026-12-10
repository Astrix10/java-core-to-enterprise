# Internal Working — Java Web Security

## Session and cookie flow
After authentication, the server creates or rotates a session identifier. The browser stores it in a cookie and sends it on eligible requests. The identifier points to server-side state; possession of the identifier is sufficient to act as that session, so transport security, cookie scope, rotation and logout invalidation matter.

## CSRF validation
The application renders an unpredictable token associated with the user's session or request. A state-changing request must present the expected token through a protected form/header channel. The server compares expected and supplied token and rejects mismatches. SameSite and Origin validation can add defence-in-depth, but do not replace a complete policy.

## Parameterized SQL
The SQL command structure is sent separately from parameter values. JDBC binds those values with typed setters. The driver/database treats a bound string as data rather than parsing its contents as additional SQL syntax. Identifiers/keywords are structural and need an allowlist if they vary.

## Password verification
A password-hashing library derives a stored verifier using a unique random salt and an adaptive work factor. Verification derives a candidate using the same parameters and compares according to the library's safe verification API. Parameters should be versioned so hashes can be upgraded after successful authentication. Do not implement the primitive manually.

## Authorization decision
The request identity is authenticated, then policy checks action and target attributes (subject, object, operation and context). The data access path should enforce ownership/tenant predicates to avoid a check/use gap. Hiding a button in a view is not authorization.

## Output encoding
Encoding transforms data for a specific parser context so characters remain data rather than syntax. HTML encoding does not automatically protect JavaScript or URL contexts. A templating engine's default encoder must be understood rather than assumed.

## SSRF and network egress
A URL is resolved to addresses and may redirect. Validate the scheme, hostname and resolved address at connection time, revalidate redirect targets and constrain outbound routes at the network layer. A one-time string check does not prevent DNS rebinding.

## Security boundary
Every trust boundary needs an explicit validation/authorization/encoding or protocol control. Do not rely on a hidden form field, frontend validation, a signed-but-unvalidated token or private network location as a sole control.
