package com.codegnan.patientdao;

import java.sql.*;
import java.util.*;
import com.codegnan.patient.*;
import com.codegnan.Exceptions.*;
import com.codegnan.factory.ConnectionFactory;

public class PatientDaoImpl implements PatientDao {

    @Override
    public void save(Patient patient) {
        String sql = "insert into patient values(?,?,?,?)";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patient.getPid());
            ps.setString(2, patient.getPname());
            ps.setString(3, patient.getPdisease());
            ps.setLong(4, patient.getPphone());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Patient> findAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "select * from patient";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Patient(
                    rs.getInt("pid"),
                    rs.getString("pname"),
                    rs.getString("pdisease"),
                    rs.getLong("pphone")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Patient findById(int id) throws PatientNotFoundExceptions {
        String sql = "select * from patient where pid=?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Patient(
                    rs.getInt("pid"),
                    rs.getString("pname"),
                    rs.getString("pdisease"),
                    rs.getLong("pphone")
                );
            }
            throw new PatientNotFoundExceptions("Patient not found");

        } catch (PatientNotFoundExceptions e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Patient update(Patient patient) throws PatientNotFoundExceptions {
        String sql =
          "update patient set pname=?, pdisease=?, pphone=? where pid=?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, patient.getPname());
            ps.setString(2, patient.getPdisease());
            ps.setLong(3, patient.getPphone());
            ps.setInt(4, patient.getPid());

            if (ps.executeUpdate() == 0)
                throw new PatientNotFoundExceptions("Patient not found");

            return patient;

        } catch (PatientNotFoundExceptions e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void deleteById(int id) throws PatientNotFoundExceptions {
        String sql = "delete from patient where pid=?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            if (ps.executeUpdate() == 0)
                throw new PatientNotFoundExceptions("Patient not found");

        } catch (PatientNotFoundExceptions e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
