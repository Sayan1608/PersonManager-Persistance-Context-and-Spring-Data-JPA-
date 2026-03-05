package com.people.management.repository;

import com.people.management.dto.BloodGroupStats;
import com.people.management.dto.CPersonInfo;
import com.people.management.dto.IPersonInfo;
import com.people.management.entities.Person;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    @Query("SELECT p.id as id, p.name as name, p.email as email FROM Person p")
    List<IPersonInfo> findPersonInfo();

    @Query("SELECT new com.people.management.dto.CPersonInfo(p.id, p.name, p.bloodGroup) FROM Person p")
    List<CPersonInfo> findAllPersonInfoConcrete();

    @Query("Select new com.people.management.dto.BloodGroupStats(p.bloodGroup, count(p)) from Person p group by p.bloodGroup order by count(p) desc")
    List<BloodGroupStats> countByBloodGroup();

    @Transactional
    @Modifying
    @Query("update Person p set p.name = :name where p.id = :id")
    int updatePersonNameById(@Param(value = "name") String name, @Param(value = "id") Long id);
}
