package com.vanna.restorders.annotation.swagger.orderAnnotation;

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
 * Composite annotation for delete order endpoint documentation.
 *
 * Combines:
 * - Operation description for order deletion
 * - Success response with confirmation message (HTTP 200)
 * - Error response for authorization or validation failures (HTTP 400)
 *
 * Note: Users can delete their own orders. Admins can delete any order.
 * Authorization logic is implemented in the service layer.
 *
 * @see com.vanna.restorders.controller.OrderController#deleteOrder
 */
@Target(ElementType.METHOD)  // Applied to controller methods
@Retention(RetentionPolicy.RUNTIME)  // Available for Swagger processing
@Operation(
        summary = "Delete order",  // Brief Swagger UI title
        description = "Deletes an order. Users can delete their own orders, admins can delete any order"  // Full description
)
@ApiResponses(value = {
        // Success: order deleted and confirmation message returned
        @ApiResponse(
                responseCode = "200",
                description = "Order deleted successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = MessageResponse.class)  // Simple message response
                )
        ),
        // Error: user lacks permission or order not found
        @ApiResponse(
                responseCode = "400",
                description = "Invalid status value",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Error details
                )
        )
})
public @interface DeleteOrderOperation {
    // Marker annotation - authorization handled in service layer
}
