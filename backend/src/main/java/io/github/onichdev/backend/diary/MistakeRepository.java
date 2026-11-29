package io.github.onichdev.backend.diary;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MistakeRepository extends JpaRepository<Mistake, Long> {
    
}
