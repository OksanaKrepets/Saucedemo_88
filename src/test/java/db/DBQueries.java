package db;

import io.qameta.allure.Step;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Запросы к базе данных
 */
public class DBQueries {
    private static final String ARTIST_NAME_BY_ID =
            "SELECT \"Name\" FROM public.\"Artist\" WHERE \"ArtistId\" = ?";
    private static final String GENRE_COUNT =
            "SELECT COUNT(*) FROM public.\"Genre\"";
    private static final String ALBUM_TITLES_BY_ARTIST =
            "SELECT al.\"Title\" FROM public.\"Album\" al "
                    + "JOIN public.\"Artist\" ar ON al.\"ArtistId\" = ar.\"ArtistId\" "
                    + "WHERE ar.\"Name\" = ? ORDER BY al.\"Title\"";
    private static final String CUSTOMER_COUNT_BY_COUNTRY =
            "SELECT COUNT(*) FROM public.\"Customer\" WHERE \"Country\" = ?";

    @Step("Получаем имя исполнителя по ID: {artistId}")
    public String getArtistName(int artistId) throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(ARTIST_NAME_BY_ID)) {
            statement.setInt(1, artistId);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return rs.getString("Name");
            }
            return null;
        }
    }

    @Step("Считаем количество жанров")
    public int getGenreCount() throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(GENRE_COUNT)) {
            ResultSet rs = statement.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    @Step("Получаем альбомы исполнителя: {artistName}")
    public List<String> getAlbumTitles(String artistName) throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(ALBUM_TITLES_BY_ARTIST)) {
            statement.setString(1, artistName);
            ResultSet rs = statement.executeQuery();
            List<String> titles = new ArrayList<>();
            while (rs.next()) {
                titles.add(rs.getString("Title"));
            }
            return titles;
        }
    }

    @Step("Считаем клиентов из страны: {country}")
    public int getCustomerCount(String country) throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(CUSTOMER_COUNT_BY_COUNTRY)) {
            statement.setString(1, country);
            ResultSet rs = statement.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }
}
