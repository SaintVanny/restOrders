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
 * Composite annotation for user registration endpoint documentation.
 * <p>
 * Combines:
 * - Operation description (Operation)
 * - All possible HTTP responses (ApiResponses)
 * - Data schemas for successful and error responses
 * <p>
 * Usage: Instead of 10+ lines of Swagger annotations, use a single line.
 *
 * @see com.vanna.restorders.controller.AuthController#register
 */
@Target(ElementType.METHOD)  // Annotation applies only to methods
@Retention(RetentionPolicy.RUNTIME)  // Annotation available at runtime for Swagger
@Operation(
        summary = "Register new user",  // Brief description for Swagger UI
        description = "Creates new user with USER role and returns JWT token"  // Detailed description
)
@ApiResponses(value = {
        // Success response: HTTP 201 (CREATED)
        @ApiResponse(
                responseCode = "201",
                description = "User registered successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = AuthResponse.class)  // Swagger generates schema from class
                )
        ),
        // Error response: HTTP 400 (BAD REQUEST)
        @ApiResponse(
                responseCode = "400",
                description = "Invalid input or username already exists",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Error schema
                )
        )
})
public @interface RegisterUserOperation {
    // Empty body - this is a marker annotation, all logic is in meta-annotations above
}