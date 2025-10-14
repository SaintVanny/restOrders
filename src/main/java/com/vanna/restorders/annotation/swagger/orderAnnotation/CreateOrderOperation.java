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

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Create new order",
        description = "Creates a new order for the authenticated user"
)
@ApiResponses(value = {
        @ApiResponse(
                responseCode = "201",
                description = "Order created successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = OrderResponse.class)
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid input data",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class)
                )
        )
})
public @interface CreateOrderOperation {
}
