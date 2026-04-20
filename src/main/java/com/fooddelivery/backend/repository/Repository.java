package com.fooddelivery.backend.repository;

import com.fooddelivery.backend.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repository extends JpaRepository< Comment , Long> {
}
