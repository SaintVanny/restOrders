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
 * Composite annotation for create order endpoint documentation.
 *
 * Combines:
 * - Operation description for order creation
 * - Success response with created order data (HTTP 201)
 * - Error response for validation failures (HTTP 400)
 *
 * Note: This endpoint requires authentication. Security requirement is defined at controller level.
 *
 * @see com.vanna.restorders.controller.OrderController#createOrder
 */
@Target(ElementType.METHOD)  // Applied to controller methods
@Retention(RetentionPolicy.RUNTIME)  // Available for Swagger at runtime
@Operation(
        summary = "Create new order",  // Brief title for Swagger UI
        description = "Creates a new order for the authenticated user"  // Detailed description
)
@ApiResponses(value = {
        // Success: order created and returned with 201 status
        @ApiResponse(
                responseCode = "201",
                description = "Order created successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = OrderResponse.class)  // Order data structure
                )
        ),
        // Error: invalid request body (validation failed)
        @ApiResponse(
                responseCode = "400",
                description = "Invalid input data",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)  // Error details
                )
        )
})
public @interface CreateOrderOperation {
    // Marker annotation - documentation defined in meta-annotations
}
