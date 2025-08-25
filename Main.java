import business.WorkshopBusiness;
import util.ConnectionDB;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        do{
            System.out.println("\n***********************WORKSHOP MANAGEMENT *******************\n" +
                    "1. Danh sách workshop\n" +
                    "2. Thêm mới workshop\n" +
                    "3. Cập nhật workshop\n" +
                    "4. Xóa workshop\n" +
                    "5. Tìm kiếm workshop theo tên diễn giả\n" +
                    "6. Sắp xếp workshop theo ngày thực hiện\n" +
                    "7. Thoát");
            System.out.println("Mời bạn chọn 1-7");
            int choice =Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    WorkshopBusiness.displayListWorkshop();
                    break;
                case 2:
                    WorkshopBusiness.createWorkshop(scanner);
                    break;
                case 3:
                    WorkshopBusiness.updateWorkshop(scanner);
                    break;
                case 4:
                    WorkshopBusiness.deleteWorkshop(scanner);
                    break;
                case 5:
                    WorkshopBusiness.searchWorkshopBySpeakerName(scanner);
                    break;
                case 6:
                    WorkshopBusiness.sortWorkshopByDateImplement(scanner);
                    break;
                case 7:
                    System.exit(0);
                    break;
                    default:
                        System.err.println("Lựa chọn bạn không chính xác , mời chọn lại");
            }
        }
        while (true);
    }
}