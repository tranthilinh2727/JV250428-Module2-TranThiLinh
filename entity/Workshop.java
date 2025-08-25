package entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Workshop {
    private int workshopId;
    private String workshopName;
    private LocalDate dateImplement;
    private String speakerName;
    private String speakerPhone;
    private Boolean Status;

    //Contructor

    public Workshop() {
    }

    public Workshop(int workshopId, String workshopName, LocalDate dateImplement, String speakerName, String speakerPhone, Boolean status) {
        this.workshopId = workshopId;
        this.workshopName = workshopName;
        this.dateImplement = dateImplement;
        this.speakerName = speakerName;
        this.speakerPhone = speakerPhone;
        Status = status;
    }
    // getter , setter

    public int getWorkshopId() {
        return workshopId;
    }

    public void setWorkshopId(int workshopId) {
        this.workshopId = workshopId;
    }

    public String getWorkshopName() {
        return workshopName;
    }

    public void setWorkshopName(String workshopName) {
        this.workshopName = workshopName;
    }

    public LocalDate getDateImplement() {
        return dateImplement;
    }

    public void setDateImplement(LocalDate dateImplement) {
        this.dateImplement = dateImplement;
    }

    public String getSpeakerName() {
        return speakerName;
    }

    public void setSpeakerName(String speakerName) {
        this.speakerName = speakerName;
    }

    public String getSpeakerPhone() {
        return speakerPhone;
    }

    public void setSpeakerPhone(String speakerPhone) {
        this.speakerPhone = speakerPhone;
    }

    public Boolean getStatus() {
        return Status;
    }

    public void setStatus(Boolean status) {
        Status = status;
    }
    // input method
    public void inputData(Scanner scanner) {
        System.out.println("Nhập thông tin workshop");
        System.out.println("Nhập tên workshop");
        this.workshopName = scanner.nextLine();
        System.out.println("Nhập ngày thực hiện");
        this.dateImplement = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println("Nhập họ tên diễn giả");
        this.speakerName = scanner.nextLine();
        System.out.println("Nhập số điện thoại diễn giả ");
        this.speakerPhone = scanner.nextLine();
        System.out.println("Nhập trạng thái ");
        this.Status = Boolean.parseBoolean(scanner.nextLine());

    }
    //tostring

    @Override
    public String toString() {
        return String.format("Tên workshop %s _ Ngày thực hiện %s_ Họ tên diễn giả" +
                "%s _ Số điện thoại diễn giả %s ", this.workshopName, this.dateImplement, this.speakerName, this.speakerPhone);
    }
}
