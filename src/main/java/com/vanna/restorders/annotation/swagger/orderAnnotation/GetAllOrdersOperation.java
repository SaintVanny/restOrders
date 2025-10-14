package com.vanna.restorders.annotation.swagger.orderAnnotation;

import com.vanna.restorders.dto.ErrorResponse;
import com.vanna.restorders.dto.orders.OrderResponse;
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
 * Composite annotation for get all orders endpoint documentation (ADMIN only).
 *
 * Combines:
 * - Operation description for retrieving all orders in the system
 * - Success response with array of all orders (HTTP 200)
 * - Unauthorized error response (HTTP 401)
 *
 * Note: This endpoint requires ADMIN role. Access control is enforced via @PreAuthorize.
 *
 * @see com.vanna.restorders.controller.OrderController#getAllOrders
 */
@Target(ElementType.METHOD)  // Applied to controller methods
@Retention(RetentionPolicy.RUNTIME)  // Available at runtime for Swagger
@Operation(
        summary = "Get all orders (ADMIN only)",  // Title indicating admin requirement
        description = "Returns all orders in the system. Requires ADMIN role"  // Detailed description
)
@ApiResponses(value = {
        // Success: array of all orders (admin can see everything)
        @ApiResponse(
                responseCode = "200",
                description = "All orders retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(  // Array response type
                                schema = @Schema(implementation = OrderResponse.class)
                        )
                )
        ),
        // Error: user lacks ADMIN role or not authenticated
        @ApiResponse(
                responseCode = "401",
                description = "Unauthorized",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)
                )
        )
})
public @interface GetAllOrdersOperation {
    // Marker annotation - role enforcement handled by @PreAuthorize on method
}
