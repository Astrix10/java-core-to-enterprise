package com.astrix.services.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Activates the Jakarta REST application under the /api path.
 */
@ApplicationPath("/api")
public class RestApplication extends Application {
}
