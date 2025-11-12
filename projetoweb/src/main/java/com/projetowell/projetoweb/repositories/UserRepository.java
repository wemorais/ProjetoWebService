package com.projetowell.projetoweb.repositories;

import com.projetowell.projetoweb.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
