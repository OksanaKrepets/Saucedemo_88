package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum LoginError {
    LOCKED_USER("Epic sadface: Sorry, this user has been locked out."),
    INVALID_LOGIN("Epic sadface: Username and password do not match any user in this service"),
    EMPTY_PASSWORD("Epic sadface: Password is required"),
    EMPTY_LOGIN("Epic sadface: Username is required");

    private final String errorMessage;
}
