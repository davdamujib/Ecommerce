package com.ecom.UserService.dao;

import com.ecom.UserService.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Data
public class MasterDao {

    @Autowired
    private UserRepository userRepository;
}
