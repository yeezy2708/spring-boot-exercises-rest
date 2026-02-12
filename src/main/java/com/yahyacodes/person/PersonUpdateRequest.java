package com.yahyacodes.person;

public record PersonUpdateRequest(
        String name,
        Integer age,
        String email
) {
}
