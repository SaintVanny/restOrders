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

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Get all users (ADMIN only)",
        description = "Returns list of all registered users. Requires ADMIN role"
)
@ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Users retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(
                                schema = @Schema(implementation = UserResponse.class)
                        )
                )
        ),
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
}
