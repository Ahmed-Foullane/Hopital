package com.oop.housepital.DAO;

import com.oop.housepital.entities.Admin;

public interface IAdminDao {
    void save(Admin admin);
    void update(Admin admin);
    void remove(Long id);
}

