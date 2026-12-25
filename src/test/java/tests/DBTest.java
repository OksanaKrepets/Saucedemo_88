package tests;

import db.DBQueries;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.assertj.core.api.Assertions.assertThat;
import static db.DBTestData.*;

@Epic("База данных")
@Feature("Выборка из БД")
public class DBTest {
    private final DBQueries db = new DBQueries();

    @Test
    @DisplayName("Поиск исполнителя по ID")
    @Tag("db")
    public void checkArtistName() throws SQLException {
        assertThat(db.getArtistName(ARTIST_ID))
                .as("Имя исполнителя не соответствует ожидаемому")
                .isEqualTo(ARTIST_NAME);
    }

    @Test
    @DisplayName("Проверка количества жанров в БД")
    @Tag("db")
    public void checkGenreCount() throws SQLException {
        assertThat(db.getGenreCount())
                .as("Количество жанров не соответствует ожидаемому")
                .isEqualTo(GENRE_COUNT);
    }

    @Test
    @DisplayName("Проверка альбомов исполнителя")
    @Tag("db")
    public void checkArtistAlbums() throws SQLException {
        assertThat(db.getAlbumTitles(ARTIST_NAME))
                .as("Список альбомов не соответствует ожидаемому")
                .isEqualTo(ARTIST_ALBUMS);
    }

    @Test
    @DisplayName("Проверка количества пользователей по стране")
    @Tag("db")
    public void checkCustomerCount() throws SQLException {
        assertThat(db.getCustomerCount(COUNTRY))
                .as("Количество пользователей не соответствует ожидаемому")
                .isEqualTo(COUNTRY_CUSTOMER_COUNT);
    }
}
