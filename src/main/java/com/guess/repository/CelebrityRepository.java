package com.guess.repository;

import com.guess.model.Celebrity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CelebrityRepository
        extends JpaRepository<Celebrity, Long> {

    @Query(value = "SELECT * FROM celebrities ORDER BY RAND() LIMIT 1",
            nativeQuery = true)
    Celebrity findRandom();
}