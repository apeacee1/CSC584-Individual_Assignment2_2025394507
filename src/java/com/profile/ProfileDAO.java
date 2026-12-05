package com.profile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    private static final String DB_URL ="jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String DB_USER = "app";
    private static final String DB_PASSWORD = "app";

        public Connection getConnection() throws SQLException {

            try {
                Class.forName("org.apache.derby.jdbc.ClientDriver");

            } catch (ClassNotFoundException e) {
                throw new SQLException(
                    "Derby JDBC Driver not found.", e);
            }

            return DriverManager.getConnection(
                DB_URL, DB_USER, DB_PASSWORD);
        }
    
    
        public boolean insertProfile(ProfileBean profile)
                throws SQLException {

            String sql = "INSERT INTO PROFILE "
                    + "(STUDENTID, NAME, PROGRAMME, EMAIL, "
                    + "HOBBIES, INTRODUCTION) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt =
                         conn.prepareStatement(sql)) {

                pstmt.setString(1, profile.getStudentID());
                pstmt.setString(2, profile.getName());
                pstmt.setString(3, profile.getProgramme());
                pstmt.setString(4, profile.getEmail());
                pstmt.setString(5, profile.getHobbies());
                pstmt.setString(6, profile.getIntroduction());

                return pstmt.executeUpdate() > 0;
            }
        }
    
        public List<ProfileBean> getAllProfiles() throws SQLException {

        List<ProfileBean> profiles = new ArrayList<>();

        String sql = "SELECT * FROM PROFILE ORDER BY NAME";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("STUDENTID"));
                profile.setName(rs.getString("NAME"));
                profile.setProgramme(rs.getString("PROGRAMME"));
                profile.setEmail(rs.getString("EMAIL"));
                profile.setHobbies(rs.getString("HOBBIES"));
                profile.setIntroduction(rs.getString("INTRODUCTION"));

                profiles.add(profile);
            }
        }

        return profiles;
    }
    

        public List<ProfileBean> searchProfiles(String keyword)
                throws SQLException {

            List<ProfileBean> profiles = new ArrayList<>();

            String sql = "SELECT * FROM PROFILE "
                    + "WHERE LOWER(STUDENTID) LIKE ? "
                    + "OR LOWER(NAME) LIKE ? "
                    + "ORDER BY NAME";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                String searchValue = "%" + keyword.trim().toLowerCase() + "%";

                pstmt.setString(1, searchValue);
                pstmt.setString(2, searchValue);

                try (ResultSet rs = pstmt.executeQuery()) {

                    while (rs.next()) {

                        ProfileBean profile = new ProfileBean();

                        profile.setStudentID(rs.getString("STUDENTID"));
                        profile.setName(rs.getString("NAME"));
                        profile.setProgramme(rs.getString("PROGRAMME"));
                        profile.setEmail(rs.getString("EMAIL"));
                        profile.setHobbies(rs.getString("HOBBIES"));
                        profile.setIntroduction(rs.getString("INTRODUCTION"));

                        profiles.add(profile);
                    }
                }
            }

            return profiles;
        }

        public ProfileBean getProfileByStudentID(String studentID)
                throws SQLException {

            String sql = "SELECT * FROM PROFILE WHERE STUDENTID = ?";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, studentID);

                try (ResultSet rs = pstmt.executeQuery()) {

                    if (rs.next()) {

                        ProfileBean profile = new ProfileBean();

                        profile.setStudentID(rs.getString("STUDENTID"));
                        profile.setName(rs.getString("NAME"));
                        profile.setProgramme(rs.getString("PROGRAMME"));
                        profile.setEmail(rs.getString("EMAIL"));
                        profile.setHobbies(rs.getString("HOBBIES"));
                        profile.setIntroduction(rs.getString("INTRODUCTION"));

                        return profile;
                    }
                }
            }

            return null;
        }

        public boolean updateProfile(ProfileBean profile)
                throws SQLException {

            String sql = "UPDATE PROFILE SET "
                    + "NAME = ?, "
                    + "PROGRAMME = ?, "
                    + "EMAIL = ?, "
                    + "HOBBIES = ?, "
                    + "INTRODUCTION = ? "
                    + "WHERE STUDENTID = ?";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, profile.getName());
                pstmt.setString(2, profile.getProgramme());
                pstmt.setString(3, profile.getEmail());
                pstmt.setString(4, profile.getHobbies());
                pstmt.setString(5, profile.getIntroduction());
                pstmt.setString(6, profile.getStudentID());

                return pstmt.executeUpdate() > 0;
            }
        }

        public boolean deleteProfile(String studentID)
                throws SQLException {

            String sql = "DELETE FROM PROFILE WHERE STUDENTID = ?";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, studentID);

                return pstmt.executeUpdate() > 0;
            }
        }

        public List<ProfileBean> filterProfiles(String filterBy,
                String keyword) throws SQLException {

            List<ProfileBean> profiles = new ArrayList<>();

            String column;

            if ("programme".equalsIgnoreCase(filterBy)) {
                column = "PROGRAMME";
            } else if ("hobbies".equalsIgnoreCase(filterBy)) {
                column = "HOBBIES";
            } else {
                return profiles;
            }

            String sql = "SELECT * FROM PROFILE WHERE LOWER("
                    + column + ") LIKE ? ORDER BY NAME";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                String filterValue = "%"
                        + keyword.trim().toLowerCase() + "%";

                pstmt.setString(1, filterValue);

                try (ResultSet rs = pstmt.executeQuery()) {

                    while (rs.next()) {

                        ProfileBean profile = new ProfileBean();

                        profile.setStudentID(rs.getString("STUDENTID"));
                        profile.setName(rs.getString("NAME"));
                        profile.setProgramme(rs.getString("PROGRAMME"));
                        profile.setEmail(rs.getString("EMAIL"));
                        profile.setHobbies(rs.getString("HOBBIES"));
                        profile.setIntroduction(rs.getString("INTRODUCTION"));

                        profiles.add(profile);
                    }
                }
            }

            return profiles;
        }

}