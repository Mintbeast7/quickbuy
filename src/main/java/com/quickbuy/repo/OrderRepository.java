package com.quickbuy.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.quickbuy.entity.OrderEntity;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Integer> {
	@Query("""
			SELECT o
			FROM OrderEntity o
			LEFT JOIN FETCH o.orderItems
			WHERE o.id = :id
			""")
	 List<OrderEntity> findByIdIn(int id);
}