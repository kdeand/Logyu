package org.dean.heapeck.repositories;


import jakarta.validation.constraints.NotBlank;
import org.dean.heapeck.entities.Profile;
import org.dean.heapeck.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByUserId(User user);
    boolean existsByUser(User user);

    Optional<Profile> findByUserId(Long userId);
    boolean existsByUserId(Long userId);

}
