package com.example.Laptop.DAO;

import com.example.Laptop.Entity.laptop;

public interface laptopDAOInterface {
    public void addLaptop(laptop theLap);
    public laptop findById(int theId);
    public laptop findByImeiNum(int imei_num);
    public void removeById(int theId);
    public void update(int theId);
}

