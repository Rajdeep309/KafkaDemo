package com.example.Demo.Repo;

import com.example.Demo.model.UserModel;
import org.springframework.data.repository.CrudRepository;

public interface UserRepo extends CrudRepository<UserModel,String> {
}
