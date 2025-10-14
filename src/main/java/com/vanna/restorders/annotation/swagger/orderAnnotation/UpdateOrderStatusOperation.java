package com.vanna.restorders.annotation.swagger.orderAnnotation;

import com.vanna.restorders.dto.ErrorResponse;
import com.vanna.restorders.dto.orders.OrderResponse;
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
 * Composite annotation for update order status endpoint documentation (ADMIN only).
 *
 * Combines:
 * - Operation description for status update (e.g., CREATED -> IN_PROGRESS -> COMPLETED)
 * - Success response with updated order (HTTP 200)
 * - Error response for invalid status values (HTTP 400)
 *
 * Note: Only ADMIN can change order status. Enforced by @PreAuthorize annotation.
 *
 * @see com.vanna.restorders.controller.OrderController#updateOrderStatus
 */
@Target(ElementType.METHOD)  // Method-level annotation
@Retention(RetentionPolicy.RUNTIME)  // Runtime retention for Swagger
@Operation(
        summary = "Update order status (ADMIN only)",  // Swagger UI title
        description = "Updates the status of an order. Requires ADMIN role"  // Full description
)
@ApiResponses(value = {
        // Success: order status changed successfully
        @ApiResponse(
                responseCode = "200",
                description = "Order status updated successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = OrderResponse.class)  // Updated order data
                )
        ),
        // Error: invalid status enum value or validation failure
        @ApiResponse(
                responseCode = "400",
                description = "Invalid status value",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Error details
                )
        )
})
public @interface UpdateOrderStatusOperation {
    // Pure documentation annotation - no custom logic
}
