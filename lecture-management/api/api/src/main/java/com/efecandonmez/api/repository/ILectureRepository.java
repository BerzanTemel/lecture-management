package com.efecandonmez.api.repository;

import com.efecandonmez.api.model.Lecture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ILectureRepository extends JpaRepository<Lecture, Integer> {
}
