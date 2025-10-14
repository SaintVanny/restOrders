package com.vanna.restorders.annotation.swagger.userAnnotation;

import com.vanna.restorders.dto.ErrorResponse;
import com.vanna.restorders.dto.MessageResponse;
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
 * Composite annotation for delete user endpoint documentation (ADMIN only).
 *
 * Combines:
 * - Operation description for user deletion
 * - Success response with confirmation message (HTTP 200)
 * - Unauthorized error response (HTTP 400)
 *
 * Note: Only ADMIN can delete users. Enforced by @PreAuthorize annotation.
 *
 * @see com.vanna.restorders.controller.UserController#deleteUser
 */
@Target(ElementType.METHOD)  // Applied to controller methods
@Retention(RetentionPolicy.RUNTIME)  // Runtime retention for Swagger
@Operation(
        summary = "Delete user (ADMIN only)",  // Swagger UI title
        description = "Deletes a user by ID. Requires ADMIN role"  // Full description
)
@ApiResponses(value = {
        // Success: user deleted and confirmation returned
        @ApiResponse(
                responseCode = "200",
                description = "User deleted successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = MessageResponse.class)  // Simple message response
                )
        ),
        // Error: user lacks ADMIN role or user not found
        @ApiResponse(
                responseCode = "400",
                description = "Unauthorized",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Error details
                )
        )
})
public @interface DeleteUserOperation {
    // Marker annotation - authorization via @PreAuthorize
}
