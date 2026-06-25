package com.project_dsa_duel.dsa_duel.repositories;

import com.project_dsa_duel.dsa_duel.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {

    //login
    Optional<UserModel> findByEmail(String email);

    //register
    boolean existsByEmail(String email);
}
