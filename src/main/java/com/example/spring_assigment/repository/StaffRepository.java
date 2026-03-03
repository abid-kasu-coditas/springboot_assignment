package com.example.spring_assigment.repository;


import com.example.spring_assigment.entities.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StaffRepository extends JpaRepository<Staff,Integer> {

    @Query("select s from Staff s where s.salary>:salary")
    List<Staff> findSalaryGreaterThan(@Param("salary") double salary);

    @Query("select s FROM Staff s WHERE s.experience BETWEEN :start and :end")
    List<Staff> findExperienceBetween(@Param("start") int start,@Param("end") int end);

     @Query("SELECT s FROM Staff s ORDER BY s.salary DESC LIMIT 1")
    Staff findMaxSalary();

     @Query("SELECT s FROM Staff s ORDER BY s.experience ASC LIMIT 1")
    Staff findMinExperience();

    List<Staff> findByProfile(String profile);

    List<Staff> findByProfileNot(String profile);

//    @Query("SELECT s FROM Staff s WHERE s.profile = :profile")
//    List<Staff> findByProfileJPQL(@Param("profile") String profile);
//
//
//     @Query("SELECT s FROM Staff s WHERE s.profile <> :profile")
//    List<Staff> findNotTrainer(@Param("profile") String profile);
}
