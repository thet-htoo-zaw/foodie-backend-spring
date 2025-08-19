package org.example.foodiebackend.dao;

import org.example.foodiebackend.entity.Remark;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RemarkDao extends JpaRepository<Remark, Integer> {

}
