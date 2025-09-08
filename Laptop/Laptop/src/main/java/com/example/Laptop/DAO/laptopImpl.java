package com.example.Laptop.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.example.Laptop.Entity.laptop;

import java.util.Scanner;

@Repository
public class laptopImpl implements laptopDAOInterface {


    EntityManager mgr;

    @Autowired
    public laptopImpl(EntityManager mgr) {
        this.mgr = mgr;
    }

    @Override
    @Transactional
    public void addLaptop(laptop theLap) {
        mgr.persist(theLap);
    }

    @Override
    public laptop findById(int theId) {
        // EntityManager will return the laptop object if found, else null
        return mgr.find(laptop.class, theId);
    }
    @Override
    public laptop findByImeiNum(int imei_num) {
        try {
            return mgr.createQuery("SELECT l FROM laptop l WHERE l.imei_num = :imei", laptop.class)
                    .setParameter("imei", imei_num)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null; // if no laptop found
        }
    }
    @Override
    @Transactional
    public void update(int theId) {
        Scanner sc = new Scanner(System.in);
        laptop foundLaptop = findById(theId);

        if (foundLaptop == null) {
            System.out.println("No such Laptop exist to update");

        } else {
            System.out.println("Enter the new processor: ");
            foundLaptop.setProcessor(sc.nextLine());
            mgr.merge(foundLaptop);
            System.out.println("Processor updated successfully");
        }
    }


    @Override
    @Transactional
    public void removeById(int theId) {
        laptop theLaptop = mgr.find(laptop.class, theId);
        if(theLaptop!=null){
            mgr.remove(theLaptop);
            System.out.println("Laptop with ID "+theId +"deleted.");
        }else{
            System.out.println("Laptop with ID "+theId +"not present.");
        }
    }
}
