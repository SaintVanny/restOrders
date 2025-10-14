package com.vanna.restorders.annotation.swagger.userAnnotation;

import com.vanna.restorders.dto.ErrorResponse;
import com.vanna.restorders.dto.users.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Composite annotation for get all users endpoint documentation (ADMIN only).
 *
 * Combines:
 * - Operation description for retrieving all registered users
 * - Success response with array of users (HTTP 200)
 * - Unauthorized error response (HTTP 400)
 *
 * Note: This endpoint requires ADMIN role. Enforced by @PreAuthorize annotation.
 *
 * @see com.vanna.restorders.controller.UserController#getAllUsers
 */
@Target(ElementType.METHOD)  // Method-level annotation
@Retention(RetentionPolicy.RUNTIME)  // Available at runtime for Swagger
@Operation(
        summary = "Get all users (ADMIN only)",  // Swagger UI title
        description = "Returns list of all registered users. Requires ADMIN role"  // Full description
)
@ApiResponses(value = {
        // Success: array of all users in the system
        @ApiResponse(
                responseCode = "200",
                description = "Users retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(  // Array response
                                schema = @Schema(implementation = UserResponse.class)
                        )
                )
        ),
        // Error: user lacks ADMIN role
        @ApiResponse(
                responseCode = "400",
                description = "Unauthorized",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)
                )
        )
})
public @interface GetAllUsersOperation {
    // Pure documentation - role check via @PreAuthorize
}
