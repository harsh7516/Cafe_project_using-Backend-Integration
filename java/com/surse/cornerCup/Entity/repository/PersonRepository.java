package com.surse.cornerCup.Entity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.surse.cornerCup.Entity.PersonEntity;

public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

}
