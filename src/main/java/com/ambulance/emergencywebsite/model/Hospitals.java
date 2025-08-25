/*package com.ambulance.emergencywebsite.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Hospitals {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

     
    private long id;
    private String name;
    private double latitude;
    private double longitude;
    private String phone;
private String address;
    public Hospitals() {
    }

    // ✅ All-arg constructor (your list.add() uses this one)
    public Hospitals(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }


    public void setID(long id){
        this.id=id;
    }
    public long getID(){
        return id;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setLatitude(double latitude){
        this.latitude=latitude;
    }

    public double getLatitude(){
        return latitude;
    }

    public void setLongitude(double longitude){
        this.longitude=longitude;
    }

    public double getLongitude(){
        return longitude;
    }

    public void setPhone(String phone){
        this.phone=phone;
    }
    public String getPhone(){
        return phone;
    }
    public void setAddress(String address) {
    this.address = address;
}

public String getAddress() {
    return address;
}


}
*/