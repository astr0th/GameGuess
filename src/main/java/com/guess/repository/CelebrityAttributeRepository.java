package com.guess.repository;

import com.guess.model.Celebrity;
import com.guess.model.CelebrityAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CelebrityAttributeRepository
        extends JpaRepository<CelebrityAttribute, Long> {

    Optional<CelebrityAttribute> findByCelebrityAndAttributeName(
            Celebrity celebrity, String attributeName);
}