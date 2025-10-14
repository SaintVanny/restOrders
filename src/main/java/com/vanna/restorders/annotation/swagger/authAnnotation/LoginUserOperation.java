package com.vanna.restorders.annotation.swagger.authAnnotation;

import com.vanna.restorders.dto.ErrorResponse;
import com.vanna.restorders.dto.users.AuthResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Composite annotation for user login endpoint documentation.
 *
 * Combines:
 * - Operation description for authentication process
 * - Success response with JWT token
 * - Error response for invalid credentials
 *
 * Usage: Replaces verbose Swagger annotations with a single declarative annotation.
 *
 * @see com.vanna.restorders.controller.AuthController#login
 */
@Target(ElementType.METHOD)  // Method-level annotation
@Retention(RetentionPolicy.RUNTIME)  // Available at runtime for Swagger processing
@Operation(
        summary = "Login user",  // Short title for Swagger UI
        description = "Authenticates user and returns JWT token"  // Full description
)
@ApiResponses(value = {
        // Success case: valid credentials
        @ApiResponse(
                responseCode = "200",
                description = "Login successful",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = AuthResponse.class)  // Response contains JWT token
                )
        ),
        // Error case: invalid username or password
        @ApiResponse(
                responseCode = "400",
                description = "Invalid credentials",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Standard error format
                )
        )
})
public @interface LoginUserOperation {
    // Marker annotation - no fields needed
}
