package com.vanna.restorders.annotation.swagger.authAnnotation;

import com.vanna.restorders.dto.ErrorResponse;
import com.vanna.restorders.dto.users.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Composite annotation for get current user profile endpoint documentation.
 *
 * Combines:
 * - Operation description for authenticated user profile retrieval
 * - Security requirement (JWT Bearer token)
 * - Success response with user data
 * - Unauthorized error response
 *
 * Note: This endpoint requires authentication via JWT token in Authorization header.
 *
 * @see com.vanna.restorders.controller.AuthController#getCurrentUser
 */
@Target(ElementType.METHOD)  // Applied to controller methods
@Retention(RetentionPolicy.RUNTIME)  // Processed by Swagger at runtime
@Operation(
        summary = "Get current user profile",  // Swagger UI title
        description = "Returns profile information of the authenticated user",  // Detailed info
        security = @SecurityRequirement(name = "bearerAuth")  // Requires JWT token (defined in OpenAPI config)
)
@ApiResponses(value = {
        // Success: user is authenticated and profile retrieved
        @ApiResponse(
                responseCode = "200",
                description = "User profile retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = UserResponse.class)  // User profile data structure
                )
        ),
        // Error: missing or invalid JWT token
        @ApiResponse(
                responseCode = "400",
                description = "Unauthorized - invalid or missing JWT token",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Error details
                )
        )
})
public @interface GetCurrentUserOperation {
    // No parameters needed - pure declarative annotation
}
