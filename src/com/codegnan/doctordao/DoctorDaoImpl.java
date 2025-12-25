package com.codegnan.doctordao;

import java.sql.*;
import java.util.*;
import com.codegnan.doctor.*;
import com.codegnan.doctorException.*;
import com.codegnan.factory.ConnectionFactory;

public class DoctorDaoImpl implements DoctorDao {

    @Override
    public void saves(Doctor doctor) {
        String sql = "insert into doctor values(?,?,?,?)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctor.getDid());
            ps.setString(2, doctor.getDname());
            ps.setString(3, doctor.getSpecialist());
            ps.setLong(4, doctor.getDphone());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Doctor> findAll() {
        List<Doctor> list = new ArrayList<>();
        String sql = "select * from doctor";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Doctor(
                    rs.getInt("did"),
                    rs.getString("dname"),
                    rs.getString("specialist"),
                    rs.getLong("dphone")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Doctor findByIds(int id) throws DoctorNotFoundException {
        String sql = "select * from doctor where did=?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Doctor(
                    rs.getInt("did"),
                    rs.getString("dname"),
                    rs.getString("specialist"),
                    rs.getLong("dphone")
                );
            }
            throw new DoctorNotFoundException("Doctor not found");

        } catch (DoctorNotFoundException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Doctor updates(Doctor doctor) throws DoctorNotFoundException {
        String sql =
          "update doctor set dname=?, specialist=?, dphone=? where did=?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctor.getDname());
            ps.setString(2, doctor.getSpecialist());
            ps.setLong(3, doctor.getDphone());
            ps.setInt(4, doctor.getDid());

            if (ps.executeUpdate() == 0)
                throw new DoctorNotFoundException("Doctor not found");

            return doctor;

        } catch (DoctorNotFoundException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void deleteByIds(int id) throws DoctorNotFoundException {
        String sql = "delete from doctor where did=?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            if (ps.executeUpdate() == 0)
                throw new DoctorNotFoundException("Doctor not found");

        } catch (DoctorNotFoundException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
