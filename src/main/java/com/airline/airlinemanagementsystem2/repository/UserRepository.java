package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    public List<User> findByDeletedIsFalse();
    public Optional<User> findByIdAndDeletedIsFalse(long id);
    public Optional<User> findByEmailAndDeletedIsFalse(String email);

}
