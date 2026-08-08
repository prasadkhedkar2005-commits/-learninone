package com.learninone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learninone.entity.Notes;

@Repository
public interface NotesRepository extends JpaRepository<Notes, Long> {

}