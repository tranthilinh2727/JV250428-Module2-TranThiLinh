package dao;

import entity.Workshop;
import util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class WorkshopDAOImpl implements WorkshopDAO {
    @Override
    public List<Workshop> findAll() throws SQLException {
        Connection connection=null;
        CallableStatement callableStatement=null;
        List<Workshop> workshops=new ArrayList<>();
        try{
            connection= ConnectionDB.openConnection();
            callableStatement=connection.prepareCall("{call get_all_workshop}");
            ResultSet resultSet=callableStatement.executeQuery();
            while(resultSet.next()){
                Workshop workshop=new Workshop();
                workshop.setWorkshopId(resultSet.getInt("workshop_id"));
                workshop.setWorkshopName(resultSet.getString("workshop_name"));
                workshop.setDateImplement(LocalDate.parse(resultSet.getString("date_implement")));
                workshop.setSpeakerName(resultSet.getString("speaker_name"));
                workshop.setSpeakerPhone(resultSet.getString("speaker_phone"));
                workshop.setStatus(resultSet.getBoolean("status"));
                workshops.add(workshop);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            ConnectionDB.closeConnection(connection,callableStatement);
        }
        return workshops;
    }

    @Override
    public boolean save(Workshop workshop) throws SQLException {
        Connection connection=null;
        CallableStatement callableStatement=null;
        boolean result=false;
        try{
            connection= ConnectionDB.openConnection();
            callableStatement=connection.prepareCall("{call create_workshop(?,?,?,?,?)}");
            callableStatement.setString(1, workshop.getWorkshopName());
            callableStatement.setString(2, workshop.getDateImplement().toString());
            callableStatement.setString(3, workshop.getSpeakerName());
            callableStatement.setString(4, workshop.getSpeakerPhone());
            callableStatement.setBoolean(5, workshop.getStatus());
            callableStatement.executeUpdate();
            result=true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {ConnectionDB.closeConnection(connection,callableStatement);}
        return result;
    }

    @Override
    public boolean update(Workshop workshop) throws SQLException {
        Connection connection=null;
        CallableStatement callableStatement=null;
        boolean result=false;
        try{
            connection= ConnectionDB.openConnection();
            callableStatement=connection.prepareCall("{call update_workshop(?,?,?,?,?,?)}");
            callableStatement.setInt(1, workshop.getWorkshopId());
            callableStatement.setString(2, workshop.getWorkshopName());
            callableStatement.setString(3, workshop.getDateImplement().toString());
            callableStatement.setString(4, workshop.getSpeakerName());
            callableStatement.setString(5, workshop.getSpeakerPhone());
            callableStatement.setBoolean(6, workshop.getStatus());
            callableStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            ConnectionDB.closeConnection(connection,callableStatement);
        }
        return result;
    }

    @Override
    public boolean delete(int workshopId) throws SQLException {
        Connection connection=null;
        CallableStatement callableStatement=null;
        boolean result=false;
        try{
            connection= ConnectionDB.openConnection();
            callableStatement=connection.prepareCall("{call delete_workshop(?)}");
            callableStatement.setInt(1, workshopId);
            callableStatement.executeUpdate();
            result=true;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {ConnectionDB.closeConnection(connection,callableStatement);}
        return result;
    }

    @Override
    public List<Workshop> findBySpeakerName(String speakerName) throws SQLException {
        Connection connection=null;
        CallableStatement callableStatement=null;
        List<Workshop> workshops=new ArrayList<>();
        try{
            connection= ConnectionDB.openConnection();
            callableStatement=connection.prepareCall("{call search_workshop_by_speaker_name(?)}");
            callableStatement.setString(1, speakerName);
            ResultSet resultSet=callableStatement.executeQuery();
            while(resultSet.next()){
                Workshop workshop=new Workshop();
                workshop.setWorkshopId(resultSet.getInt("workshop_id"));
                workshop.setWorkshopName(resultSet.getString("workshop_name"));
                workshop.setDateImplement(LocalDate.parse(resultSet.getString("date_implement")));
                workshop.setSpeakerName(resultSet.getString("speaker_name"));
                workshop.setSpeakerPhone(resultSet.getString("speaker_phone"));
                workshop.setStatus(resultSet.getBoolean("status"));
                workshops.add(workshop);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            ConnectionDB.closeConnection(connection,callableStatement);
        }
        return workshops;
    }

    @Override
    public Workshop findById(int workshopId) throws SQLException {
        Connection connection=null;
        CallableStatement callableStatement=null;
        Workshop workshop=null;
        try{
            connection= ConnectionDB.openConnection();
            callableStatement=connection.prepareCall("{call get_workshop_by_id(?)}");
            callableStatement.setInt(1, workshopId);
            ResultSet resultSet=callableStatement.executeQuery();
        if(resultSet.next()){
            workshop=new Workshop();
            workshop.setWorkshopId(resultSet.getInt("workshop_id"));
            workshop.setWorkshopName(resultSet.getString("workshop_name"));
            workshop.setDateImplement(LocalDate.parse(resultSet.getString("date_implement")));
            workshop.setSpeakerName(resultSet.getString("speaker_name"));
            workshop.setSpeakerPhone(resultSet.getString("speaker_phone"));
            workshop.setStatus(resultSet.getBoolean("status"));

        }}
        catch(SQLException e){
            throw  new RuntimeException(e);
        }
        finally {
            ConnectionDB.closeConnection(connection,callableStatement);
        }
        return workshop;
    }
}
