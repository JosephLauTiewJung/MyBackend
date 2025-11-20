package org.example.springbootdemo.repositories;
import org.example.springbootdemo.entities.Users;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends CrudRepository<Users, Integer> {
    public Users findByName(String name);
}
