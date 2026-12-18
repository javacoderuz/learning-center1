package uz.pdp.payment;

import lombok.*;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Payment {
    private Integer id;
    private String studentName;
    private double amount;
    private String type;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    private String receipt;

    public Payment(){
    }

    public Payment(Integer id, String studentName, double amount, String type, LocalDate date, String receipt) {
        this.id = id;
        this.studentName = studentName;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.receipt = receipt;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", studentName='" + studentName + '\'' +
                ", amount=" + amount +
                ", type='" + type + '\'' +
                ", date=" + date +
                ", receipt='" + receipt + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getReceipt() {
        return receipt;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }
}
