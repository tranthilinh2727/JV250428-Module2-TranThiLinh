package business;

import dao.WorkshopDAO;
import dao.WorkshopDAOImpl;
import entity.Workshop;
import dao.WorkshopDAOImpl;
import dao.WorkshopDAO;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class WorkshopBusiness {
    private static final WorkshopDAO workshopDAO = new WorkshopDAOImpl();
    public static void displayListWorkshop() throws SQLException {
        List<Workshop> workshops=workshopDAO.findAll();
        workshops.forEach(System.out::println);
    }
    public static void createWorkshop(Scanner scanner) throws SQLException {
        Workshop workshop = new Workshop();
        workshop.inputData(scanner);
        if(workshopDAO.save(workshop)){
            System.out.println("Thêm mới thành công ");
        }
        else {
            System.out.println("Thêm mới không thành công ");
        };
    }
    public static void updateWorkshop(Scanner scanner) throws SQLException {
        System.out.println("Nhập id bạn muốn sửa");
        int id = scanner.nextInt();
        scanner.nextLine();
        Workshop workshop=workshopDAO.findById(id);
        if(workshop!=null){
            workshop.inputData(scanner);
            if(workshopDAO.update(workshop)){
                System.out.println("Cập nhật thành công ");
            }
            else {
                System.out.println("Cập nhật thất bại ");
            }
        }
        else {
            System.out.println("Không tìm thấy workshop có mã id"+id);
        }
    }
    public static void deleteWorkshop(Scanner scanner) throws SQLException {
        System.out.println("Nhập vào mã sản phẩm muốn xóa");
        int id = scanner.nextInt();
        if(workshopDAO.findById(id)!=null){
            if(workshopDAO.delete(id)){
                System.out.println("Xóa thành công ");
            }
            else {
                System.out.println("Xóa thất bại ");
            }
        }
        else {
            System.out.println("Không tìm thấy sản phẩm cần xóa có id"+ id);
        }
    }
public static void searchWorkshopBySpeakerName(Scanner scanner) throws SQLException {
    System.out.println("Nhập vào tên diễn giả ");
    String speakerName = scanner.nextLine();
    scanner.nextLine();
    List<Workshop> workshops=workshopDAO.findBySpeakerName(speakerName);
    if(workshops.isEmpty()){
        System.out.println("Không tìm thấy diễn giả bạn cần tìm ");
    }
    else {
        System.out.println("Diễn giả bạn cần tìm là ");
        workshops.forEach(System.out::println);
    }
}
public static void sortWorkshopByDateImplement(Scanner scanner) throws SQLException {
        List<Workshop> workshops=workshopDAO.findAll();
        workshops.stream().sorted(Comparator.comparing(workshop ->  workshop.getDateImplement())).forEach(System.out::println);
}
}
