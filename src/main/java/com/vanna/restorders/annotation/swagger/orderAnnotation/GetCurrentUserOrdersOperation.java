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
 * Composite annotation for get current user orders endpoint documentation.
 *
 * Combines:
 * - Operation description for retrieving user's own orders
 * - Success response with array of orders (HTTP 200)
 * - Unauthorized error response (HTTP 401)
 *
 * Note: Returns only orders belonging to the authenticated user.
 *
 * @see com.vanna.restorders.controller.OrderController#getCurrentUserOrders
 */
@Target(ElementType.METHOD)  // Method-level annotation
@Retention(RetentionPolicy.RUNTIME)  // Processed at runtime by Swagger
@Operation(
        summary = "Get current user orders",  // Swagger UI title
        description = "Returns all orders belonging to the authenticated user"  // Full description
)
@ApiResponses(value = {
        // Success: array of user's orders
        @ApiResponse(
                responseCode = "200",
                description = "Orders retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(  // Special annotation for array responses
                                schema = @Schema(implementation = OrderResponse.class)
                        )
                )
        ),
        // Error: user not authenticated
        @ApiResponse(
                responseCode = "401",
                description = "Unauthorized",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)
                )
        )
})
public @interface GetCurrentUserOrdersOperation {
    // No custom fields - pure documentation annotation
}
