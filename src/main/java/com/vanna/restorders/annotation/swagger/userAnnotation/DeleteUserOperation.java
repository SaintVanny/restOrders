package com.vanna.restorders.annotation.swagger.userAnnotation;

import com.vanna.restorders.annotation.swagger.common.ApiForbidden;
import com.vanna.restorders.annotation.swagger.common.ApiNotFound;
import com.vanna.restorders.annotation.swagger.common.ApiUnauthorized;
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

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Delete user (ADMIN only)",
        description = "Deletes a user by ID. Requires ADMIN role"
)
@ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "User deleted successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = MessageResponse.class)
                )
        )
})
@ApiUnauthorized
@ApiForbidden
@ApiNotFound
public @interface DeleteUserOperation {
}
