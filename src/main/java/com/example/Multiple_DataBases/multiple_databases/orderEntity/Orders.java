package com.example.Multiple_DataBases.multiple_databases.orderEntity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name="Orders")
public class Orders {


    @Id
    private int order_id;

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }

    public String getOrder_from() {
        return order_from;
    }

    public void setOrder_from(String order_from) {
        this.order_from = order_from;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

//    private String name;
    private String order_from;
    private LocalDate date;

    public Orders() {

    }

    public Orders(int order_id, String order_from, LocalDate date) {
        this.order_id = order_id;
        this.order_from = order_from;
        this.date = date;
    }
}
