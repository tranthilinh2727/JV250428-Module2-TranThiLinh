package dao;

import entity.Workshop;

import java.sql.SQLException;
import java.util.List;

public interface WorkshopDAO {
    List<Workshop> findAll() throws SQLException;
    boolean save(Workshop workshop) throws SQLException;
    boolean update(Workshop workshop) throws SQLException;
    boolean delete(int workshopId) throws SQLException;
    List<Workshop> findBySpeakerName(String speakerName) throws SQLException;
    Workshop findById(int id) throws SQLException;
}
