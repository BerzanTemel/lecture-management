package com.efecandonmez.api.service;

import com.efecandonmez.api.model.User;
import com.efecandonmez.api.model.enums.Role;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IUserService extends IService<User> {

    List<User> getUsersByRole(Role role);

    List<User> getPotentialUsers(List<Integer> ids);

}
