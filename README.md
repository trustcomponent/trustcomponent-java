# TrustComponent SDK for Java and the JVM

The official SDK for the TrustComponent API: TrustCaptcha, TrustAnalytics, TrustMonitoring, Trust VAT Checker and the
platform API, in one package. Developed and hosted in the EU.

Requires Java 11 or newer; works from Kotlin, Groovy and Scala.

## Install

```xml
<dependency>
    <groupId>com.trustcomponent</groupId>
    <artifactId>trustcomponent-java</artifactId>
    <version>1.0.0</version>
</dependency>
```

Gradle: `implementation("com.trustcomponent:trustcomponent-java:1.0.0")`

## Check a TrustCaptcha result

The widget writes a verification token into your form. One call turns it into the result:

```java
TrustComponent tc = new TrustComponent("ak_…");
CaptchaVerificationResult result = tc.captcha().getVerificationResult(request.getParameter("tc-verification-token"));
if (result.getIsVerificationPassed()) { /* … */ }
```

Create the API key (`ak_…`) in the dashboard under the project's API keys, or under the agency's API keys to reach its client projects. The key decides which projects and modules the client can use.

## Every module

The client is `module → resource → operation`, with the same names in every language:

```java
UUID projectId = tc.platform().projects().getProjects(null, null).getContent().get(0).getId();
tc.analytics().websites().getWebsites(projectId, null, null);
tc.taxValidation().validations().createValidation(projectId, new TaxValidationValidationCreateParams().countryCode("DE").rawValue("DE811569869"));
tc.monitoring().monitors().pingHeartbeat(monitorId);
tc.platform().events().getEventsOfProject(projectId, null, null, null, null, null);
```

The full reference of every operation is at https://docs.trustcomponent.com.

## Configuration

```java
TrustComponent tc = TrustComponent.builder("ak_…")
        .timeout(Duration.ofSeconds(5)).maxRetries(1).integration("my-plugin/1.0")
        .build();
```

Options: `host`, `connectTimeout`, `timeout`, `proxy`, `maxRetries`, `deprecationWarnings`, `integration`, `logger`.

The SDK retries only what the API reserves for retries: `429` with `Retry-After`, `502`, `503`, `504` and a lost
connection (2 retries by default). When the API marks an operation as deprecated, it logs one warning per operation.

Every write (`POST`, `PUT`, `PATCH`, `DELETE`) carries an `Idempotency-Key`, a new one per call and the same one on each of
its retries, so a retry after a lost answer never creates or deletes twice; a repeated answer carries
`Idempotent-Replayed: true`. Pass your own key to make a call idempotent beyond one process, e.g. with your order number:
`createValidation(projectId, params, Map.of("Idempotency-Key", "order-4711"))`.
Every request names the SDK in `User-Agent` and `TrustComponent-Sdk`, together with the integration you set.

## Errors

Every error is the unchecked `com.trustcomponent.sdk.exception.TrustComponentException` carrying the HTTP status and the stable `code` of the API:
`InvalidRequestException`, `AuthenticationException`, `PermissionException`, `PaymentRequiredException`, `LockedException`, `NotFoundException`, `ConflictException`, `GoneException`, `RateLimitException`, `ServerException`, `ConnectionException`, `OperationRetiredException`, `VerificationTokenInvalidException`.
`ConnectionException` means no usable answer arrived (timeout, DNS, connection refused, TLS failure, or an answer that is not one of the API, e.g. the page of a proxy); the original exception is `getCause()`.

```java
try {
    tc.captcha().getVerificationResult(token);
} catch (NotFoundException e) {
    // e.getStatus(), e.getCode()
}
```

`OperationRetired` means the operation was switched off after its sunset: update the SDK.

## Support

The GitHub repository of this SDK is a read-only mirror of the released source, so pull requests and
issues are not processed there. For questions and bug reports, write to mail@trustcomponent.com or contact support
through https://www.trustcomponent.com.

## License

MIT
