package com.nhnacademy.jdbc.club.repository.impl;

import com.nhnacademy.jdbc.club.domain.ClubStudent;
import com.nhnacademy.jdbc.club.repository.ClubRegistrationRepository;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Slf4j
public class ClubRegistrationRepositoryImpl implements ClubRegistrationRepository {

    @Override
    public int save(Connection connection, String studentId, String clubId) {
        //todo#11 - 핵생 -> 클럽 등록, executeUpdate() 결과를 반환
        String sql = "insert into jdbc_club_registrations (student_id, club_id) values (?,?)";
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, studentId);
            statement.setString(2, clubId);
            int result = statement.executeUpdate();
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteByStudentIdAndClubId(Connection connection, String studentId, String clubId) {
        //todo#12 - 핵생 -> 클럽 탈퇴, executeUpdate() 결과를 반환
        String sql = "delete from jdbc_club_registrations where student_id = ? and club_id = ?";
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, studentId);
            statement.setString(2, clubId);
            int result = statement.executeUpdate();
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ClubStudent> findClubStudentsByStudentId(Connection connection, String studentId) {
        //todo#13 - 핵생 -> 클럽 등록, executeUpdate() 결과를 반환
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_club_registrations cr " +
                "inner join jdbc_students s on s.id = cr.student_id " +
                "inner join jdbc_club c on c.club_id = cr.club_id " +
                "where s.id = ?";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, studentId);
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //학생-클럽 리스트 조회 inner Join
    @Override
    public List<ClubStudent> findClubStudents(Connection connection) {
        //todo#21 - join
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_club_registrations cr " +
                "inner join jdbc_students s on s.id = cr.student_id " +
                "inner join jdbc_club c on c.club_id = cr.club_id " +
                "order by s.id asc, c.club_id asc";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //학생기준 클럽등록 현황
    @Override
    public List<ClubStudent> findClubStudents_left_join(Connection connection) {
        //todo#22 - left join
        /*
            select
                a.id as student_id,
                a.name as student_name,
                c.club_id,
                c.club_name
            from jdbc_students a
                left join jdbc_club_registrations b on a.id=b.student_id
                left join jdbc_club c on b.club_id=c.club_id
                order by a.id asc, b.club_id asc
        */
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "left join jdbc_club_registrations cr on s.id = cr.student_id " +
                "left join jdbc_club c on c.club_id = cr.club_id " +
                "order by s.id asc, c.club_id asc";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //클럽기준 학생등록 현황
    @Override
    public List<ClubStudent> findClubStudents_right_join(Connection connection) {
        //todo#23 - right join
        /*
            select
                a.id as student_id,
                a.name as student_name,
                c.club_id,
                c.club_name
            from jdbc_students a
                right join jdbc_club_registrations b on a.id=b.student_id
                right join jdbc_club c on b.club_id=c.club_id
                order by c.club_id asc,a.id asc
        */
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "right join jdbc_club_registrations cr on s.id = cr.student_id " +
                "right join jdbc_club c on c.club_id = cr.club_id " +
                "order by c.club_id asc, s.id asc";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //학생 + 클럽 모든 현황 (합집합)
    @Override
    public List<ClubStudent> findClubStudents_full_join(Connection connection) {
        //todo#24 - full join = left join union right join
        /* 정렬은 하지 않습니다. mysql full join을 지원하지 않습니다. 대신 left join + right join 결과를 union을 통해서 중복 제거한 합집합을 반환합니다.
        select
            a.id as student_id,
            a.name as student_name,
            c.club_id,
            c.club_name
        from jdbc_students a
        left join jdbc_club_registrations b on a.id=b.student_id
        left join jdbc_club c on b.club_id=c.club_id

        union

        select
            a.id as student_id,
            a.name as student_name,
            c.club_id,
            c.club_name
        from
            jdbc_club c
            right join jdbc_club_registrations b on c.club_id=b.club_id
            right join jdbc_students a on a.id=b.student_id

        */
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "left join jdbc_club_registrations cr on s.id = cr.student_id " +
                "left join jdbc_club c on c.club_id = cr.club_id " +
                "union " +
                "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "right join jdbc_club_registrations cr on s.id = cr.student_id " +
                "right join jdbc_club c on c.club_id = cr.club_id";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //클럽에 등록하지 않은 학생현황
    @Override
    public List<ClubStudent> findClubStudents_left_excluding_join(Connection connection) {
        //todo#25 - left excluding join
        /*
            select
                a.id as student_id,
                a.name as student_name,
                c.club_id,
                c.club_name
            from jdbc_students a
                left join jdbc_club_registrations b on a.id=b.student_id
                left join jdbc_club c on b.club_id=c.club_id
            where c.club_id is null order by a.id asc
        */
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "left join jdbc_club_registrations cr on s.id = cr.student_id " +
                "left join jdbc_club c on c.club_id = cr.club_id " +
                "where c.club_id is null order by s.id asc";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //학생이 등록하지 않은 클럽현황
    @Override
    public List<ClubStudent> findClubStudents_right_excluding_join(Connection connection) {
        //todo#26 - right excluding join
        /*
            select
                a.id as student_id,
                a.name as student_name,
                c.club_id,
                c.club_name
            from jdbc_students a
                right join jdbc_club_registrations b on a.id=b.student_id
                right join jdbc_club c on b.club_id=c.club_id
            where a.id is null order by b.club_id asc
        */
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "right join jdbc_club_registrations cr on s.id = cr.student_id " +
                "right join jdbc_club c on c.club_id = cr.club_id " +
                "where s.id is null order by c.club_id asc";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }
    //아무도 등록하지 않은 학생과, 클럽현황
    @Override
    public List<ClubStudent> findClubStudents_outher_excluding_join(Connection connection) {
        //todo#27 - outher_excluding_join = left excluding join union right excluding join
        /* mysql은 full outher join을 제공하지 않음 ,  left excluding join + right excluding join union해서 구할수 있음

            select
                a.id as student_id,
                a.name as student_name,
                c.club_id,
                c.club_name
            from jdbc_students a
            left join jdbc_club_registrations b on a.id=b.student_id
            left join jdbc_club c on b.club_id=c.club_id
            where c.club_id is null

            union

            select
                a.id as student_id,
                a.name as student_name,
                c.club_id,
                c.club_name
            from jdbc_students a
            right join jdbc_club_registrations b on a.id=b.student_id
            right join jdbc_club c on b.club_id=c.club_id
            where a.id is null

        */
        String sql = "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "left join jdbc_club_registrations cr on s.id = cr.student_id " +
                "left join jdbc_club c on c.club_id = cr.club_id " +
                "where c.club_id is null " +
                "union " +
                "select s.id, s.name, c.club_id, c.club_name " +
                "from jdbc_students s " +
                "right join jdbc_club_registrations cr on s.id = cr.student_id " +
                "right join jdbc_club c on c.club_id = cr.club_id " +
                "where s.id is null";
        List<ClubStudent> clubStudentList = new ArrayList<>();
        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            try(ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    ClubStudent clubStudent = new ClubStudent(
                            resultSet.getString("id"),
                            resultSet.getString("name"),
                            resultSet.getString("club_id"),
                            resultSet.getString("club_name")
                    );
                    clubStudentList.add(clubStudent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clubStudentList;
    }

}