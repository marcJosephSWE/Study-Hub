package com.marcusj.studyhub.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marcusj.studyhub.entities.User;

//This is what saves my data <Type of table, type of the ID>
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    public User findByLastName(String lastName);
    public User findByEmail(String email);
    
}
