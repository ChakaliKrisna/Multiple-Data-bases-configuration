package com.example.Multiple_DataBases.multiple_databases.oderRepository;

import com.example.Multiple_DataBases.multiple_databases.orderEntity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDao extends JpaRepository<Orders,Integer> {
}
