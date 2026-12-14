package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withAdminPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.password")

        );
    }

    public static User withLockedUserPermission() {
        return new User(
                PropertyReader.getProperty("saucedemo.locked"),
                PropertyReader.getProperty("saucedemo.password")

        );
    }

    public static User withInvalidLogin() {
        return new User(
                PropertyReader.getProperty("saucedemo.invalid"),
                PropertyReader.getProperty("saucedemo.password")

        );
    }

    public static User withNoLogin() {
        return new User(
                PropertyReader.getProperty("saucedemo.noLogin"),
                PropertyReader.getProperty("saucedemo.password")

        );
    }

    public static User withNoPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.locked"),
                PropertyReader.getProperty("saucedemo.noPassword")

        );
    }
}
