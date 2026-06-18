package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> resultList = new ArrayList<>();
        try {
            String sql = Files.readString(Path.of("sql/find_max_projects_client.sql"));
            Connection connection = Database.getInstance().getConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    resultList.add(new MaxProjectCountClient(rs.getString("name"), rs.getInt("project_count")));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return resultList;
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        List<MaxSalaryWorker> resultList = new ArrayList<>();
        try {
            String sql = Files.readString(Path.of("sql/find_max_salary_worker.sql"));
            Connection connection = Database.getInstance().getConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    resultList.add(new MaxSalaryWorker(rs.getString("name"), rs.getInt("salary")));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return resultList;
    }

    public List<LongestProject> findLongestProject() {
        List<LongestProject> resultList = new ArrayList<>();
        try {
            String sql = Files.readString(Path.of("sql/find_longest_project.sql"));
            Connection connection = Database.getInstance().getConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    resultList.add(new LongestProject(rs.getString("name"), rs.getInt("month_count")));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return resultList;
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        List<YoungestEldestWorker> resultList = new ArrayList<>();
        try {
            String sql = Files.readString(Path.of("sql/find_youngest_eldest_workers.sql"));
            Connection connection = Database.getInstance().getConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    resultList.add(new YoungestEldestWorker(rs.getString("type"), rs.getString("name"), rs.getString("birthday")));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return resultList;
    }

    public List<ProjectPrice> printProjectPrices() {
        List<ProjectPrice> resultList = new ArrayList<>();
        try {
            String sql = Files.readString(Path.of("sql/print_project_prices.sql"));
            Connection connection = Database.getInstance().getConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    resultList.add(new ProjectPrice(rs.getString("name"), rs.getInt("price")));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return resultList;
    }

    public static void main(String[] args) {
        DatabaseQueryService queryService = new DatabaseQueryService();
        System.out.println("Max Projects Client:");
        queryService.findMaxProjectsClient().forEach(System.out::println);
        System.out.println("\nMax Salary Worker:");
        queryService.findMaxSalaryWorker().forEach(System.out::println);
        System.out.println("\nLongest Project:");
        queryService.findLongestProject().forEach(System.out::println);
        System.out.println("\nYoungest & Eldest Workers:");
        queryService.findYoungestEldestWorkers().forEach(System.out::println);
        System.out.println("\nProject Prices:");
        queryService.printProjectPrices().forEach(System.out::println);
    }
}