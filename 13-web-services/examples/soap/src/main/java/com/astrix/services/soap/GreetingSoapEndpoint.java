package com.astrix.services.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

/**
 * Small SOAP endpoint contract demonstration.
 *
 * <p>Publishing this endpoint requires a compatible Jakarta XML Web Services
 * implementation; these annotations alone do not start a SOAP server.</p>
 */
@WebService(
        serviceName = "GreetingService",
        portName = "GreetingPort",
        targetNamespace = "https://services.astrix.example/soap")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public class GreetingSoapEndpoint {

    /**
     * Returns a greeting for a validated name.
     *
     * @param name caller-supplied name
     * @return greeting text
     */
    @WebMethod(operationName = "greet")
    public String greet(@WebParam(name = "name") String name) {
        if (name == null || name.isBlank() || name.length() > 100) {
            throw new IllegalArgumentException("name must contain between 1 and 100 characters");
        }
        return "Hello, " + name.strip() + "!";
    }
}
